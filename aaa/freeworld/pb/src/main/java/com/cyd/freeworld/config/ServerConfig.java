package com.cyd.freeworld.config;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.json.JSONUtil;
import com.cyd.freeworld.model.AoiAreaData;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.freeworld.table.create.*;
import lombok.experimental.UtilityClass;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.jctools.maps.NonBlockingHashMap;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@UtilityClass
public class ServerConfig {

    /**
     * 当前服务器
     */
    public Server currServer;

    /**
     * 表格路径
     */
    public String dataTablePath;

    /**
     * 服务器列表
     */
    public List<Server> serverList = new ArrayList<>();

    /**
     * 场景列表
     * key : sceneId
     */
    public Map<Integer, SceneConfig> sceneMap = new NonBlockingHashMap<>();

    /**
     * key1: 场景id
     * key2: aoiId
     * value: serverIds
     */
    public Map<Integer, Map<Integer, List<Integer>>> serversMapBySceneIdAndAoiId = new ConcurrentHashMap<>();

    /**
     * 场景所有区域信息
     * key : sceneId
     */
    public Map<Integer, List<AoiAreaData>> allAoiAreaMap = new NonBlockingHashMap<>();

    public void init() {
        initServer();
        initTable();
    }

    /**
     * 根据场景id和aoiId获取serverId
     */
    public List<Integer> getServerId(Integer sceneId, Integer aoiId) {
        Map<Integer, List<Integer>> relMap = serversMapBySceneIdAndAoiId.get(sceneId);
        if(relMap != null) {
            return relMap.get(aoiId);
        }

        return null;
    }

    public void initServer() {
        String path = "D:\\project\\gameserver\\cydgameserverframwork\\aaa\\freeworld\\pb\\src\\main\\resources\\config\\ServerConfig.xml";

        // 创建SAXReader的对象reader
        SAXReader reader = new SAXReader();
        try {
            // 通过reader对象的read方法加载books.xml文件, 获取Document对象。
            Document document = reader.read(new File(path));
            // 通过document对象获取根节点bookstore
            Element root = document.getRootElement();
            //当前服务器id
            Element currServerIdElement = root.element("CurrServerId");
            Integer currServerId = Integer.valueOf((String) currServerIdElement.getData());

            //当前服务器数据表路径
            Element dataTablePathElement = root.element("DataTablePath");
            dataTablePath = (String) dataTablePathElement.getData();

            //服务器相关
            List<Element> serversElements = root.elements("Servers");
            for (Element serversElement : serversElements) {

                //获取并遍历所有服务器
                List<Element> serverElements = serversElement.elements("Server");
                for (Element serverElement : serverElements) {
                    Integer serverId = Integer.valueOf(serverElement.attributeValue("serverId"));
                    String ip = serverElement.attributeValue("ip");
                    Integer port = Integer.valueOf(serverElement.attributeValue("port"));
                    //构建单个服务器
                    Server server = new Server();
                    serverList.add(server);
                    server.setServerId(serverId);
                    server.setIp(ip);
                    server.setPort(port);

                    if(currServerId == serverId) {
                        currServer = server;
                    }

                    //单个服务器场景相关
                    List<Element> scenesElements = serverElement.elements("Scenes");
                    for (Element scenesElement : scenesElements) {
                        List<SceneConfig> scenes = new ArrayList<>();
                        server.setScenes(scenes);

                        //获取并遍历单个服务器的所有场景
                        List<Element> sceneElements = scenesElement.elements("Scene");
                        for (Element sceneElement : sceneElements) {
                            Integer sceneId = Integer.valueOf(sceneElement.attributeValue("sceneId"));
                            String aoiJsonDataPath = sceneElement.attributeValue("aoiJsonDataPath");

                            //场景在服务器内的区域
                            List<Integer> realAoiAreaIdList = new ArrayList<>();
                            List<Element> realAoiElements = sceneElement.elements("RealAoi");
                            for (Element realAoiElement : realAoiElements) {
                                Integer startId = Integer.valueOf(realAoiElement.attributeValue("startId"));
                                Integer endId = Integer.valueOf(realAoiElement.attributeValue("endId"));
                                while (startId++ <= endId) {
                                    realAoiAreaIdList.add(startId);
                                }
                            }

                            //场景在服务器内的边界区域
                            List<Integer> virtualAoiAreaIdList = new ArrayList<>();
                            List<Element> virtualAoiElements = sceneElement.elements("VirtualAoi");
                            for (Element virtualAoiElement : virtualAoiElements) {
                                Integer startId = Integer.valueOf(virtualAoiElement.attributeValue("startId"));
                                Integer endId = Integer.valueOf(virtualAoiElement.attributeValue("endId"));
                                while (startId++ <= endId) {
                                    virtualAoiAreaIdList.add(startId);
                                }
                            }

                            //构建单个场景
                            SceneConfig sceneConfig = new SceneConfig();
                            scenes.add(sceneConfig);
                            sceneConfig.setSceneId(sceneId);
                            sceneConfig.setAoiJsonDataPath(aoiJsonDataPath);
                            //每个场景的所有区域信息
                            List<AoiAreaData> aoiAreaDataList = allAoiAreaMap.get(sceneId);
                            if(CollectionUtil.isEmpty(aoiAreaDataList)) {
                                String content = new String(Files.readAllBytes(Paths.get(sceneConfig.getAoiJsonDataPath())));
                                aoiAreaDataList = JSONUtil.toList(content, AoiAreaData.class);
                                //场景所有区域信息
                                allAoiAreaMap.put(sceneConfig.getSceneId(), aoiAreaDataList);
                            }
                            sceneConfig.setAllAoiAreaList(aoiAreaDataList);
                            //该场景在服务器内的区域
                            List<AoiAreaData> realAoiAreaList = aoiAreaDataList.stream().filter(aoiAreaData -> realAoiAreaIdList.contains(aoiAreaData.getAreaId())).collect(Collectors.toList());
                            sceneConfig.setRealAoiAreaList(realAoiAreaList);
                            //场景在该服务器的边界区域信息
                            List<AoiAreaData> virtualAoiAreaList = aoiAreaDataList.stream().filter(aoiAreaData -> virtualAoiAreaIdList.contains(aoiAreaData.getAreaId())).collect(Collectors.toList());
                            sceneConfig.setVirtualAoiAreaList(virtualAoiAreaList);
                            sceneMap.putIfAbsent(sceneConfig.getSceneId(), new SceneConfig().setSceneId(sceneId).setAoiJsonDataPath(aoiJsonDataPath));

                            Map<Integer, List<Integer>> serversMapByAoiId = serversMapBySceneIdAndAoiId.get(sceneId);
                            if(serversMapByAoiId == null) {
                                serversMapByAoiId = new HashMap<>();
                                serversMapBySceneIdAndAoiId.put(sceneId, serversMapByAoiId);
                            }
                            for (AoiAreaData aoiAreaData : aoiAreaDataList) {
                                List<Integer> serverIds = serversMapByAoiId.get(aoiAreaData.getAreaId());
                                if(CollectionUtil.isEmpty(serverIds)) {
                                    serverIds = new ArrayList<>();
                                    serversMapByAoiId.put(aoiAreaData.getAreaId(), serverIds);
                                }
                                serverIds.add(server.getServerId());
                            }
                        }
                    }
                }
            }
        } catch (DocumentException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void initTable() {
        //每个表都加载数据
        DTSys_SceneListExt.loadData();
        DTSys_SceneDetailListExt.loadData();

        DTPVPSceneMonsterPointListExt.loadData();

        DTJobListExt.loadData();
        DTJobLevelListExt.loadData();

        DTSkillListExt.loadData();
        DTSkillLevelListExt.loadData();

        DTBuffListExt.loadData();

        DTSpriteListExt.loadData();
    }

    /**
     * 根据场景id坐标获取区域
     */
    public AoiAreaData getSceneAoi(Integer sceneId, Vector3 pos) {
        List<AoiAreaData> aoiAreaDataList = allAoiAreaMap.get(sceneId);

        if(CollectionUtil.isNotEmpty(aoiAreaDataList)) {
            for (AoiAreaData aoiAreaData : aoiAreaDataList) {
                if (pos.getX() >= aoiAreaData.getTopLeftPos_X() && pos.getX() <= aoiAreaData.getBottomRightPos_X()
                        && pos.getZ() >= aoiAreaData.getBottomRightPos_Z() && pos.getZ() <= aoiAreaData.getTopLeftPos_Z()
                ) {
                    return aoiAreaData;
                }
            }
        }

        return null;
    }
}

package com.cyd.gameserver.bolt.broker.server.balanced.region;

import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;
import com.cyd.gameserver.bolt.broker.server.balanced.BrokerClientProxy;
import com.cyd.gameserver.bolt.core.loadbalance.ElementSelector;
import com.cyd.gameserver.bolt.core.loadbalance.RandomElementSelector;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;
import org.jctools.maps.NonBlockingHashMap;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 同一逻辑服的多个实例负载均衡
 */
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DefaultBrokerClientRegion implements BrokerClientRegion {
    @Getter
    final String tag;

    final Map<Integer, BrokerClientProxy> brokerClientProxyMap = new NonBlockingHashMap<>();

    ElementSelector<BrokerClientProxy> elementSelector;

    public DefaultBrokerClientRegion(String tag) {
        this.tag = tag;
    }

    @Override
    public int count() {
        return brokerClientProxyMap.size();
    }

    @Override
    public void add(BrokerClientProxy brokerClientProxy) {
        brokerClientProxyMap.put(brokerClientProxy.getIdHash(), brokerClientProxy);
        resetSelector();
    }

    @Override
    public List<BrokerClientProxy> getBrokerClientProxy(HeadMetadata headMetadata) {
        List<Integer> endPointClientIds = headMetadata.getEndPointClientIds();

        List<BrokerClientProxy> brokerClientProxyList = new ArrayList<>();
        if (endPointClientIds != null && endPointClientIds.size() > 0) {
            for (Map.Entry<Integer, BrokerClientProxy> brokerClientProxyEntry : brokerClientProxyMap.entrySet()) {
                if (endPointClientIds.contains(brokerClientProxyEntry.getKey())) {
                    brokerClientProxyList.add(brokerClientProxyEntry.getValue());
                }
            }
            if(brokerClientProxyList.size() > 0) {
                return brokerClientProxyList;
            }
        }

        if (Objects.nonNull(elementSelector)) {
            brokerClientProxyList.add(elementSelector.get());
        }
        return brokerClientProxyList;
    }

    @Override
    public Map<Integer, BrokerClientProxy> getBrokerClientProxyMap() {
        return brokerClientProxyMap;
    }

    @Override
    public void remove(int id) {
        brokerClientProxyMap.remove(id);
        resetSelector();
    }

    private void resetSelector() {
        //随机选择器
        elementSelector = new RandomElementSelector<>(new ArrayList<>(brokerClientProxyMap.values()));
    }
}

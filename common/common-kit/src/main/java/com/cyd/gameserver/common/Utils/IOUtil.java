package com.cyd.gameserver.common.Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class IOUtil {

    /// <summary>
    /// 读取本地文件到byte数组
    /// </summary>
    /// <param name="path"></param>
    /// <returns></returns>
    public static byte[] getBuffer(String path, boolean deCompress) {
        File file = new File(path);
        try (FileInputStream fileInputStream = new FileInputStream(file)) {
            byte[] buffer = new byte[(int) file.length()];
            fileInputStream.read(buffer);

            return deCompress ? ZlibUtil.decompress(buffer) : buffer;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}

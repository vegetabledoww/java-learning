// 题面：见同目录 Ipv4HeaderParser.md

public class Ipv4HeaderParser {
    // 解法：按空格切分后，每段用 parseInt(…, 16) 转成 0~255 的字节值；
    // 多字节字段按网络字节序（高位在前）拼接：总长度 = (bytes[2] << 8) | bytes[3]；
    // Flags 取第 6 号字节最高 3 位（右移 5 位）；目的 IP 取第 16~19 号字节转十进制后点连接。
    public static String parseIPHeader(String headerStr) {
        String[] parts = headerStr.split(" ");
        int[] bytes = new int[parts.length];
        //按照空格分割，并把每个十六进制字节转换为十进制整数
        for (int i = 0; i < parts.length; i++) {
            bytes[i] = Integer.parseInt(parts[i], 16);
        }

        //IPv4 的多字节字段按照网络字节序存放，高位字节在前
        int totalLength = (bytes[2] << 8) | bytes[3];
        int flags = bytes[6] >> 5;

        String destIP = bytes[16] + "." + bytes[17] + "." + bytes[18] + "." + bytes[19];

        return totalLength + "," + flags + "," + destIP;
    }
}

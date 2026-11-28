import java.util.Arrays;

/*
 * split() 常用函数示例（配合 03_StringBasics 使用）。
 * String[] split(String regex)：参数是正则表达式；按匹配到的分隔符切开，
 * 分隔符本身丢弃，中间的内容成为数组元素。
 * 重点：转义 "\."、无分隔符返回 1 段、中间空段保留、末尾空段丢弃、
 * "." 不转义会切出空数组、limit 重载控制切分次数与尾部空段。
 */
class SplitDemo_03 {
    public static void show(String label, String[] parts) {
        System.out.println(label + " -> " + parts.length + " 段: " + Arrays.toString(parts));
    }

    public static void main(String[] args) {
        // 1. 正常切分："." 是正则元字符，切普通点必须写 "\."（源码里是 "\\."）
        show("\"release.21\".split(\"\\\\.\")", "release.21".split("\\."));
        // 2. 多个分隔符：两个点切三段，点本身被丢弃（VersionOrder 靠段数判格式）
        show("\"patch.24.05\".split(\"\\\\.\")", "patch.24.05".split("\\."));
        // 3. 找不到分隔符：返回只含原串的数组，长度为 1，不是空也不是 null
        show("\"24\".split(\"\\\\.\")", "24".split("\\."));
        // 4. 中间的段即使是空串也保留：两个连点之间夹了一段空
        show("\"a..b\".split(\"\\\\.\")", "a..b".split("\\."));
        // 5. 末尾的空段被自动丢弃："b" 后面虽然还有点，尾部空段不留
        show("\"a.b..\".split(\"\\\\.\")", "a.b..".split("\\."));
        // 6. 经典坑："." 正则是"任意字符"，等于每个字符都是分隔符，全切成空串后剩空数组
        show("\"release.21\".split(\".\")", "release.21".split("."));
        // 7. limit 重载：负数表示不丢弃末尾空段（对比第 5 行）
        show("\"a.b..\".split(\"\\\\.\", -1)", "a.b..".split("\\.", -1));
        // 8. limit = 2：最多切 1 刀，后面整体留作最后一段
        show("\"patch.24.05\".split(\"\\\\.\", 2)", "patch.24.05".split("\\.", 2));
    }
}

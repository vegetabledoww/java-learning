// 题面：见同目录 VideoService.md

public class VideoService {

    // 频道状态信息（对应 C++ 的 class ChannelInfo），三种频道组成数组，下标即频道类型。
    public static class ChannelInfo {
        public int cap;   // 总的容量
        public int inUse; // 当前使用情况(occupied_numbers)
        public int fee;   // 单位时间费用
    }

    // 用户占用状态信息（对应 C++ 的 class UserInfo），数组下标即 userId。
    public static class UserInfo {
        public int flg;      // 当前是否被成功分配（1 表示已分配）
        public int id;       // 成功分配的id号（C++ 原样保留：逻辑中未赋值，实际以数组下标 userId 区分用户）
        public int reqType;  // 请求频道类型
        public int time;     // 时间(包含分配开始时间以及结束时间)
        public int realType; // 真实的频道分配类型
    }

    // 三种频道的状态：容量、已占用数量、单位时间费用，下标即频道类型。
    private final ChannelInfo[] chInfo = new ChannelInfo[3];
    // 用户状态表，下标即 userId（0 号不使用，userId 范围 1..1000）。
    private final UserInfo[] user = new UserInfo[1001];

    // 解法：将频道信息赋给成员变量（传出去）；Java 数组没有 C++ 的值初始化，先补齐对象再赋值。
    public VideoService(int[] channels, int[] charge) {
        for (int i = 0; i < chInfo.length; i++) {
            chInfo[i] = new ChannelInfo(); // 对应 C++ 的 array<ChannelInfo, 3> chInfo = {} 值初始化
        }
        for (int i = 0; i < user.length; i++) {
            user[i] = new UserInfo(); // 对应 C++ 的 array<UserInfo, 1001> user = {} 值初始化
        }
        for (int i = 0; i < channels.length; i++) {
            chInfo[i].cap = channels[i];
            chInfo[i].fee = charge[i];
        }
    }

    // 解法：getChannel 从请求类型向更高类型寻找空闲频道；成功则记录申请时间、请求类型和实际占用类型。
    public boolean AllocateChannel(int time, int userId, int videoType) {
        int[] realType = {videoType}; // 用单元素数组模拟 C++ 的 int& 出参
        if (getChannel(time, videoType, realType)) {
            user[userId].flg = 1; // 1表示已经分配成功
            user[userId].realType = realType[0];
            user[userId].reqType = videoType;
            user[userId].time = time;
            return true;
        }
        return false;
    }

    // 解法：按请求类型的单位费用计算本次使用费用，释放真实占用频道并触发高类型用户迁移。
    public int FreeChannel(int time, int userId) {
        if (user[userId].flg == 0) {
            return -1;
        }
        int fee = chInfo[user[userId].reqType].fee; // 单位时间费用，按照请求时间计费
        int ret = (time - user[userId].time) * fee; // 总的费用
        user[userId].flg = 0;                       // 维护该类型信息为0，表示已经被释放掉
        FreeUper(user[userId].realType);            // 释放掉真实占用频道
        return ret;
    }

    // 解法：返回用户实际占用的频道类型；未成功分配返回 -1。
    public int QueryChannel(int userId) {
        if (user[userId].flg == 0) {
            return -1;
        }
        return user[userId].realType; // 返回真实占用频道类型
    }

    // 解法：从 videoType 向上逐个类型寻找有空余容量的频道；realType[0] 模拟 C++ 的引用出参。
    public boolean getChannel(int time, int videoType, int[] realType) {
        // 从低往高找可用通道
        for (int i = videoType; i < 3; i++) {
            if (chInfo[i].cap > chInfo[i].inUse) {
                chInfo[i].inUse++; // 当前用户使用的频道数量增加1
                realType[0] = i;
                return true;
            }
        }
        return false;
    }

    // 解法：释放一个 type 类型频道，并把申请类型不高于 type、实际占用更高类型的用户迁移过来，递归释放其原频道。
    public void FreeUper(int type) {
        chInfo[type].inUse--;
        // 只释放了一个通道 找到一个申请类型 <释放类型的用户
        int id = -1;
        for (int i = 1; i < user.length; i++) { // userId 从 1 开始，与 C++ 的循环起点一致
            if (user[i].flg != 1) {
                continue;
            }
            // 占用带宽高于释放通道的带宽  所申请带宽不高于释放通道的带宽
            if (user[i].realType > type && user[i].reqType <= type) {
                // 优先选择占用带宽最高的用户；如果还有多个，则选择其中 userId 最小的 由于id按照从小到大排列 默认满足id最小
                if (id == -1 || (user[i].realType > user[id].realType)) {
                    id = i;
                }
            }
        }
        // 找到占用的user 修改真实使用通道 并且继续释放
        if (id != -1) {
            int realType = user[id].realType;
            user[id].realType = type;
            chInfo[type].inUse++;
            FreeUper(realType);
        }
    }

    // 比较期望值与实际值，按 "case N: expected = ..., actual = ..., PASS/FAIL" 输出一行。
    // 返回 0 表示通过，返回 1 表示失败，便于 main 累加失败数量。
    private static int CheckResult(int caseNo, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        System.out.println("case " + caseNo + ": expected = " + expected
                + ", actual = " + actual + ", " + (passed ? "PASS" : "FAIL"));
        return passed ? 0 : 1;
    }

    // 运行题面两个示例的完整调用序列（示例 1 与 C++ main 的调用一致，并补充示例 2 的迁移场景）。
    public static void main(String[] args) {
        int failed = 0;
        int total = 0;

        // 示例 1：类型 1 满后升级到类型 2；再申请时类型 1 和 2 都满则失败；按请求类型计费释放。
        VideoService service = new VideoService(new int[]{8, 1, 1}, new int[]{10, 15, 30});
        failed += CheckResult(++total, true, service.AllocateChannel(3, 107, 1));  // 实际分配类型 1
        failed += CheckResult(++total, true, service.AllocateChannel(3, 108, 1));  // 类型 1 已满，实际分配类型 2
        failed += CheckResult(++total, false, service.AllocateChannel(5, 110, 1)); // 类型 1 和 2 都已满
        failed += CheckResult(++total, 2, service.QueryChannel(108));              // 108 实际占用类型 2
        failed += CheckResult(++total, 150, service.FreeChannel(13, 108));         // (13 - 3) * 15 = 150

        // 示例 2：释放类型 0 频道后，占用类型 2 且请求类型 0 的用户 103 迁移到类型 0。
        VideoService service2 = new VideoService(new int[]{1, 1, 1}, new int[]{10, 20, 30});
        failed += CheckResult(++total, true, service2.AllocateChannel(0, 101, 0)); // 实际分配类型 0
        failed += CheckResult(++total, true, service2.AllocateChannel(0, 102, 0)); // 实际分配类型 1
        failed += CheckResult(++total, true, service2.AllocateChannel(0, 103, 0)); // 实际分配类型 2
        failed += CheckResult(++total, 50, service2.FreeChannel(5, 101));          // (5 - 0) * 10 = 50；103 从类型 2 迁移到类型 0
        failed += CheckResult(++total, 0, service2.QueryChannel(103));             // 迁移后 103 实际占用类型 0

        System.out.println((total - failed) + "/" + total + " passed");
        if (failed != 0) {
            System.exit(1);
        }
    }
}

/*
收获点：
1. 初始化时一般将给定的信息传出来，即将信息赋值给成员变量
2. 如果给定的信息包含多组不同的数据，那么使用一个class将其包含
3. 使用辅助函数实现代码
*/

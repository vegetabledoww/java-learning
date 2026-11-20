# 视频频道资源管理系统

> 对应实现：VideoService.java（main 自带测试，10/10 passed）

某视频服务提供 3 种频道，频道类型依次为 0、1、2，类型越大表示频道等级越高。
channels[i] 表示类型 i 的频道总容量，charge[i] 表示类型 i 的单位时间费用。

请实现 VideoService 类，完成频道分配、释放和查询功能。

1. VideoService(channels, charge)
   使用 channels 和 charge 初始化 3 种频道的容量及费用。

2. AllocateChannel(time, userId, videoType)
   为用户 userId 申请类型 videoType 的频道。
   优先分配请求类型；如果该类型已满，则按照类型从低到高依次寻找更高类型的频道。
   分配成功返回 true，并记录用户的申请时间、请求类型和实际占用类型；
   如果没有可用频道，返回 false。

3. FreeChannel(time, userId)
   释放用户当前实际占用的频道。如果用户没有成功分配频道，返回 -1。
   否则返回本次使用费用：

       (释放时间 - 分配时间) * 请求类型的单位时间费用

   释放频道后，需要尽量让正在占用较高类型频道的用户迁移到刚释放的较低类型频道：
   - 该用户的请求类型必须不高于刚释放的频道类型；
   - 优先迁移当前实际占用类型最高的用户；
   - 如果实际占用类型相同，优先迁移 userId 较小的用户；
   - 用户迁移后，其原来占用的较高类型频道也被释放，并继续按照相同规则处理。

4. QueryChannel(userId)
   如果用户正在使用频道，返回其实际占用的频道类型；否则返回 -1。

## 题目保证

- 1 <= userId <= 1000，0 <= videoType <= 2；
- time 按非递减顺序给出，释放时间不早于分配时间；
- 同一用户只有在未占用频道时才会再次申请。

## 示例 1

```
VideoService service({8, 1, 1}, {10, 15, 30});
service.AllocateChannel(3, 107, 1);  // 返回 true，实际分配类型 1
service.AllocateChannel(3, 108, 1);  // 返回 true，类型 1 已满，实际分配类型 2
service.AllocateChannel(5, 110, 1);  // 返回 false，类型 1 和 2 都已满
service.QueryChannel(108);           // 返回 2
service.FreeChannel(13, 108);        // 返回 (13 - 3) * 15 = 150
```

## 示例 2

```
VideoService service({1, 1, 1}, {10, 20, 30});
service.AllocateChannel(0, 101, 0);  // 返回 true，实际分配类型 0
service.AllocateChannel(0, 102, 0);  // 返回 true，实际分配类型 1
service.AllocateChannel(0, 103, 0);  // 返回 true，实际分配类型 2
service.FreeChannel(5, 101);         // 返回 50；用户 103 从类型 2 迁移到类型 0
service.QueryChannel(103);           // 返回 0
```

来源：D:\Code\C++code\05_design_problems\video_service（C++ 原题，已忠实移植为 Java）

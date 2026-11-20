# 周期定时器系统

> 对应实现：TimerSystem.java（main 自带测试，8/8 passed）

给定多个定时器的周期，实现定时器的启动、停止和系统时间推进功能。
启动定时器后，它第一次超时的时间为“当前系统时间 + 定时器周期”，
以后每经过一个周期再次超时。

RunTimerSystem(nowTime) 返回当前时间推进到 nowTime 期间产生的全部事件，
事件格式为 {超时时间, 定时器ID}，先按时间升序排列，同一时刻按 ID 升序排列。

## 接口说明

1. TimerSystem(timers)
   创建定时器系统。timers[i] 表示 i 号定时器的周期。
   系统初始时间为 0，所有定时器初始时都未启动。

2. TimerStart(timerId)
   启动指定定时器，第一次超时时间为“当前系统时间 + 对应周期”。
   如果该定时器已经启动，再次调用会从当前系统时间重新计时。
   timerId 合法时返回 true，否则返回 false。

3. TimerStop(timerId)
   停止指定定时器。停止后不再产生新的超时事件，已经返回的事件不受影响。
   timerId 合法时返回 true，否则返回 false。

4. RunTimerSystem(nowTime)
   将系统时间推进到 nowTime，返回推进过程中所有已启动定时器产生的超时事件。
   返回值中的 pair<int, int> 表示 {超时时间, 定时器ID}。
   调用结束后，系统当前时间更新为 nowTime。

题目保证所有周期大于 0，并且 nowTime 按非递减顺序给出。

## 示例一

输入：

```
TimerSystem timerSystem({3, 5});
timerSystem.TimerStart(0);
timerSystem.TimerStart(1);
timerSystem.RunTimerSystem(10);
```

输出：

```
{{3, 0}, {5, 1}, {6, 0}, {9, 0}, {10, 1}}
```

解释：0 号定时器每 3 个时间单位超时，1 号定时器每 5 个时间单位超时。

## 示例二

输入：

```
TimerSystem timerSystem({2, 4});
timerSystem.TimerStart(0);
timerSystem.RunTimerSystem(3);
timerSystem.TimerStop(0);
timerSystem.TimerStart(1);
timerSystem.RunTimerSystem(8);
```

输出：

```
第一次运行返回 {{2, 0}}
第二次运行返回 {{7, 1}}
```

解释：第一次运行后当前时间为 3。此时停止 0 号定时器，并启动 1 号定时器，
     所以 1 号定时器第一次超时的时间是 3 + 4 = 7。

来源：D:\Code\C++code\05_design_problems\timer_system（C++ 原题，已忠实移植为 Java）

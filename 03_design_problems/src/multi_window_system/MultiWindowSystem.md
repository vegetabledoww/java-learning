# 多窗口事件分发系统（根据用户代码与示例整理的学习题）

> 对应实现：MultiWindowSystem.java（main 自带测试，74/74 passed）

屏幕有 1000 行、1000 列，可点击坐标为 0 <= row,col < 1000。
窗口左上角为 (row,col)，width 表示横向列数，height 表示纵向行数。
窗口覆盖 [row,row+height) × [col,col+width)，上、左边界包含，下、右边界不包含。
多个窗口可以重叠，点击只分发给覆盖该点且层级最高的一个窗口。

## 实现 MultiWindowSys 的接口

1. MultiWindowSys()：初始化空系统。
2. CreateWindow(id,row,col,width,height)：ID 已存在返回 false，系统不变；
   否则创建窗口并置顶，返回 true。沿用用户示例：允许部分或完全离屏创建。
3. DestroyWindow(id)：删除该窗口并返回 true；不存在返回 false。
   其余窗口的位置和相对层级不变，删除后该 ID 可以重新使用。
4. MoveWindow(id,dstRow,dstCol)：只改变左上角，尺寸不变。
   ID 不存在，或新位置与屏幕没有正面积交集，返回 false，系统不变；
   否则移动并置顶，返回 true。若仍与屏幕相交，移动到原位置也成功并置顶。
5. DispatchClickEvent(row,col)：返回命中的最高层窗口 ID，并将该窗口置顶。
   没有命中返回 -1，系统不变。本学习版补充约定：屏幕外点击同样返回 -1。

## 输入约定

ID 为非负 int，width 和 height 为正 int，坐标可为负数；
不额外处理非法尺寸。边界加法可能超过 int，使用 long long 计算。
成功创建、移动和命中点击的总次数保证在 long long 范围内。

## 示例一（一个新系统，按顺序调用）

```
CreateWindow(1,0,0,100,100)       -> true
CreateWindow(2,50,50,100,100)     -> true
CreateWindow(3,75,75,100,100)     -> true
CreateWindow(1,10,10,50,50)       -> false
DispatchClickEvent(80,80)        -> 3
MoveWindow(1,900,900)            -> true
MoveWindow(1,2000,2000)          -> false
DispatchClickEvent(950,950)      -> 1
```

解释：新建的窗口 3 在重叠区域最上方；窗口 1 第二次移动失败，仍在 (900,900)。

## 示例二（另一个新系统，按顺序调用）

```
CreateWindow(1,0,0,100,100)       -> true
CreateWindow(2,50,50,100,100)     -> true
CreateWindow(3,75,75,100,100)     -> true
DispatchClickEvent(10,10)        -> 1
DispatchClickEvent(80,80)        -> 1
DestroyWindow(1)                 -> true
DispatchClickEvent(80,80)        -> 3
```

解释：(10,10) 只有窗口 1 覆盖。点中它后，其层级必须超过所有窗口，
而不只是超过当前位置的候选窗口；删除后露出的最高层窗口为 3。

来源：D:\Code\C++code\05_design_problems\multi_window_system（C++ 原题，已忠实移植为 Java）

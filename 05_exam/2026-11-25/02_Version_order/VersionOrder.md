# 版本号排序（版本号分析）

> 对应实现：VersionOrder.java（自测入口 VersionOrderMain.java，6/6 passed）

网元设备随着版本的演进发布两种性质的版本：

正式版本：格式固定为两段，即 release.xx，xx 为固定的两位数字，表示大版本号，
如 release.23、release.24 等。

补丁版本：格式固定为三段，即 patch.xx.yy，xx 以及 yy 都是两位数字，
xx 是大版本号，yy 为小版本号，表示补丁版本。

现给出一批版本 versions，请将其中的正式版本按如下规则排序返回：

1. 首先，按照补丁个数降序
2. 其次，按照大版本号升序

## 接口说明

sortVersion(versions)

从 versions 中筛出正式版本（release.xx），统计每个大版本号拥有的补丁版本个数，
按"补丁个数降序、大版本号升序"排序后返回 "release.xx" 形式的列表。
只有补丁、没有对应正式版本的大版本号不出现在结果中。

## 示例

输入：

```
["release.21","release.23","patch.21.01","patch.23.02","patch.24.05","release.24","release.09","patch.24.06"]
```

输出：

```
["release.24","release.21","release.23","release.09"]
```

解释：24 号有 2 个补丁（patch.24.05、patch.24.06）排最前；
     21、23 各 1 个补丁，按大版本号升序为 21、23；09 无补丁垫底。

来源：2026-11-25 考试真题第二题

# testKmp

这个仓库现在包含一个最小化 Kotlin Multiplatform（KMP）示例，目标是把 H5 项目里
“pay attention（注意事项）”相关逻辑沉淀到共享层。

## 目录

- `shared/src/commonMain`：跨平台共享逻辑
- `shared/src/jsMain`：H5（JS）平台实现
- `shared/src/jvmMain`：JVM 平台实现

## Pay Attention 共享能力

核心入口：

- `PayAttentionGuide.h5MigrationItems()`：返回 H5 迁移注意事项列表
- `PayAttentionGuide.summary()`：返回当前平台摘要文本

示例数据包括：

1. 统一接口契约
2. 状态管理收敛
3. 错误码和文案对齐
4. 输入校验复用
package com.testkmp.payattention

data class PayAttentionItem(
    val id: String,
    val title: String,
    val detail: String,
    val tag: String = "pay-attention",
)

object PayAttentionGuide {
    fun h5MigrationItems(): List<PayAttentionItem> {
        return listOf(
            PayAttentionItem(
                id = "kmp-interface-contract",
                title = "统一接口契约",
                detail = "把 H5 与原生共同依赖的业务规则放到 commonMain，避免双端实现不一致。",
            ),
            PayAttentionItem(
                id = "state-management",
                title = "状态管理收敛",
                detail = "在 KMP 层输出稳定状态对象，前端 UI 只做渲染，减少页面逻辑分叉。",
            ),
            PayAttentionItem(
                id = "error-mapping",
                title = "错误码和文案对齐",
                detail = "统一错误码与提示语映射，避免 H5 和其它端提示差异。",
            ),
            PayAttentionItem(
                id = "data-validation",
                title = "输入校验复用",
                detail = "将输入合法性校验放在 commonMain，保证所有平台执行同一套规则。",
            ),
        )
    }

    fun summary(): String {
        val platform = platformName()
        return "Pay Attention checklist for $platform"
    }
}

package io.netbot.common.infrastructure.suggest

data class SuggestResult(
    val type: SuggestType,
    val id: String,
    val name: String
)
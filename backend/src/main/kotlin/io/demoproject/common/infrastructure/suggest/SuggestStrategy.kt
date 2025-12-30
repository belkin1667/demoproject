package io.demoproject.common.infrastructure.suggest

// AICODE-NOTE: Strategy interface for suggest operations on different entity types
interface SuggestStrategy {
    fun getSuggestions(searchClause: String, limit: Int): List<SuggestResult>

    fun getSuggestType(): SuggestType
}

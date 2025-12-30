package io.demoproject.common.infrastructure.suggest

import org.springframework.stereotype.Service

// AICODE-NOTE: Main suggest service using strategy pattern for different entity types
@Service
class SuggestService(
    private val strategies: Map<SuggestType, SuggestStrategy>
) {
    fun getSuggestions(type: SuggestType, searchClause: String, limit: Int): List<SuggestResult> {
        val strategy = strategies[type]
        return strategy?.getSuggestions(searchClause, limit) ?: throw IllegalArgumentException("Unknown suggest type: $type")
    }
}

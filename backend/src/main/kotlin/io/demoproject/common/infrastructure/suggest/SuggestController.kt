package io.demoproject.common.infrastructure.suggest

import io.demoproject.user.domain.User
import org.springframework.web.bind.annotation.*

// AICODE-NOTE: REST controller for suggest operations across different entity types
@RestController
@RequestMapping("/api/suggest")
class SuggestController(
    private val suggestService: SuggestService
) {

    @GetMapping
    fun getSuggestions(
        @RequestParam type: SuggestType,
        @RequestParam searchClause: String,
        @RequestParam(defaultValue = "10") limit: Int,
        user: User
    ): List<SuggestResult> {
        return suggestService.getSuggestions(type, searchClause, limit)
    }
}

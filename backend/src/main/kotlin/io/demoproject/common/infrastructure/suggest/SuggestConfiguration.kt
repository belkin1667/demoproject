package io.demoproject.common.infrastructure.suggest

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

// AICODE-NOTE: Configuration to wire up suggest strategies with their corresponding types
@Configuration
class SuggestConfiguration {
    
    @Bean
    fun suggestStrategies(strategies: List<SuggestStrategy>): Map<SuggestType, SuggestStrategy> {
        return strategies.associateBy { it.getSuggestType() }
    }
}

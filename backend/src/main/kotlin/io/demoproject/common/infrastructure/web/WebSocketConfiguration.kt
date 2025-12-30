package io.demoproject.common.infrastructure.web

import org.springframework.context.annotation.Configuration
import org.springframework.web.socket.config.annotation.EnableWebSocket
import org.springframework.web.socket.config.annotation.WebSocketConfigurer
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry

@Configuration
@EnableWebSocket
class WebSocketConfiguration : WebSocketConfigurer {

    override fun registerWebSocketHandlers(registry: WebSocketHandlerRegistry) {
        // WebSocket handlers will be registered here when implemented
        // registry.addHandler(resourcePlanningHandler, "/ws/resource-planning")
        //     .setAllowedOrigins("*")
    }
}

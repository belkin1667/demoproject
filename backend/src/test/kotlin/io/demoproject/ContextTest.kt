package io.demoproject

import io.demoproject.common.infrastructure.BaseIntegrationTest
import org.junit.jupiter.api.Test

class ContextTest : BaseIntegrationTest() {

    @Test
    fun contextLoads() {
        // This test verifies that the Spring application context loads successfully
        // with a real PostgreSQL database
        // If this test passes, it means all beans are properly configured and autowired
    }
}

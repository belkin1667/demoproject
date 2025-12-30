package io.demoproject.common.infrastructure

import com.fasterxml.jackson.databind.ObjectMapper
import io.demoproject.user.domain.UserRepository
import org.junit.jupiter.api.BeforeEach
import org.slf4j.LoggerFactory
import org.junit.jupiter.api.extension.ExtendWith
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.MockMvc
import javax.sql.DataSource

// AICODE-NOTE: Base class for integration tests with automatic database cleanup
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(TestSecurityConfig::class)
@ExtendWith(CleanupBeforeAndAfterEachDbExtension::class)
abstract class BaseIntegrationTest {

    protected var logger = LoggerFactory.getLogger(BaseIntegrationTest::class.java)

    @Autowired
    protected lateinit var mockMvc: MockMvc

    @Autowired
    protected lateinit var objectMapper: ObjectMapper

    @Autowired
    protected lateinit var dataSource: DataSource

    @Autowired
    protected lateinit var userRepository: UserRepository


    @BeforeEach
    fun setUp() {

    }

}

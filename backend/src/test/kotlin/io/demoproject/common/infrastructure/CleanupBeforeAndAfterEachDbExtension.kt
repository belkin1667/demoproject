package io.demoproject.common.infrastructure

import org.junit.jupiter.api.extension.AfterEachCallback
import org.junit.jupiter.api.extension.BeforeEachCallback
import org.junit.jupiter.api.extension.ExtensionContext
import org.slf4j.LoggerFactory
import org.springframework.core.io.ClassPathResource
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator
import org.springframework.test.context.junit.jupiter.SpringExtension
import javax.sql.DataSource

// AICODE-NOTE: JUnit 5 extension to truncate all tables after each test for database cleanup
// This is more efficient than @DirtiesContext which restarts the entire Spring context
class CleanupBeforeAndAfterEachDbExtension : AfterEachCallback, BeforeEachCallback {

    private val logger = LoggerFactory.getLogger(CleanupBeforeAndAfterEachDbExtension::class.java)

    override fun afterEach(context: ExtensionContext) {
        val dataSource = SpringExtension.getApplicationContext(context).getBean("dataSource", DataSource::class.java)
        truncateTables(dataSource)
    }

    override fun beforeEach(context: ExtensionContext) {
        val dataSource = SpringExtension.getApplicationContext(context).getBean("dataSource", DataSource::class.java)
        truncateTables(dataSource)
    }

    private fun truncateTables(dataSource: DataSource) {
        val scriptName = "truncate.sql"
        val resourceDatabasePopulator = ResourceDatabasePopulator()
        val truncateScript = ClassPathResource(scriptName)

        resourceDatabasePopulator.addScript(truncateScript)

        if (logger.isDebugEnabled) {
            logger.debug("Executing script: {}", scriptName)
            truncateScript.inputStream.bufferedReader().use { reader ->
                logger.debug(reader.readLines().joinToString("\n"))
            }
        }

        resourceDatabasePopulator.execute(dataSource)
    }
}

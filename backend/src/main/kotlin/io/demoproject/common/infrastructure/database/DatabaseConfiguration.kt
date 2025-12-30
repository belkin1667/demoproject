package io.demoproject.common.infrastructure.database

import org.springframework.context.annotation.Configuration
import org.springframework.data.jdbc.repository.config.EnableJdbcRepositories

@Configuration
@EnableJdbcRepositories(basePackages = ["io.demoproject"])
class DatabaseConfiguration


package io.demoproject.common.domain

import org.springframework.data.domain.Pageable
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource

abstract class Specification(
    baseSql: String,
    fieldsMappingSql: String,
    private val defaultOrderBySql: String
) {
    companion object {
        private const val SELECT_PART_PLACEHOLDER = ":selectPart"
        private const val CONDITIONS_PLACEHOLDER = ":conditions"
    }

    protected val conditions: MutableList<String> = mutableListOf()
    val parameters: MapSqlParameterSource = MapSqlParameterSource()

    private val baseQuerySql: String = baseSql.replace(SELECT_PART_PLACEHOLDER, fieldsMappingSql)
    private val baseCountSql: String = baseSql.replace(SELECT_PART_PLACEHOLDER, "COUNT(*)")

    fun toQuerySql(): String = getFullSql(baseQuerySql)

    fun toQuerySqlPageable(pageable: Pageable): String {
        return if (pageable.isUnpaged) {
            """
                ${getFullSql(baseQuerySql)}
                $defaultOrderBySql
            """.trimIndent()
        } else {
            """
                ${getFullSql(baseQuerySql)}
                $defaultOrderBySql
                LIMIT ${pageable.pageSize} OFFSET ${pageable.offset}
            """.trimIndent()
        }
    }

    fun toCountSql(): String = getFullSql(baseCountSql)

    private fun getFullSql(baseSql: String): String {
        return if (conditions.isEmpty()) {
            baseSql.replace(CONDITIONS_PLACEHOLDER, "true")
        } else {
            baseSql.replace(CONDITIONS_PLACEHOLDER, conditions.joinToString(" AND "))
        }
    }

    protected fun <E : Enum<E>> getEnumNames(values: Collection<E>): Set<String> {
        return values.map { it.name }.toSet()
    }
}
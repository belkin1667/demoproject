
package io.demoproject.common.domain

import org.springframework.data.domain.Pageable
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.jdbc.core.DataClassRowMapper
import org.springframework.jdbc.core.RowMapper

interface BaseQueryService {
    val namedParameterJdbcTemplate: NamedParameterJdbcTemplate

    fun getTotalCount(specification: Specification): Long {
        val sql = specification.toCountSql()
        val parameters = specification.parameters
        return namedParameterJdbcTemplate.queryForObject(sql, parameters, Long::class.java)!!
    }

    fun <T> executeQueryAndGetItems(
        specification: Specification,
        pageable: Pageable,
        tClass: Class<T>
    ): List<T> {
        val sql = specification.toQuerySqlPageable(pageable)
        val parameters = specification.parameters

        return namedParameterJdbcTemplate.query(
            sql,
            parameters,
            DataClassRowMapper(tClass)
        )
    }

    fun <T> executeQueryAndGetItemsWithRowMapper(
        specification: Specification,
        pageable: Pageable,
        rowMapper: RowMapper<T>
    ): List<T> {
        val sql = specification.toQuerySqlPageable(pageable)
        val parameters = specification.parameters

        return namedParameterJdbcTemplate.query(
            sql,
            parameters,
            rowMapper
        )
    }

    fun <T> executeQueryAndGetItems(
        specification: Specification,
        tClass: Class<T>
    ): List<T> {
        val sql = specification.toQuerySql()
        val parameters = specification.parameters

        return namedParameterJdbcTemplate.query(
            sql,
            parameters,
            DataClassRowMapper(tClass)
        )
    }
}
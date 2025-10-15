package de.wodar.pgcustombench

import org.postgresql.util.PGobject
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.core.convert.converter.Converter
import org.springframework.data.jdbc.core.convert.JdbcCustomConversions
import org.springframework.data.jdbc.core.mapping.JdbcValue
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor
import java.sql.JDBCType


@SpringBootApplication
class PgcustombenchApplication {
    @Bean
    fun jdbcCustomConversion(): JdbcCustomConversions {
        return JdbcCustomConversions(
            listOf(
                object : Converter<Map<String, String>, JdbcValue> {
                    override fun convert(source: Map<String, String>): JdbcValue {
                        val pgObject = PGobject()
                        pgObject.type = "hstore"
                        pgObject.value = source
                            .map { (key, value) -> "$key=>\"$value\"" }
                            .joinToString()

                        return JdbcValue.of(pgObject, JDBCType.OTHER)
                    }
                }
            )
        )
    }

    @Bean
    fun taskExecutor(): ThreadPoolTaskExecutor {
        val taskExecutor = ThreadPoolTaskExecutor()
        taskExecutor.corePoolSize = 200
        taskExecutor.maxPoolSize = 400
        taskExecutor.queueCapacity = 2000
        return taskExecutor
    }
}

fun main(args: Array<String>) {
    runApplication<PgcustombenchApplication>(*args)
}

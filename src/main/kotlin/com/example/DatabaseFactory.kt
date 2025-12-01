package com.example

import com.example.repository.WellsTable
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseFactory {

    fun init() {

        val jdbcUrl = System.getenv("JDBC_DATABASE_URL")
            ?: "jdbc:postgresql://localhost:5555/backend_db"

        val dbUser = System.getenv("JDBC_DATABASE_USERNAME")
            ?: "backend_user"

        val dbPass = System.getenv("JDBC_DATABASE_PASSWORD")
            ?: "backend_pass"

        val config = HikariConfig().apply {
            this.jdbcUrl = jdbcUrl
            driverClassName = "org.postgresql.Driver"
            username = dbUser
            password = dbPass
            maximumPoolSize = 5
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
            validate()
        }

        try {
            val dataSource = HikariDataSource(config)
            Database.connect(dataSource)

            transaction {
                SchemaUtils.create(WellsTable)
            }

            println("✅ Database connected successfully to $jdbcUrl as $dbUser")
        } catch (e: Exception) {
            // ÖNEMLİ: Artık burada exception fırlatmıyoruz, sadece log yazıyoruz
            println("⚠️ Could not connect to database: ${e.message}")
        }
    }
}

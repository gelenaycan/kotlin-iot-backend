package com.example.repository

import org.jetbrains.exposed.sql.Table

// Exposed table mapping PostgreSQL "wells" table
object WellsTable : Table("wells") {
    val id = varchar("id", 50)
    val name = varchar("name", 100)
    val location = varchar("location", 100)
    val status = varchar("status", 50)
    val pressure = double("pressure").nullable()
    val temperature = double("temperature").nullable()

    override val primaryKey = PrimaryKey(id)
}

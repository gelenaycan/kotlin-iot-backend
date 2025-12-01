package com.example.repository

import com.example.domain.Well
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq


class PostgresWellRepository {

    fun findAll(): List<Well> = transaction {
        WellsTable.selectAll().map { rowToWell(it) }
    }

    fun findById(id: String): Well? = transaction {
        WellsTable.select { WellsTable.id eq id }
            .map { rowToWell(it) }
            .singleOrNull()
    }

    fun create(well: Well): Well = transaction {
        WellsTable.insert {
            it[id] = well.id
            it[name] = well.name
            it[location] = well.location
            it[status] = well.status
            it[pressure] = well.pressure
            it[temperature] = well.temperature
        }
        well
    }

    fun update(id: String, well: Well): Well? = transaction {
        val updatedRows = WellsTable.update({ WellsTable.id eq id }) {
            it[name] = well.name
            it[location] = well.location
            it[status] = well.status
            it[pressure] = well.pressure
            it[temperature] = well.temperature
        }

        if (updatedRows == 0) null else well
    }

    fun delete(id: String): Boolean = transaction {
        WellsTable.deleteWhere { WellsTable.id eq id } > 0
    }

    // DTO Mapper
    private fun rowToWell(row: ResultRow) = Well(
        id = row[WellsTable.id],
        name = row[WellsTable.name],
        location = row[WellsTable.location],
        status = row[WellsTable.status],
        pressure = row[WellsTable.pressure],
        temperature = row[WellsTable.temperature]
    )
}

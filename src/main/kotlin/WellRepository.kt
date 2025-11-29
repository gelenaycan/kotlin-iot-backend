package com.example.repository

import com.example.domain.Well

interface WellRepository {
    fun findAll(): List<Well>
    fun findById(id: String): Well?
    fun create(well: Well): Well
    fun update(id: String, well: Well): Well?
    fun delete(id: String): Boolean
}

class InMemoryWellRepository : WellRepository {

    private val wells = mutableListOf(
        Well(
            id = "1",
            name = "Well Alpha",
            location = "Norway",
            status = "ACTIVE",
            pressure = 123.4,
            temperature = 56.7
        ),
        Well(
            id = "2",
            name = "Well Bravo",
            location = "Brazil",
            status = "INACTIVE",
            pressure = 98.2,
            temperature = 44.1
        )
    )

    override fun findAll(): List<Well> = wells

    override fun findById(id: String): Well? =
        wells.find { it.id == id }

    override fun create(well: Well): Well {
        wells.add(well)
        return well
    }

    override fun update(id: String, well: Well): Well? {
        val index = wells.indexOfFirst { it.id == id }
        if (index == -1) return null

        val updated = well.copy(id = id)
        wells[index] = updated
        return updated
    }

    override fun delete(id: String): Boolean =
        wells.removeIf { it.id == id }
}

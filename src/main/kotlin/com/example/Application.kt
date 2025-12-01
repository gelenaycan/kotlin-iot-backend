package com.example

import com.example.domain.Well
import com.example.repository.InMemoryWellRepository

// Logging
import io.ktor.server.plugins.calllogging.*

// CORS (new package)
import io.ktor.server.plugins.cors.routing.*
import io.ktor.http.HttpMethod
import io.ktor.http.HttpHeaders

// Ktor Core
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*

// Plugins
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.response.*
import io.ktor.server.request.*
import io.ktor.server.routing.*

// Serialization + HTTP
import io.ktor.http.*
import kotlinx.serialization.json.Json
import io.ktor.serialization.kotlinx.json.*

import com.example.repository.PostgresWellRepository


fun main() {
    embeddedServer(Netty, port = 8080, module = Application::module)
        .start(wait = true)
}

fun Application.module() {

    DatabaseFactory.init() //so database connected

    val wellRepository = PostgresWellRepository()



    install(CallLogging) {
        level = org.slf4j.event.Level.INFO
        filter { call -> call.request.path().startsWith("/") }
    }

    install(ContentNegotiation) {
        json(
            Json {
                prettyPrint = true
                ignoreUnknownKeys = true
            }
        )
    }
    install(CORS) {
        anyHost()
        allowMethod(HttpMethod.Get)
        allowMethod(HttpMethod.Post)
        allowMethod(HttpMethod.Put)
        allowMethod(HttpMethod.Delete)
        allowHeader(HttpHeaders.ContentType)
    }



    install(StatusPages) {
        exception<Throwable> { call, cause ->
            val error = mapOf(
                "error" to (cause.message ?: "unknown"),
                "type" to cause::class.simpleName
            )
            call.respond(HttpStatusCode.InternalServerError, error)
        }
    }

    routing {
        get("/") {
            call.respondText("Hello from IoT backend")
        }

        get("/health") {
            val body = mapOf(
                "status" to "OK",
                "service" to "iot-backend",
                "uptime" to "unknown"
            )
            call.respond(HttpStatusCode.OK, body)
        }
        get("/wells") {
            val wells = wellRepository.findAll()
            call.respond(HttpStatusCode.OK, wells)
        }

        get("/wells/{id}") {
            val id = call.parameters["id"]

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "Missing id parameter")
                return@get
            }

            val well = wellRepository.findById(id)

            if (well == null) {
                call.respond(HttpStatusCode.NotFound, "Well not found")
            } else {
                call.respond(HttpStatusCode.OK, well)
            }
        }
        post("/wells") {
            val body = call.receive<Well>()  // 1) JSON -> Well

            val created = wellRepository.create(body)  // 2) add to repoo

            call.respond(HttpStatusCode.Created, created)  // 3) 201 + body
        }
        put("/wells/{id}") {
            val id = call.parameters["id"]

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "Missing id parameter")
                return@put
            }

            val body = call.receive<Well>()  // 1) JSON body to Well

            val updated = wellRepository.update(id, body)  // 2) repo update

            if (updated == null) {
                call.respond(HttpStatusCode.NotFound, "Well not found")
            } else {
                call.respond(HttpStatusCode.OK, updated)  // 3) updated response
            }
        }
        delete("/wells/{id}") {
            val id = call.parameters["id"]

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "Missing id parameter")
                return@delete
            }

            val deleted = wellRepository.delete(id)

            if (!deleted) {
                call.respond(HttpStatusCode.NotFound, "Well not found")
            } else {
                call.respond(HttpStatusCode.NoContent)  // 204
            }
        }






    }
}



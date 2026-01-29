package simulations


import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class MesmoAgendamentoConcorrenteSimulation extends Simulation {

  val httpProtocol = http
    .baseUrl("http://localhost:8080")
    .acceptHeader("application/json")
    .contentTypeHeader("application/json")

  val uuidFixo = java.util.UUID.randomUUID().toString

  println(s"🔑 UUID de teste: $uuidFixo")

  val examesFeeder = Array(
    Map("exameId" -> "HEMOGRAMA", "ordem" -> "1"),
    Map("exameId" -> "RAIO_X", "ordem" -> "2"),
    Map("exameId" -> "ULTRASSOM", "ordem" -> "3"),
    Map("exameId" -> "TOMOGRAFIA", "ordem" -> "4"),
    Map("exameId" -> "RESSONANCIA", "ordem" -> "5")
  ).circular

  val scn = scenario("Mesmo UUID - Exames Diferentes")
    .feed(examesFeeder)
    .exec(
      http("Send Event ${ordem} - ${exameId}")
        .post("/api/eventos")
        .body(StringBody(s"""{
          "uuid": "$uuidFixo",
          "exameId": "$${exameId}",
          "pacienteId": "PACIENTE_123"
        }""")).asJson
        .check(status.is(200))
    )

  setUp(
    scn.inject(
      atOnceUsers(5)
    )
  ).protocols(httpProtocol)
    .assertions(
      global.successfulRequests.percent.is(100)
    )
}
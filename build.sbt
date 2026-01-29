ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.13.12"  // ← Mudei aqui

lazy val root = (project in file("."))
  .settings(
    name := "gatlingtest"
  )
  .enablePlugins(GatlingPlugin)  // ← Movido para cá (melhor prática)

libraryDependencies ++= Seq(
  "io.gatling.highcharts" % "gatling-charts-highcharts" % "3.10.3" % "test",
  "io.gatling" % "gatling-test-framework" % "3.10.3" % "test",
  "io.gatling" % "gatling-http" % "3.10.3" % "test"
)
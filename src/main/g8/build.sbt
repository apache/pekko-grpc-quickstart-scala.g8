name := "pekko-grpc-quickstart-scala"

version := "1.0"

scalaVersion := "$scala_version$"

lazy val pekkoVersion = "$pekko_version$"
lazy val pekkoGrpcVersion = "$pekko_grpc_version$"

enablePlugins(PekkoGrpcPlugin)

// Run in a separate JVM, to make sure sbt waits until all threads have
// finished before returning.
// If you want to keep the application running while executing other
// sbt tasks, consider https://github.com/spray/sbt-revolver/
fork := true

libraryDependencies ++= Seq(
  "org.apache.pekko" %% "pekko-actor-typed" % pekkoVersion,
  "org.apache.pekko" %% "pekko-stream" % pekkoVersion,
  "org.apache.pekko" %% "pekko-discovery" % pekkoVersion,
  "org.apache.pekko" %% "pekko-pki" % pekkoVersion,

  "ch.qos.logback" % "logback-classic" % "1.6.10",

  "org.apache.pekko" %% "pekko-actor-testkit-typed" % pekkoVersion % Test,
  "org.apache.pekko" %% "pekko-stream-testkit" % pekkoVersion % Test,
  "org.scalatest" %% "scalatest" % "3.2.20" % Test
)

addCommandAlias(
  "sortImports",
  """;scalafixEnable;scalafixAll OrganizeImports""")

addCommandAlias("applyCodeStyle", "scalafmtAll; scalafmtSbt")
addCommandAlias("checkCodeStyle", "scalafmtCheckAll; scalafmtSbtCheck")

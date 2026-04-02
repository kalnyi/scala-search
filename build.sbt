name := "scala-search"
version := "0.1.0"
scalaVersion := "2.13.12"

val akkaVersion     = "2.6.21"
val akkaHttpVersion = "10.2.10"

libraryDependencies ++= Seq(
  "com.typesafe.akka" %% "akka-http"             % akkaHttpVersion,
  "com.typesafe.akka" %% "akka-http-spray-json"  % akkaHttpVersion,
  "com.typesafe.akka" %% "akka-stream"           % akkaVersion,
  "com.typesafe.akka" %% "akka-actor-typed"      % akkaVersion,
  // test
  "com.typesafe.akka" %% "akka-http-testkit"     % akkaHttpVersion % Test,
  "com.typesafe.akka" %% "akka-stream-testkit"   % akkaVersion     % Test,
  "com.typesafe.akka" %% "akka-actor-testkit-typed" % akkaVersion  % Test,
  "org.scalatest"     %% "scalatest"             % "3.2.17"        % Test
)

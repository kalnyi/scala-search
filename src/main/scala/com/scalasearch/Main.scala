package com.scalasearch

import akka.actor.typed.ActorSystem
import akka.actor.typed.scaladsl.Behaviors
import akka.http.scaladsl.Http

import scala.io.StdIn

object Main extends App {

  implicit val system: ActorSystem[Nothing] =
    ActorSystem(Behaviors.empty, "scala-search")
  implicit val ec = system.executionContext

  val host = "localhost"
  val port = 8080

  val bindingFuture = Http().newServerAt(host, port).bind(Routes.route)

  println(s"Server running at http://$host:$port/  — press ENTER to stop.")
  StdIn.readLine()

  bindingFuture
    .flatMap(_.unbind())
    .onComplete(_ => system.terminate())
}

package com.scalasearch

import akka.http.scaladsl.marshallers.sprayjson.SprayJsonSupport._
import akka.http.scaladsl.model._
import akka.http.scaladsl.server.Directives._
import spray.json.DefaultJsonProtocol._
import Employee.format

import scala.io.Source
import scala.util.Using

object Routes {

  private def resource(name: String): String =
    Using(Source.fromResource(name))(_.mkString).getOrElse("")

  private val html:      String = resource("index.html")
  private val swaggerUi: String = resource("swagger-ui.html")
  private val apiDocs:   String = resource("swagger.json")

  val route =
    pathSingleSlash {
      get {
        complete(HttpEntity(ContentTypes.`text/html(UTF-8)`, html))
      }
    } ~
    path("search") {
      get {
        parameter("q") { query =>
          complete(EmployeeDb.search(query))
        }
      }
    } ~
    path("swagger") {
      get {
        complete(HttpEntity(ContentTypes.`text/html(UTF-8)`, swaggerUi))
      }
    } ~
    path("api-docs") {
      get {
        complete(HttpEntity(ContentTypes.`application/json`, apiDocs))
      }
    }
}

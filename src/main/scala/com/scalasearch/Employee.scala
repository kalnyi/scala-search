package com.scalasearch

import spray.json.DefaultJsonProtocol._
import spray.json.RootJsonFormat

case class Employee(name: String, surname: String, email: String)

object Employee {
  implicit val format: RootJsonFormat[Employee] = jsonFormat3(Employee.apply)
}

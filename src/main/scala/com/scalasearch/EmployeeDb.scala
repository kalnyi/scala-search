package com.scalasearch

import scala.io.Source
import scala.util.Using

object EmployeeDb {

  val employees: List[Employee] =
    Using(Source.fromResource("employees.csv")) { src =>
      src.getLines()
        .drop(1)                            // skip header row
        .map(_.split(",").map(_.trim))
        .collect { case Array(n, s, e) => Employee(n, s, e) }
        .toList
    }.getOrElse(Nil)

  def search(query: String): List[Employee] = {
    val q = query.trim.toLowerCase
    if (q.isEmpty) Nil
    else employees.filter { e =>
      e.name.toLowerCase.contains(q)    ||
      e.surname.toLowerCase.contains(q) ||
      e.email.toLowerCase.contains(q)
    }
  }
}

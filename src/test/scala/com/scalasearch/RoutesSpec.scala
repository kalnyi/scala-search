package com.scalasearch

import akka.http.scaladsl.model.StatusCodes
import akka.http.scaladsl.model.ContentTypes
import akka.http.scaladsl.testkit.ScalatestRouteTest
import akka.http.scaladsl.marshallers.sprayjson.SprayJsonSupport._
import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec
import spray.json.DefaultJsonProtocol._

class RoutesSpec extends AnyWordSpec with Matchers with ScalatestRouteTest {

  import Employee.format

  // ── Home page ─────────────────────────────────────────────────────────────

  "GET /" should {

    "return 200 OK" in {
      Get("/") ~> Routes.route ~> check {
        status shouldBe StatusCodes.OK
      }
    }

    "respond with HTML content type" in {
      Get("/") ~> Routes.route ~> check {
        contentType shouldBe ContentTypes.`text/html(UTF-8)`
      }
    }

    "include a search input in the page body" in {
      Get("/") ~> Routes.route ~> check {
        responseAs[String] should include("<input")
      }
    }
  }

  // ── Search endpoint ────────────────────────────────────────────────────────

  "GET /search" should {

    "return 200 OK for a valid query" in {
      Get("/search?q=alice") ~> Routes.route ~> check {
        status shouldBe StatusCodes.OK
      }
    }

    "respond with JSON content type" in {
      Get("/search?q=alice") ~> Routes.route ~> check {
        contentType shouldBe ContentTypes.`application/json`
      }
    }

    "return a matching employee for an exact first-name query" in {
      Get("/search?q=alice") ~> Routes.route ~> check {
        val employees = responseAs[List[Employee]]
        employees should have size 1
        employees.head.name    shouldBe "Alice"
        employees.head.surname shouldBe "Johnson"
        employees.head.email   shouldBe "alice.johnson@example.com"
      }
    }

    "return a matching employee when searching by surname" in {
      Get("/search?q=garcia") ~> Routes.route ~> check {
        val employees = responseAs[List[Employee]]
        employees should have size 1
        employees.head.name shouldBe "Frank"
      }
    }

    "return a matching employee when searching by email fragment" in {
      Get("/search?q=irene.taylor") ~> Routes.route ~> check {
        val employees = responseAs[List[Employee]]
        employees should have size 1
        employees.head.name shouldBe "Irene"
      }
    }

    "be case-insensitive" in {
      Get("/search?q=JAMES") ~> Routes.route ~> check {
        val employees = responseAs[List[Employee]]
        employees should have size 1
        employees.head.name shouldBe "James"
      }
    }

    "return all employees for a universally shared term" in {
      Get("/search?q=%40example.com") ~> Routes.route ~> check {   // @example.com URL-encoded
        val employees = responseAs[List[Employee]]
        employees should have size 10
      }
    }

    "return an empty list when nothing matches" in {
      Get("/search?q=zzznomatch") ~> Routes.route ~> check {
        status shouldBe StatusCodes.OK
        responseAs[List[Employee]] shouldBe empty
      }
    }

    "return an empty list for a blank query" in {
      Get("/search?q=") ~> Routes.route ~> check {
        status shouldBe StatusCodes.OK
        responseAs[List[Employee]] shouldBe empty
      }
    }

    "reject the request when the q parameter is missing" in {
      Get("/search") ~> Routes.route ~> check {
        handled shouldBe false
      }
    }
  }

  // ── Swagger UI ─────────────────────────────────────────────────────────────

  "GET /swagger" should {

    "return 200 OK" in {
      Get("/swagger") ~> Routes.route ~> check {
        status shouldBe StatusCodes.OK
      }
    }

    "respond with HTML content type" in {
      Get("/swagger") ~> Routes.route ~> check {
        contentType shouldBe ContentTypes.`text/html(UTF-8)`
      }
    }

    "reference the /api-docs spec URL" in {
      Get("/swagger") ~> Routes.route ~> check {
        responseAs[String] should include("/api-docs")
      }
    }
  }

  // ── OpenAPI spec ───────────────────────────────────────────────────────────

  "GET /api-docs" should {

    "return 200 OK" in {
      Get("/api-docs") ~> Routes.route ~> check {
        status shouldBe StatusCodes.OK
      }
    }

    "respond with JSON content type" in {
      Get("/api-docs") ~> Routes.route ~> check {
        contentType shouldBe ContentTypes.`application/json`
      }
    }

    "contain a valid OpenAPI version field" in {
      Get("/api-docs") ~> Routes.route ~> check {
        responseAs[String] should include("\"openapi\"")
      }
    }

    "document the /search path" in {
      Get("/api-docs") ~> Routes.route ~> check {
        responseAs[String] should include("\"/search\"")
      }
    }

    "describe the Employee schema" in {
      Get("/api-docs") ~> Routes.route ~> check {
        responseAs[String] should include("\"Employee\"")
      }
    }
  }
}

package com.scalasearch

import org.scalatest.matchers.should.Matchers
import org.scalatest.wordspec.AnyWordSpec

class EmployeeDbSpec extends AnyWordSpec with Matchers {

  "EmployeeDb" should {

    "load all 10 employees from CSV" in {
      EmployeeDb.employees should have size 10
    }

    "return results when searching by first name (exact, lowercase)" in {
      val results = EmployeeDb.search("alice")
      results should have size 1
      results.head shouldBe Employee("Alice", "Johnson", "alice.johnson@example.com")
    }

    "return results when searching by first name (mixed case)" in {
      val results = EmployeeDb.search("AlIcE")
      results should have size 1
      results.head.name shouldBe "Alice"
    }

    "return results when searching by surname" in {
      val results = EmployeeDb.search("smith")
      results should have size 1
      results.head shouldBe Employee("Bob", "Smith", "bob.smith@example.com")
    }

    "return results when searching by email" in {
      val results = EmployeeDb.search("grace.lee@example.com")
      results should have size 1
      results.head.name shouldBe "Grace"
    }

    "return multiple results for a shared partial match" in {
      // all emails share "@example.com"
      val results = EmployeeDb.search("@example.com")
      results should have size 10
    }

    "return multiple results when the term matches several employees" in {
      // "on" appears in Johnson, Wilson, Anderson
      val results = EmployeeDb.search("on")
      results.map(_.surname) should contain allOf ("Johnson", "Wilson", "Anderson")
    }

    "return an empty list for a blank query" in {
      EmployeeDb.search("")    shouldBe empty
      EmployeeDb.search("   ") shouldBe empty
    }

    "return an empty list when no employee matches" in {
      EmployeeDb.search("zzznomatch") shouldBe empty
    }

    "match on partial name fragment" in {
      val results = EmployeeDb.search("ank")   // fRANK
      results.map(_.name) should contain("Frank")
    }
  }
}

package com.endava.md.development.java.internship.collections;

import java.time.LocalDate;


public  final class TestData {
    /** Central place for reusable mock Students, grades, and map fixtures. */

        private TestData() {}

    // ---- canonical DOBs used across tests ----
    public static final LocalDate DOB_1999_03_01 = LocalDate.parse("1999-03-01");
    public static final LocalDate DOB_2000_01_01 = LocalDate.parse("2000-01-01");
    public static final LocalDate DOB_2000_03_01 = LocalDate.parse("2000-03-01");
    public static final LocalDate DOB_2000_05_10 = LocalDate.parse("2000-05-10");
    public static final LocalDate DOB_2001_01_01 = LocalDate.parse("2001-01-01");
    public static final LocalDate DOB_2001_07_07 = LocalDate.parse("2001-07-07");
    public static final LocalDate DOB_2002_05_10 = LocalDate.parse("2002-05-10");

    // ---- Students (constructor: (name, LocalDate, tag)) ----
    // These EXACT names are referenced by the tests.
    public static final Student ANA_2000  = new Student("Ana",  DOB_2000_05_10, "t");
    public static final Student ANA_2002  = new Student("Ana",  DOB_2002_05_10, "t");
    public static final Student ALEX_2001 = new Student("Alex", DOB_2001_01_01, "t");
    public static final Student BOB_1999  = new Student("Bob",  DOB_1999_03_01, "t");
    public static final Student BOB_2000  = new Student("Bob",  DOB_2000_03_01, "t");
    public static final Student BOB_2001  = new Student("Bob",  DOB_2001_07_07, "t");
    public static final Student CARL_2000 = new Student("Carl", DOB_2000_01_01, "t");

    // ---- Grades used in tests ----
    public static final Integer G19 = 19;
    public static final Integer G20 = 20;
    public static final Integer G21 = 21;
    public static final Integer G22 = 22;
    public static final Integer G23 = 23;
    public static final Integer G24 = 24;
    public static final Integer GN  = null; // explicit null grade for containsValue(null) test

    // ---- (Optional) factories if you ever need fresh instances ----
    public static Student ana2000()  { return new Student("Ana",  DOB_2000_05_10, "t"); }
    public static Student ana2002()  { return new Student("Ana",  DOB_2002_05_10, "t"); }
    public static Student alex2001() { return new Student("Alex", DOB_2001_01_01, "t"); }
    public static Student bob1999()  { return new Student("Bob",  DOB_1999_03_01, "t"); }
    public static Student bob2000()  { return new Student("Bob",  DOB_2000_03_01, "t"); }
    public static Student bob2001()  { return new Student("Bob",  DOB_2001_07_07, "t"); }
    public static Student carl2000() { return new Student("Carl", DOB_2000_01_01, "t"); }


}


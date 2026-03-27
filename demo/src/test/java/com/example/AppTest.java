package com.example;

import org.junit.jupiter.api.*;
import java.sql.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for simple App.
 */
public class AppTest 
    
{
    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    // public AppTest( String testName )
    // {
    //     super( testName );
    // }

    // /**
    //  * @return the suite of tests being tested
    //  */
    // public static Test suite()
    // {
    //     return new TestSuite( AppTest.class );
    // }

    // /**
    //  * Rigourous Test :-)
    //  */
    // public void testApp()
    // {
    //     assertTrue( true );
    // }

     static Connection con;

    // 🔹 Runs once before all tests
    @BeforeAll
    static void setup() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/online_exam",
                "root",
                "NewPassword123!"
            );

            System.out.println("DB Connected (BeforeAll)");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 🔹 Runs before EACH test
    @BeforeEach
    void beforeEachTest() {
        System.out.println("Starting a Test...");
    }

    // 🔹 Test 1: Connection Check
    @Test
    void testConnection() {
        assertNotNull(con);
    }

    // 🔹 Test 2: Insert Question
    @Test
    void testInsertQuestion() {
        try {
            String sql = "INSERT INTO question(questionText, optionA, optionB, optionC, optionD, correctAnswer) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "JUnit BeforeEach Test?");
            ps.setString(2, "A");
            ps.setString(3, "B");
            ps.setString(4, "C");
            ps.setString(5, "D");
            ps.setString(6, "A");

            int rows = ps.executeUpdate();

            assertEquals(1, rows);

        } catch (Exception e) {
            fail("Insert Failed");
        }
    }

    // 🔹 Test 3: Count Questions
    @Test
    void testQuestionCount() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM question");

            if (rs.next()) {
                int count = rs.getInt(1);
                assertTrue(count > 0);
            }

        } catch (Exception e) {
            fail("Count Failed");
        }
    }

    // 🔹 Runs after EACH test
    @AfterEach
    void afterEachTest() {
        System.out.println("Test Completed");
    }

    // 🔹 Runs once after all tests
    @AfterAll
    static void close() {
        try {
            if (con != null) {
                con.close();
                System.out.println("DB Closed (AfterAll)");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

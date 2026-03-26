package com.example.dao;

import java.sql.*;
import java.util.Scanner;

import com.example.util.DBConnection;

public class QuestionDAOImpl implements QuestionDAO {

    Scanner sc = new Scanner(System.in);

    public void addQuestion() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter Question:");
            String q = sc.nextLine();

            System.out.println("Option A:");
            String a = sc.nextLine();

            System.out.println("Option B:");
            String b = sc.nextLine();

            System.out.println("Option C:");
            String c = sc.nextLine();

            System.out.println("Option D:");
            String d = sc.nextLine();

            System.out.println("Correct Answer:");
            String ans = sc.nextLine();

            String sql = "INSERT INTO question(questionText, optionA, optionB, optionC, optionD, correctAnswer) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, q);
            ps.setString(2, a);
            ps.setString(3, b);
            ps.setString(4, c);
            ps.setString(5, d);
            ps.setString(6, ans);

            if(ps.executeUpdate() > 0) {
                System.out.println("Question Added!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void updateQuestion() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Enter ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter New Question:");
            String q = sc.nextLine();

            String sql = "UPDATE question SET questionText=? WHERE questionId=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, q);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Updated!");
            else
                System.out.println("Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewQuestions() {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM question");

            while (rs.next()) {
                System.out.println("\n" + rs.getInt("questionId") + ". " + rs.getString("questionText"));
                System.out.println("A. " + rs.getString("optionA"));
                System.out.println("B. " + rs.getString("optionB"));
                System.out.println("C. " + rs.getString("optionC"));
                System.out.println("D. " + rs.getString("optionD"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
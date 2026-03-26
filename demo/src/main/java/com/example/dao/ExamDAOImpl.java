package com.example.dao;

import java.sql.*;
import java.util.Scanner;

import com.example.util.DBConnection;

public class ExamDAOImpl implements ExamDAO {

    public void giveExam() {
        Scanner sc = new Scanner(System.in);
        int score = 0;

        try{
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("select * from question");

            while(rs.next()){
                System.out.println(rs.getString("questionText"));
                System.out.println("A. " + rs.getString("optionA"));
                System.out.println("B. " + rs.getString("optionB"));
                System.out.println("C. " + rs.getString("optionC"));
                System.out.println("D. " + rs.getString("optionD"));

                System.out.println("Your Answer:");
                String ans = sc.nextLine();

                if(ans.equalsIgnoreCase(rs.getString("correctAnswer"))){
                    score++;
                }
            }
            System.out.println("Your Score: " + score);
        }

         catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}

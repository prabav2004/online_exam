package com.example.dao;

import java.sql.*;
import java.util.Scanner;

import com.example.util.DBConnection;

public class MemberDAOImpl implements MemberDAO {

    public void register() {
        Scanner sc = new Scanner(System.in);

        try {
            Connection conn = DBConnection.getConnection();

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter email: ");
            String email = sc.nextLine();

            String sql = "insert into member(name, email) values(?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,name);
            ps.setString(2,email);

            if(ps.executeUpdate() > 0){
                System.out.println("Registration successful !!!");
            }
            else{
                System.out.println("There is an error while inserting the details");
            }



        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}
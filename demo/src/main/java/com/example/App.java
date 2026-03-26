package com.example;

import java.util.Scanner;

import com.example.service.ExamService;
import com.example.service.MemberService;
import com.example.service.QuestionService;

/**
 * Hello world!
 *
 */
public class App 
{
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        QuestionService qs = new QuestionService();
        MemberService ms = new MemberService();
        ExamService es = new ExamService();

        while (true) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n=== Admin Menu ===");
                    System.out.println("1. Add Question");
                    System.out.println("2. Update Question");
                    System.out.println("3. View Questions");

                    int a = sc.nextInt();

                    switch (a) {
                        case 1: qs.add(); break;
                        case 2: qs.update(); break;
                        case 3: qs.view(); break;
                    }
                    break;
                    
                case 2:
                    System.out.println("\n=== User Menu ===");
                    System.out.println("1. Register");
                    System.out.println("2. Take Exam");

                    int u = sc.nextInt();

                    switch(u){
                        case 1:
                            ms.register();
                            break;
                        case 2:
                            es.startExam();
                            break;
                    }
                    break;
                case 3:
                    System.out.println("Exiting......");
                    System.exit(0);
            
                default:
                    break;
            }

        }
    }
}

package com.example.service;

import com.example.dao.ExamDAO;
import com.example.dao.ExamDAOImpl;

public class ExamService {

    ExamDAO dao = new ExamDAOImpl();

    public void startExam() {
        dao.giveExam();
    }
}

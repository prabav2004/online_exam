package com.example.service;

import com.example.dao.QuestionDAO;
import com.example.dao.QuestionDAOImpl;

public class QuestionService {

    QuestionDAO dao = new QuestionDAOImpl();

    public void add() { dao.addQuestion(); }
    public void update() { dao.updateQuestion(); }
    public void view() { dao.viewQuestions(); }
}

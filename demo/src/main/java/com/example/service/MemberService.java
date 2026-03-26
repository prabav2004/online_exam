package com.example.service;

import com.example.dao.MemberDAO;
import com.example.dao.MemberDAOImpl;

public class MemberService {

    MemberDAO dao = new MemberDAOImpl();

    public void register() {
        dao.register();
    }
}

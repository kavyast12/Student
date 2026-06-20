package com.example.Student.service;

import com.example.Student.entity.Stud;

import java.util.List;

public interface StudService {
    void addstud(Stud s);
    List<Stud> getAllStud();
}
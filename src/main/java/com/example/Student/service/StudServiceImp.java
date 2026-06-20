package com.example.Student.service;

import com.example.Student.repository.StudRepository;
import org.springframework.stereotype.Service;


import com.example.Student.entity.Stud;

import java.util.List;
@Service
public class StudServiceImp implements StudService{
    StudRepository rep;

    public StudServiceImp(StudRepository rep) {
        this.rep = rep;
    }

    @Override
    public void addstud(Stud s) {
        rep.save(s);

    }


    @Override
    public List<Stud> getAllStud() {
        return rep.findAll();
    }
}

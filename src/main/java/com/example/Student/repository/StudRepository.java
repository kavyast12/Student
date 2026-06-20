package com.example.Student.repository;

import com.example.Student.entity.Stud;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudRepository extends JpaRepository<Stud,Integer> {

}
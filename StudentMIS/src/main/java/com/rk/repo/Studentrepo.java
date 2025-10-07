package com.rk.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rk.entity.Student;
@Repository
public interface Studentrepo extends JpaRepository<Student, Integer> {

}
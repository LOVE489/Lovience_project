package com.practical.Student_crud;

import org.springframework.data.jpa.repository.JpaRepository;

// This gives us save(), findAll(), deleteById() for free!
public interface StudentRepository extends JpaRepository<Student, Long> {
}

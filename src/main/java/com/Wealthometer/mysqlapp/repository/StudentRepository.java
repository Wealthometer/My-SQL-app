package com.Wealthometer.mysqlapp.repository;

import com.Wealthometer.mysqlapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}

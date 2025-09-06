package com.sunil.sms.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sunil.sms.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}

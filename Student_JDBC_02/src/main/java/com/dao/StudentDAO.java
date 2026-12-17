package com.dao;

import java.util.List;

import com.model.Student;

public interface StudentDAO {

	int addStudent(Student s1);

	int deleteStudent(int id);

	int updateStudent(Student s1);

	List<Student> readStudent();

}

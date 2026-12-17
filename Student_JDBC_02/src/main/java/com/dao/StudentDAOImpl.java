package com.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.exception.StudentDAOException;
import com.model.Student;
import com.utilty.DBUtility;

public class StudentDAOImpl implements StudentDAO{

	public int addStudent(Student s1) {
		int rowCount=0;
		String query = "insert into student (id,name,marks) values(?,?,?)"; // ? place holder
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(query);) {

			ps.setInt(1, s1.getId());
			ps.setString(2, s1.getName());
			ps.setDouble(3, s1.getMark());

			rowCount = ps.executeUpdate();

			if (rowCount > 0)
				System.out.println("Data Added SUCESS...");
		} catch (Exception e) {
			StudentDAOException ex = new StudentDAOException("Student ADD Failed To Add");
			ex.initCause(e);
			throw ex;
		}
		return rowCount;
	}

	public int deleteStudent(int id) {
		int rowCount=0;
		String query = "DELETE FROM STUDENT WHERE id=?";
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(query);) {

			ps.setInt(1, id);

			rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data DELETE SUCESS...");
			}
		} catch (Exception e) {
			StudentDAOException ex = new StudentDAOException("Student DELETE Failed To Delete ");
			ex.initCause(e);
			throw ex;
		}
		return rowCount;
	}

	public int updateStudent(Student s1) {
		int rowCount=0;
		String query = "UPDATE STUDENT SET name=? , marks=?  WHERE id=?";
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(query);) {

			ps.setString(1, s1.getName());
			ps.setDouble(2, s1.getMark());
			ps.setInt(3, s1.getId());

			rowCount = ps.executeUpdate();

			if (rowCount > 0)
				System.out.println("Data UPDATE SUCESS...");

		} catch (Exception e) {
			StudentDAOException ex = new StudentDAOException("Student UPDATE Failed To Update ");
			ex.initCause(e);
			throw ex;
		}
		return rowCount;
	}

	public List<Student> readStudent() {
		List<Student> list = new ArrayList<>();

		String quary = "SELECT * FROM student";
		try (Connection con = DBUtility.getDBConnection();
				PreparedStatement ps = con.prepareStatement(quary);
				ResultSet rs = ps.executeQuery()) {

			Student s1 = new Student();
			while (rs.next()) {
				s1 = new Student(rs.getInt("id"), rs.getString("name"), rs.getDouble("marks"));
				list.add(s1);

			}

		} catch (Exception e) {
			StudentDAOException ex = new StudentDAOException("Student READ Failed To Read ");
			ex.initCause(e);
			throw ex;		}

		return list;
	}



}

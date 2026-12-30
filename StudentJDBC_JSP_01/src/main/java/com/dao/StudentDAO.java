package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Student;
import com.utility.DBUtility;

public class StudentDAO {

	public static int addStudent(Student s1) {

		int rowCount = 0;

		String quary = "INSERT INTO studentDate(id,name,marks,registration_date)VALUES(?,?,?,?)";
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(quary)) {

			ps.setInt(1, s1.getId());
			ps.setString(2, s1.getName());
			ps.setDouble(3, s1.getMarks());
			ps.setObject(4, s1.getDate());

			rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data add SUCESS..");
			}

		} catch (Exception e) {
			System.out.println("While adding.." + e);
		}
		return rowCount;

	}

	public static int deletStudent(int id) {
		int rowCount = 0;
		String quary = "DELETE FROM studentDate WHERE id=?";
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(quary)) {

			ps.setInt(1, id);

			rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data delet SUCESS..");
			}

		} catch (Exception e) {
			System.out.println("While deleting.." + e);
		}
		return rowCount;
	}

	public static int updateStudent(Student s1) {
		int rowCount = 0;
		String quary = "UPDATE studentDate SET name=? , marks=?,registration_date=?  WHERE id=?";
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(quary)) {

			ps.setString(1, s1.getName());
			ps.setDouble(2, s1.getMarks());
			ps.setObject(3, s1.getDate());
			ps.setInt(4, s1.getId());

			rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data update SUCESS..");
			}

		} catch (Exception e) {
			System.out.println("While updating.." + e);
		}

		return rowCount;
	}

	public static List<Student> readStudent() {
		List<Student> list = new ArrayList<>();

		String quary = "SELECT * FROM studentDate";
		try (Connection con = DBUtility.getDBConnection();
				PreparedStatement ps = con.prepareStatement(quary);
				ResultSet rs = ps.executeQuery()) {

			Student s1 = new Student();
			while (rs.next()) {
				s1 = new Student(rs.getInt("id"), rs.getString("name"), rs.getDouble("marks"),rs.getDate("registration_date").toLocalDate());
				list.add(s1);

			}

		} catch (Exception e) {
			System.out.println("While updating.." + e);
		}

		return list;
	}
	
	public static Student getStudentById(int id) {
		Student s1 = null;
		String query = "select id,name,marks,registration_date from studentDate where id=?;";
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(query);) {

			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				s1 = new Student(rs.getInt(1), rs.getString(2), rs.getDouble(3),rs.getDate("registration_date").toLocalDate());

			}

		} catch (Exception e) {
			System.out.println("While finding student by id--->" + e);
		}

		if (s1 == null) {
			System.out.println("Student not found with id " + id);
		}

		return s1;
		
		
		
	}

}

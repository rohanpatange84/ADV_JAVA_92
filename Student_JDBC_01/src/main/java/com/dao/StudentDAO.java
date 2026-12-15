package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.model.Student;
import com.utility.DBUtility;

public class StudentDAO {

	public static void addStudent(Student s1) {

		String quary = "INSERT INTO student(id,name,marks)VALUES(?,?,?)";
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(quary)) {
			
			ps.setInt(1, s1.getId());
			ps.setString(2, s1.getName());
			ps.setDouble(3, s1.getMarks());

			int rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data add SUCESS..");
			}

		} catch (Exception e) {
			System.out.println("While adding.." + e);
		}

	}

	public static void deletStudent(int id) {

		String quary = "DELETE FROM student WHERE id=?";
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(quary)) {

			ps.setInt(1, id);

			int rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data delet SUCESS..");
			}

		} catch (Exception e) {
			System.out.println("While deleting.." + e);
		}
	}
	
	public static void updateStudent(Student s1) {

		String quary = "UPDATE STUDENT SET name=? , marks=?  WHERE id=?";
		try (Connection con = DBUtility.getDBConnection(); PreparedStatement ps = con.prepareStatement(quary)) {
			
			ps.setString(1, s1.getName());
			ps.setDouble(2, s1.getMarks());
			ps.setInt(3,s1.getId());

			int rowCount = ps.executeUpdate();

			if (rowCount > 0) {
				System.out.println("Data update SUCESS..");
			}

		} catch (Exception e) {
			System.out.println("While updating.." + e);
		}
	}

}

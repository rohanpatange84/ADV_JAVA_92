package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.model.Student;
import com.utility.DBUtility;

public class StudentDAO {
	
	public static void  addStudent(Student s1) {
		
		String quary="INSERT INTO student(name,marks)VALUES(?,?)";
		try(Connection con = DBUtility.getDBConnection();PreparedStatement ps = con.prepareStatement(quary)){
			
			ps.setString(1, s1.getName());
			ps.setDouble(2, s1.getMarks());
			
			int rowCount =ps.executeUpdate();
			
			if(rowCount>0) {
				System.out.println("Data add SUCESS..");
			}
			
		}catch(Exception e) {
			System.out.println("While adding.."+e);
		}
		
	}

}

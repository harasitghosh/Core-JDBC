package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {
	
	public void insertStudent(Student s) {
		try {
			Connection conn = DBConnection.getConnection();
			if(null!=conn) {
				String sql = "INSERT INTO STUDENT(name,email,age)VALUES(?,?,?)";
				
				PreparedStatement ps = conn.prepareStatement(sql);
				
				ps.setString(1, s.getName());
	            ps.setString(2, s.getEmail());
	            ps.setInt(3, s.getAge());
	            
	            int row = ps.executeUpdate();
	            if(row>0) {
	            	System.out.println("Student Inserted Successfully");
	            }
	            ps.close();
	            conn.close();
			}
			else {
				System.out.println("Connection Failed....");
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void updateStudent(Student s) {
		try {
			Connection conn = DBConnection.getConnection();
			String sql = "UPDATE student SET name=?, email=?, age=? WHERE id=?";
			PreparedStatement ps = conn.prepareStatement(sql);
			
			ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getAge());
            ps.setInt(4, s.getId());
            
            int row = ps.executeUpdate();
            if(row > 0) {
                System.out.println("Student Updated Successfully");
            } else {
                System.out.println("Student ID Not Found");
            }
            ps.close();
            conn.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void deleteStudent(int id) {
		try {
			Connection conn = DBConnection.getConnection();
			String query = "DELETE FROM student WHERE id=?";

			PreparedStatement ps = conn.prepareStatement(query);
			ps.setInt(1, id);
			int row = ps.executeUpdate();
			if (row > 0) {
				System.out.println("Student Deleted Successfully");
			} else {
				System.out.println("Student ID Not Found");
			}
			ps.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void getAllStudent() {
		try {
			Connection conn = DBConnection.getConnection();
			String sql ="SELECT * FROM STUDENT";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
                System.out.println(rs.getInt("id") + " | " +rs.getString("name") + " | " +rs.getString("email") + " | " +rs.getInt("age"));
            }
			ps.close();
			rs.close();
            conn.close();
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
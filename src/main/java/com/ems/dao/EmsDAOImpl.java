package com.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.Ems;
import com.ems.utility.DatabaseConnection;

public class EmsDAOImpl implements EmsDAO {

	@Override
	public void insert(Ems ems) {
		String sql = "INSERT INTO employee (name, email, department, salary) VALUES (?, ?, ?, ?)";

		try (Connection con = DatabaseConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, ems.getName());
			ps.setString(2, ems.getEmail());
			ps.setString(3, ems.getDepartment());
			ps.setDouble(4, ems.getSallary());

			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Ems> getAllEmployees() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteById(int id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(Ems ems) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Ems getById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	
}

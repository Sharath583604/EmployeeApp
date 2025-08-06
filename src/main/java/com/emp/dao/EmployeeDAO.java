package com.emp.dao;

import java.awt.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.emp.dto.Employee;
import com.emp.utill.DbConnection;

public class EmployeeDAO {

	public boolean saveEmployee(Employee e) {

		try {
			String save = "insert into employee.emps values(?,?,?,?,?,?,?)";
			PreparedStatement pstmt = DbConnection.getConnect().prepareStatement(save);

			pstmt.setInt(1, e.getEid());
			pstmt.setString(2, e.getEname());
			pstmt.setString(3, e.getDesg());
			pstmt.setString(4, e.getEmail());
			pstmt.setString(5, e.getComp());
			pstmt.setDouble(6, e.getSal());
			pstmt.setString(7, e.getPass());

			int res = pstmt.executeUpdate();

			if (res > 0) {
				return true;
			}

		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return false;

	}

	public ArrayList<Employee> getAllEmployee() {

		PreparedStatement pstmt;
		ArrayList<Employee> elist = new ArrayList<Employee>();

		try {
			String getall = "select * from employee.emps ";
			pstmt = DbConnection.getConnect().prepareStatement(getall);

			ResultSet res = pstmt.executeQuery();

			while (res.next()) {
				Employee emp = new Employee();
				emp.setEid(res.getInt(1));
				emp.setEname(res.getString(2));
				emp.setDesg(res.getString(3));
				emp.setEmail(res.getString(4));
				emp.setComp(res.getString(5));
				emp.setSal(res.getDouble(6));
				emp.setPass(res.getString(7));
				elist.add(emp);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return elist;

	}

	public boolean delete(int id) {

		PreparedStatement pstmt;

		try {
			String save = "delete from employee.emps where id=?";
			pstmt = DbConnection.getConnect().prepareStatement(save);

			pstmt.setInt(1, id);
			int res = pstmt.executeUpdate();

			if (res > 0) {
				return true;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return false;

	}

	public Employee getEmployeeById(int id) {
		
		
		try {
			String empq = "SELECT * FROM employee.emps WHERE id=?";
			PreparedStatement pstmt = DbConnection.getConnect().prepareStatement(empq);
			pstmt.setInt(1, id);
			ResultSet res = pstmt.executeQuery();

			if (res.next()) {
				Employee emp = new Employee();
				emp.setEid(res.getInt(1));
				emp.setEname(res.getString(2));
				emp.setDesg(res.getString(3));
				emp.setEmail(res.getString(4));
				emp.setComp(res.getString(5));
				emp.setSal(res.getDouble(6));
				emp.setPass(res.getString(7));
				return emp;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;

	}
	public boolean updateEmployee(Employee e) {

		try {
			String save = "update employee.emps set ename=?, designation=?, email=?, company=?, salary=?, pass=? where id=?";
			PreparedStatement pstmt = DbConnection.getConnect().prepareStatement(save);

			
			pstmt.setString(1, e.getEname());
			pstmt.setString(2, e.getDesg());
			pstmt.setString(3, e.getEmail());
			pstmt.setString(4, e.getComp());
			pstmt.setDouble(5, e.getSal());
			pstmt.setString(6, e.getPass());
			pstmt.setInt(7, e.getEid());
			int res = pstmt.executeUpdate();

			if (res > 0) {
				return true;
			}

		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		return false;

	}
}

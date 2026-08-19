package com.dao;
import com.entity.Employee;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.demo.JDBCUtil;

public class EmployeeDao {

	Connection con=JDBCUtil.createConnection();
	
	public String insertEmployee(Employee employee)
	{
		try
		{
			PreparedStatement pst=con.prepareStatement("insert into employees values(?,?,?,?,?,?)");
			pst.setInt(1, employee.getId());
			pst.setString(2, employee.getName());
			pst.setString(3, employee.getGender());
			pst.setString(4, employee.getCity());
			pst.setDouble(5, employee.getSalary());
			pst.setString(6,employee.getDep() );
			
			pst.execute();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return"Employee inserted Successfully";
	}
	
	public String updateEmployee(Employee employee)
	{
		try
		{
			PreparedStatement pst=con.prepareStatement("update employees set name=?,gender=?,salary=?,city=?,dep=? where id=? ");
			
			pst.setString(1, employee.getName());
			pst.setString(2, employee.getGender());
			pst.setDouble(3, employee.getSalary());
			pst.setString(4, employee.getCity());
			pst.setString(5, employee.getDep());
			pst.setInt(6,employee.getId() );
			
			int value=pst.executeUpdate();
			if(value>0)
			{
				return " Employee Updated";
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return"null";
		
	}
	
	public String delete(int id)
	{
		try
		{
			PreparedStatement pst=con.prepareStatement("delete from employees where id=?");
			
			pst.setInt(1, id);
			int value=pst.executeUpdate();
			if(value>0)
			{
				return"Employee deleted";
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}
	
	
	
	
}

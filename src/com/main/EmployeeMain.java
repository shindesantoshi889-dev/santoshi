package com.main;

import com.controller.EmployeeController;
import com.entity.Employee;

public class EmployeeMain {
	public static void main(String[] args)
	{
		EmployeeController controller=new EmployeeController();
		Employee e=new Employee(5,"kisanrao","Male","Pune",51000.50,"IT");
		
		String msg=controller.delete(1);
		System.out.println(msg);
	}
}

package com.ty.emptask.view;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ty.emptask.dao.EmployeeDao;
import com.ty.emptask.dto.Employee;

@WebServlet("/employeeRegister")
public class EmployeeRegister extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String name = req.getParameter("employeeName");
	long phoneNumber = Long.parseLong(req.getParameter("employeePhoneNumber"));
	int  age = Integer.parseInt(req.getParameter("employeeAge"));
	String email = req.getParameter("employeeEmail");
	String password = req.getParameter("employeePassword");
	String salary = req.getParameter("employeeSalary");
	Double salary1 = Double.parseDouble(salary);
	
	Employee e = new Employee();
	e.setName(name);
	e.setEmail(email);
	e.setPassword(password);
	e.setAge(age);
	e.setPhoneNumber(phoneNumber);
	e.setSalary(salary1);
	e.setRole("developer");
	
	EmployeeDao employeeDao = new EmployeeDao();
	employeeDao.saveEmployee(e);
}
}

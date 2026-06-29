package com.ty.emptask.view;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ty.emptask.dao.EmployeeDao;
import com.ty.emptask.dto.Employee;

@WebServlet("login")
public class Login extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String email = req.getParameter("employeeEmail");
	String password = req.getParameter("employeePassword");
	
	EmployeeDao employeeDao = new EmployeeDao();
	Employee employee=employeeDao.findEmployeeByEmailAndPassword(email, password);
	if(employee!=null) {
		if(employee.getRole().equalsIgnoreCase("manager")) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("manager.html");
			dispatcher.forward(req, resp);
		}
	}
}
}

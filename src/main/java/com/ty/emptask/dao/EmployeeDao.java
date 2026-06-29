package com.ty.emptask.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.ty.emptask.dto.Employee;

public class EmployeeDao 
{
	//save,update,findById,delete,findEmpByEmailAndPassword
	EntityManagerFactory entityManagerFactory=Persistence.createEntityManagerFactory("vikas");
	EntityManager entityManager=entityManagerFactory.createEntityManager();
	EntityTransaction entityTransaction=entityManager.getTransaction();
	
	public Employee saveEmployee(Employee employee) {
		entityTransaction.begin();
		entityManager.persist(employee);
		entityTransaction.commit();
		return employee;
	}
	
	public Employee findEmployeeByEmailAndPassword(String email,String password) {
		Query query=entityManager.createQuery("select e from Employee e where e.email = ?1 and e.password =?2");
		query.setParameter(1, email);
		query.setParameter(2, password);
		List<Employee> list=query.getResultList();
		return list.get(0);
	}
}

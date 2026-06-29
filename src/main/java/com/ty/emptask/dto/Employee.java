package com.ty.emptask.dto;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Employee {
@Id
private int id;
private String name;
private int age;
private double salary;
private String email;
private String password;
private long phoneNumber;
private String role;

@OneToMany
private List<Task> tasks;

}

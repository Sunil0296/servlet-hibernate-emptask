package com.ty.emptask.dto;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Task {
	@Id
private int taskId;
private String taskName;
private int duration;
private Status taskStatus;

}

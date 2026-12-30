package com.model;


import java.time.LocalDate;

public class Student {

	private int id;
	private String name;
	private double marks;
	private LocalDate date;

	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(int id, String name, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	public Student(int id, String name, double marks, LocalDate date) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
		this.date = date;
	}

	public Student(String name, double marks,LocalDate date) {
		super();
		this.name = name;
		this.marks = marks;
		this.date = date;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getMarks() {
		return marks;
	}

	public void setMarks(double marks) {
		this.marks = marks;
	}

	

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + ", date=" + date + "]";
	}

	

}

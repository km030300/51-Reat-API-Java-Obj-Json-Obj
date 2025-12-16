package com.model;

public class Student {

	private int id;
	private String name;
	private double marks;
	private Addrees add;
	
	public Addrees getAdd() {
		return add;
	}
	public void setAdd(Addrees add) {
		this.add = add;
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
	
	
}

package com.springcore.ci;

public class Person {
	private String pName;
	private int pId;
	private Certificate certi;
	
	public Person(String pName, int pId, Certificate certi) {
		super();
		this.pName = pName;
		this.pId = pId;
		this.certi=certi;
	}

	@Override
	public String toString() {
		return "Person [pName=" + pName + ", pId=" + pId + ", certi=" + certi.certi + "]";
	}

	
	
	
	
	

}

package com.springcore.ci;

public class Addition {
	private int a;
	private int b;
	
	public Addition(int a, int b) {
		super();
		this.a = a;
		this.b = b;
		System.out.println("Constructor : int int");
		
	}
	
	public Addition(double a, double b) {
		super();
		this.a = (int)a;
		this.b = (int)b;
		System.out.println("Constructor : double double");
	}
	
	public Addition(String a, String b) {
		super();
		this.a = Integer.parseInt(a);
		this.b = Integer.parseInt(b);
		System.out.println("Constructor : String String");
		System.out.println("Value of A : "+this.a);
		System.out.println("Value of B : "+this.b);
	}
	
	
	public void toSum()
	{
		System.out.println("The addition of 2 numbers is "+ (this.a+this.b));
	}
	

	
	

}

package com.springcore.lifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		 AbstractApplicationContext context=new ClassPathXmlApplicationContext("com/springcore/lifecycle/config.xml");
		
//		 Samosa s1=(Samosa) context.getBean("s1");
//		 System.out.println(s1);
		 //registering shutdown hook method
		 context.registerShutdownHook();
		 
//		 System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++++++++");
//		 
//		 PepsiInterface p1=(PepsiInterface) context.getBean("p1");
//		 System.out.println(p1);
		 
		 Example e1=(Example) context.getBean("e1");
		 System.out.println(e1);
		 
		 context.close();
	}

}

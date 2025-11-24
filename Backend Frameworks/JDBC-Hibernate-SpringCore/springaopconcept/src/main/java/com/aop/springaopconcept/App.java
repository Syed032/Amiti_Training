package com.aop.springaopconcept;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.aop.springaopconcept.services.PaymentService;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        
        ApplicationContext context=new ClassPathXmlApplicationContext("com/aop/springaopconcept/config.xml");
        PaymentService p=context.getBean("payment", PaymentService.class);
        p.makePayment(900); 
    }
}

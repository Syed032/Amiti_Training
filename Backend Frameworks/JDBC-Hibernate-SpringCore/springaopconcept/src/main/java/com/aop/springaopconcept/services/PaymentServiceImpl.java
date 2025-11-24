package com.aop.springaopconcept.services;

public class PaymentServiceImpl implements PaymentService{

	@Override
	public void makePayment(int a) {
		System.out.println(a+" amount debited..");
		
		System.out.println(a+" amount credited..");
		
	}

}

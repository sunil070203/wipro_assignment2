package com.abastact1.dms;


interface PaymentMethod{
	void pay();
}

class CreditCard implements PaymentMethod{
	 @Override
	public void pay() {
		 System.out.println("creditcard payement is processing");
	}
}
class DebitCard implements PaymentMethod{
	@Override
	public void pay() {
		System.out.println("Debitcard payement is processing");
	}
}

class Processor {
	void process(PaymentMethod paymentMethod) {
		paymentMethod.pay();
	}
}

public class opencloseconcept {
	public static void main(String[] args) {
		Processor p = new Processor();
		p.process(new CreditCard());
		p.process(new DebitCard());
	}
}






//closed for modifications
//interface PaymentMethod {
//	void pay();
//}
//
//class creditCard implements PaymentMethod {
//
//	@Override
//	public void pay() {
//		System.out.println("process CreditCard Payment");
//	}
//
//}
////this new features
//class debitCard implements PaymentMethod
//{
//
//	@Override
//	public void pay() {
//		System.out.println("process debitCard Payment");
//		
//	}
//	
//}
//
//class Processor {
//	void Process(PaymentMethod paymentMethod) {
//		paymentMethod.pay();
//	}
//}
//
//public class Open_Close_principal {
//
//	public static void main(String[] args) {
//		Processor p = new Processor();
//		p.Process(new creditCard());
//		p.Process(new debitCard());
//	}
//
//}
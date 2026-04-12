package org.tns.capgemini.c2tc.oops;


class Person5
{
	
}
class Employee extends Person5
{
	
}

class Manager extends Employee
{
	
}
public class InstanceOfDemo {

	public static void main(String[] args) {
		Person5 person =new Person5();
		Employee employee =new Employee();
		 Manager manager =new  Manager();
		 System.out.println(employee instanceof Employee); // T
		 System.out.println(employee instanceof Person5);  //T
		 System.out.println(employee instanceof Manager); //F
		 System.out.println(manager instanceof Manager); //T
		 System.out.println(manager instanceof Employee);  //T
		 System.out.println(manager instanceof Person5); //T
		 System.out.println(person instanceof Employee); //F
		 System.out.println(person instanceof 	Manager); //F
		 
		 
		 
	}

}package org.tns.capgemini.c2tc.oops;

class PaymentMethod
{
	void makePayment()
	{
		System.out.println("Processing payment");
	}
}

class CreditCard extends PaymentMethod
{
	void swipecard()
	{
		System.out.println("Swiping credit card");
	}
}

class Paypal extends PaymentMethod
{
	void loginToPaypal()
	{
		System.out.println("Logging into paypal");
	}
}

public class InstanceOfDemo2 {

	public static void main(String[] args) {
		PaymentMethod payment = new PaymentMethod();

		payment=new CreditCard();
		
		if(payment instanceof CreditCard)
		{
			CreditCard cc = (CreditCard) payment;
			cc.swipecard();
		}
		else if(payment instanceof  Paypal)
		{
			 Paypal  pp = (Paypal) payment;
			 pp.loginToPaypal();

		}

	}

}
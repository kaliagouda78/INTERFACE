package com.kalia.interdace_demo;
interface bank{
	void deposite(double amt);
	void withdraw(double amt);
}
class Customer implements bank{
	
private double balance;

	protected Customer(double balance) {
	super();
	this.balance = balance;
}

	@Override
	public void deposite(double amt) {
		
		if(amt<=0) {
			System.err.println("please enter valid amount !!!");
			System.exit(0);
		}
		balance=balance+amt;
		System.out.println("after deposite right now you have |:"+balance);
	}

	@Override
	public void withdraw(double amt) {
		if(amt>balance) {
			System.out.println("You have InSufficient Amount !!!!");
			System.exit(0);
		}
		balance=balance-amt;
		System.out.println("after withdraw right now you have |:"+balance);
	}
	
}
public class Demo2 {

	public static void main(String[] args) {
		Customer customer=new Customer(70000);
		customer.deposite(5000);
		System.out.println("______________________________________");
		customer.withdraw(80000);

	}

}

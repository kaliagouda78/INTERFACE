package com.kalia.interdace_demo;
class SBi implements Pay{
	public void diposite() {
		System.out.println("25000 get credited ");
	}
	public void withdrwal() {
		System.out.println("25000 get Debited ");
	}
	
}
public class PaymantDemo {
public static void main(String[] args) {
	SBi sbi=new SBi();
	sbi.diposite();
	sbi.withdrwal();
}
}

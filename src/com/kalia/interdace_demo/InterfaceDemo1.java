package com.kalia.interdace_demo;
interface valueable{
	void roam();
	void fly();
}
class parrot implements valueable{
	public void roam() {
		System.out.println("parrot bird is roaming");
	}
	public void fly() {
		System.out.println("parrot bird is flying");
	}
}
public class InterfaceDemo1 {
	public static void main(String[] args) {
		parrot parrott=new parrot();
       parrott.fly();
       parrott.roam();
	}

}

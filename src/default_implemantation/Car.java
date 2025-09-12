package default_implemantation;

public class Car implements Vehicle {

	@Override
	public void run() {
		System.out.println("car is running");
		
	}

	@Override
	public void horn() {
		System.out.println("car having horn");
		
	}

}

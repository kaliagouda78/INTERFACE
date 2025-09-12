package default_implemantation;

public class VehicleSystem {
public static void main(String[] args) {
	Vehicle v1=new Car();
	v1.run();
	v1.horn();
	v1.digitalMeter();
	System.out.println("------------------------------");
	Vehicle v2=new Bike();
	v2.run();
	v2.horn();
}
}

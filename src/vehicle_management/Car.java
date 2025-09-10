package vehicle_management;


class Car implements Vehicle, Maintainable {

 private String brand;
 private String model;
 private boolean isRunning;
 private double currentSpeed;
 private final double MAX_SPEED = 200.0;
 

 public Car(String brand, String model) {
     this.brand = brand;
     this.model = model;
     this.isRunning = false;
     this.currentSpeed = 0.0;
 }
 
 // Vehicle Interface Methods
 @Override
 public void start() {
     isRunning = true;
     System.out.println(brand + " " + model + " engine started! 🚗");
 }
 
 @Override
 public void stop() {
     isRunning = false;
     currentSpeed = 0.0;
     System.out.println(brand + " " + model + " engine stopped.");
 }
 
 @Override
 public void accelerate() {
     if (isRunning) {
         currentSpeed = Math.min(currentSpeed + 20, MAX_SPEED);
         System.out.println("Car accelerating... Current speed: " + currentSpeed + " km/h");
     } else {
         System.out.println("Cannot accelerate. Start the engine first!");
     }
 }
 
 @Override
 public String getVehicleType() {
     return "Car (" + brand + " " + model + ")";
 }
 
 @Override
 public double getMaxSpeed() {
     return MAX_SPEED;
 }
 
 // Maintainable Interface Methods
 @Override
 public void performMaintenance() {
     System.out.println("Performing car maintenance: Oil change, tire rotation, brake check");
 }
 
 @Override
 public int getMaintenanceInterval() {
     return 90; // 3 months
 }
}
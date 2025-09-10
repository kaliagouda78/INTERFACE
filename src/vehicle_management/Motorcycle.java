package vehicle_management;

class Motorcycle implements Vehicle, Maintainable {
    private String brand;
    private int engineCC;
    private boolean isRunning;
    private double currentSpeed;
    private final double MAX_SPEED = 300.0;
    
    public Motorcycle(String brand, int engineCC) {
        this.brand = brand;
        this.engineCC = engineCC;
        this.isRunning = false;
        this.currentSpeed = 0.0;
    }
    
    @Override
    public void start() {
        isRunning = true;
        System.out.println(brand + " " + engineCC + "cc motorcycle started! 🏍️");
    }
    
    @Override
    public void stop() {
        isRunning = false;
        currentSpeed = 0.0;
        System.out.println(brand + " motorcycle engine stopped.");
    }
    
    @Override
    public void accelerate() {
        if (isRunning) {
            currentSpeed = Math.min(currentSpeed + 30, MAX_SPEED);
            System.out.println("Motorcycle accelerating... Current speed: " + currentSpeed + " km/h");
        } else {
            System.out.println("Cannot accelerate. Start the engine first!");
        }
    }
    
    @Override
    public String getVehicleType() {
        return "Motorcycle (" + brand + " " + engineCC + "cc)";
    }
    
    @Override
    public double getMaxSpeed() {
        return MAX_SPEED;
    }
    
    @Override
    public void performMaintenance() {
        System.out.println("Performing motorcycle maintenance: Chain lubrication, air filter, spark plug check");
    }
    
    @Override
    public int getMaintenanceInterval() {
        return 60;
    }
}

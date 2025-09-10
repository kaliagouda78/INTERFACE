package vehicle_management;
class Bicycle implements Vehicle, Maintainable {
    private String brand;
    private String type;
    private boolean isMoving;
    private double currentSpeed;
    private final double MAX_SPEED = 40.0;
    
    public Bicycle(String brand, String type) {
        this.brand = brand;
        this.type = type;
        this.isMoving = false;
        this.currentSpeed = 0.0;
    }
    
    @Override
    public void start() {
        isMoving = true;
        System.out.println(brand + " " + type + " bicycle ready to ride! 🚴");
    }
    
    @Override
    public void stop() {
        isMoving = false;
        currentSpeed = 0.0;
        System.out.println(brand + " bicycle stopped.");
    }
    
    @Override
    public void accelerate() {
        if (isMoving) {
            currentSpeed = Math.min(currentSpeed + 8, MAX_SPEED);
            System.out.println("Pedaling faster... Current speed: " + currentSpeed + " km/h");
        } else {
            System.out.println("Cannot accelerate. Start pedaling first!");
        }
    }
    
    @Override
    public String getVehicleType() {
        return "Bicycle (" + brand + " " + type + ")";
    }
    
    @Override
    public double getMaxSpeed() {
        return MAX_SPEED;
    }
    
    @Override
    public void performMaintenance() {
        System.out.println("Performing bicycle maintenance: Tire pressure check, brake adjustment, chain cleaning");
    }
    
    @Override
    public int getMaintenanceInterval() {
        return 30;
    }
}

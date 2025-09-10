package vehicle_management;

class ElectricScooter implements Vehicle {
    private String brand;
    private int batteryPercentage;
    private boolean isOn;
    private double currentSpeed;
    private final double MAX_SPEED = 25.0;
    
    public ElectricScooter(String brand, int batteryPercentage) {
        this.brand = brand;
        this.batteryPercentage = batteryPercentage;
        this.isOn = false;
        this.currentSpeed = 0.0;
    }
    
    @Override
    public void start() {
        if (batteryPercentage > 10) {
            isOn = true;
            System.out.println(brand + " electric scooter powered on! 🛴 Battery: " + batteryPercentage + "%");
        } else {
            System.out.println("Battery too low! Please charge the scooter.");
        }
    }
    
    @Override
    public void stop() {
        isOn = false;
        currentSpeed = 0.0;
        System.out.println(brand + " electric scooter powered off.");
    }
    
    @Override
    public void accelerate() {
        if (isOn && batteryPercentage > 5) {
            currentSpeed = Math.min(currentSpeed + 5, MAX_SPEED);
            batteryPercentage = Math.max(batteryPercentage - 1, 0);
            System.out.println("Scooter accelerating... Speed: " + currentSpeed + " km/h | Battery: " + batteryPercentage + "%");
        } else if (!isOn) {
            System.out.println("Cannot accelerate. Power on the scooter first!");
        } else {
            System.out.println("Battery depleted! Need to charge.");
        }
    }
    
    @Override
    public String getVehicleType() {
        return "Electric Scooter (" + brand + ")";
    }
    
    @Override
    public double getMaxSpeed() {
        return MAX_SPEED;
    }
    
    public void chargeBattery() {
        batteryPercentage = 100;
        System.out.println("Battery fully charged! ⚡");
    }
}

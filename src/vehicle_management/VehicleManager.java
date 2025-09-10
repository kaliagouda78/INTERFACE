package vehicle_management;

class VehicleManager {
    public static void demonstrateVehicle(Vehicle vehicle) {
        System.out.println("\n=== Testing " + vehicle.getVehicleType() + " ===");
        System.out.println("Max Speed: " + vehicle.getMaxSpeed() + " km/h");
        
        vehicle.start();
        vehicle.accelerate();
        vehicle.accelerate();
        
        if (vehicle instanceof Maintainable) {
            Maintainable maintainableVehicle = (Maintainable) vehicle;
            System.out.println("Maintenance needed every " + 
                             maintainableVehicle.getMaintenanceInterval() + " days");
            maintainableVehicle.performMaintenance();
        } else {
            System.out.println("This vehicle doesn't require regular maintenance");
        }
        
        vehicle.stop();
    }
    
    public static void compareVehicles(Vehicle[] vehicles) {
        System.out.println("\n=== Vehicle Comparison ===");
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getVehicleType() + " - Max Speed: " + 
                             vehicle.getMaxSpeed() + " km/h");
        }
        
        Vehicle fastest = vehicles[0];
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getMaxSpeed() > fastest.getMaxSpeed()) {
                fastest = vehicle;
            }
        }
        System.out.println("Fastest vehicle: " + fastest.getVehicleType());
    }
    
    public static void performMaintenanceCheck(Vehicle vehicle) {
        System.out.println("\n=== Maintenance Check for " + vehicle.getVehicleType() + " ===");
        if (vehicle instanceof Maintainable) {
            Maintainable maintainableVehicle = (Maintainable) vehicle;
            System.out.println("Maintenance required every " + 
                             maintainableVehicle.getMaintenanceInterval() + " days");
            maintainableVehicle.performMaintenance();
        } else {
            System.out.println("No maintenance schedule required for this vehicle");
        }
    }
}
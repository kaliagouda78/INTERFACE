package vehicle_management;
import java.util.Scanner;

public class VehicleManagementSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static Vehicle[] vehicles = new Vehicle[10];
    private static int vehicleCount = 0;
    
    public static void main(String[] args) {
        System.out.println("🚀 Vehicle Management System");
        System.out.println("=============================");
        
        int choice;
        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1 -> createVehicle();
                case 2 -> displayAllVehicles();
                case 3 -> operateVehicle();
                case 4 -> compareAllVehicles();
                case 5 -> checkMaintenance();
                case 6 -> chargeScooter();
                case 0 -> System.out.println("Thank you for using Vehicle Management System! 👋");
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 0);
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1. Create Vehicle");
        System.out.println("2. Display All Vehicles");
        System.out.println("3. Operate Vehicle");
        System.out.println("4. Compare Vehicles");
        System.out.println("5. Check Maintenance");
        System.out.println("6. Charge Electric Scooter");
        System.out.println("0. Exit");
        System.out.println("=========================");
    }
    
    private static void createVehicle() {
        if (vehicleCount >= 10) {
            System.out.println("Maximum vehicle limit reached (10 vehicles)!");
            return;
        }
        
        System.out.println("\nSelect Vehicle Type:");
        System.out.println("1. Car");
        System.out.println("2. Motorcycle");
        System.out.println("3. Electric Scooter");
        System.out.println("4. Bicycle");
        System.out.print("Enter choice: ");
        int type = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Enter brand: ");
        String brand = scanner.nextLine();
        
        Vehicle vehicle = switch (type) {
            case 1 -> {
                System.out.print("Enter model: ");
                String model = scanner.nextLine();
                yield new Car(brand, model);
            }
            case 2 -> {
                System.out.print("Enter engine CC: ");
                int engineCC = scanner.nextInt();
                yield new Motorcycle(brand, engineCC);
            }
            case 3 -> {
                System.out.print("Enter battery percentage: ");
                int battery = scanner.nextInt();
                yield new ElectricScooter(brand, battery);
            }
            case 4 -> {
                System.out.print("Enter bicycle type: ");
                String bikeType = scanner.nextLine();
                yield new Bicycle(brand, bikeType);
            }
            default -> {
                System.out.println("Invalid vehicle type!");
                yield null;
            }
        };
        
        if (vehicle != null) {
            vehicles[vehicleCount] = vehicle;
            vehicleCount++;
            System.out.println("✅ " + vehicle.getVehicleType() + " created successfully!");
        }
    }
    
    private static void displayAllVehicles() {
        if (vehicleCount == 0) {
            System.out.println("No vehicles available. Create some vehicles first!");
            return;
        }
        
        System.out.println("\n=== All Vehicles ===");
        for (int i = 0; i < vehicleCount; i++) {
            System.out.println((i + 1) + ". " + vehicles[i].getVehicleType() + 
                             " (Max Speed: " + vehicles[i].getMaxSpeed() + " km/h)");
        }
    }
    
    private static void operateVehicle() {
        if (vehicleCount == 0) {
            System.out.println("No vehicles available. Create some vehicles first!");
            return;
        }
        
        displayAllVehicles();
        System.out.print("Select vehicle number: ");
        int index = scanner.nextInt() - 1;
        
        if (index < 0 || index >= vehicleCount) {
            System.out.println("Invalid vehicle number!");
            return;
        }
        
        Vehicle selectedVehicle = vehicles[index];
        
        System.out.println("\nOperations for " + selectedVehicle.getVehicleType() + ":");
        System.out.println("1. Start");
        System.out.println("2. Accelerate");
        System.out.println("3. Stop");
        System.out.print("Enter operation: ");
        int operation = scanner.nextInt();
        
        switch (operation) {
            case 1 -> selectedVehicle.start();
            case 2 -> selectedVehicle.accelerate();
            case 3 -> selectedVehicle.stop();
            default -> System.out.println("Invalid operation!");
        }
    }
    
    private static void compareAllVehicles() {
        if (vehicleCount == 0) {
            System.out.println("No vehicles available. Create some vehicles first!");
            return;
        }
        
        Vehicle[] activeVehicles = new Vehicle[vehicleCount];
        for (int i = 0; i < vehicleCount; i++) {
            activeVehicles[i] = vehicles[i];
        }
        VehicleManager.compareVehicles(activeVehicles);
    }
    
    private static void checkMaintenance() {
        if (vehicleCount == 0) {
            System.out.println("No vehicles available. Create some vehicles first!");
            return;
        }
        
        displayAllVehicles();
        System.out.print("Select vehicle number for maintenance check: ");
        int index = scanner.nextInt() - 1;
        
        if (index < 0 || index >= vehicleCount) {
            System.out.println("Invalid vehicle number!");
            return;
        }
        
        VehicleManager.performMaintenanceCheck(vehicles[index]);
    }
    
    private static void chargeScooter() {
        boolean foundScooter = false;
        
        System.out.println("\nAvailable Electric Scooters:");
        for (int i = 0; i < vehicleCount; i++) {
            if (vehicles[i] instanceof ElectricScooter) {
                System.out.println((i + 1) + ". " + vehicles[i].getVehicleType());
                foundScooter = true;
            }
        }
        
        if (!foundScooter) {
            System.out.println("No electric scooters available!");
            return;
        }
        
        System.out.print("Select scooter number: ");
        int index = scanner.nextInt() - 1;
        
        if (index < 0 || index >= vehicleCount || 
            !(vehicles[index] instanceof ElectricScooter)) {
            System.out.println("Invalid scooter selection!");
            return;
        }
        
        ElectricScooter scooter = (ElectricScooter) vehicles[index];
        scooter.chargeBattery();
    }
}
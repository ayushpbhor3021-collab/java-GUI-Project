package com.first;

import java.util.ArrayList;
import java.util.Scanner;

public class Vehicle_System {

    static ArrayList<Vehicle> vehicles = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        addVehicles();

        int choice;

        do {

            System.out.println("\n====== VEHICLE RENTAL SYSTEM ======");
            System.out.println("1. Visit Vehicles");
            System.out.println("2. Take Vehicle On Rent");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    visitFlow(sc);
                    break;

                case 2:
                    takeOnRentFlow(sc);
                    break;

                case 3:
                    adminLogin(sc);
                    break;

                case 4:
                    System.out.println("Thank You For Visiting!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }

    // ================= ADMIN LOGIN =================
    public static void adminLogin(Scanner sc) {

        System.out.println("\n====== ADMIN LOGIN ======");
        System.out.print("Enter Admin ID: ");
        String adminId = sc.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = sc.nextLine().trim();

        if (adminId.equals("admin") && password.equals("1234")) {
            System.out.println("Login Successful!");
            adminPanel(sc);
        } else {
            System.out.println("Invalid Admin Credentials!");
        }
    }

    // ================= ADMIN PANEL =================
    public static void adminPanel(Scanner sc) {

        int choice;

        do {
            System.out.println("\n====== ADMIN PANEL ======");
            System.out.println("1. View All Vehicles");
            System.out.println("2. Add New Vehicle");
            System.out.println("3. Update Vehicle Price");
            System.out.println("4. View Rent History");
            System.out.println("5. Logout");
            System.out.print("Enter Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    showAllVehicles();
                    break;

                case 2:
                    addNewVehicle(sc);
                    break;

                case 3:
                    updateVehiclePrice(sc);
                    break;

                case 4:
                    System.out.println(FileManager.readFile());
                    break;

                case 5:
                    System.out.println("Logging Out...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    // ================= VISIT FLOW =================
    public static void visitFlow(Scanner sc) {

        String type = selectType(sc);
        showVehiclesByType(type);

        System.out.print("\nEnter vehicle number to view details: ");
        int choice = Integer.parseInt(sc.nextLine());

        int index = 1;

        for (Vehicle v : vehicles) {
            if (v.type.equalsIgnoreCase(type) && v.isAvailable) {

                if (index == choice) {
                    v.displayDetails();
                    return;
                }
                index++;
            }
        }

        System.out.println("Invalid selection!");
    }

    // ================= TAKE ON RENT FLOW =================
    public static void takeOnRentFlow(Scanner sc) {

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter Driving License Number: ");
        String license = sc.nextLine();

        if (license.length() < 5) {
            System.out.println("Invalid License Number!");
            return;
        }

        System.out.print("Enter Aadhar Number: ");
        String aadhar = sc.nextLine();

        if (aadhar.length() != 12) {
            System.out.println("Aadhar must be 12 digits!");
            return;
        }

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        if (address.isEmpty()) {
            System.out.println("Address cannot be empty!");
            return;
        }

        String type = selectType(sc);
        showVehiclesByType(type);

        System.out.print("\nEnter vehicle number to rent: ");
        int choice = Integer.parseInt(sc.nextLine());

        int index = 1;
        Vehicle selectedVehicle = null;

        for (Vehicle v : vehicles) {
            if (v.type.equalsIgnoreCase(type) && v.isAvailable) {

                if (index == choice) {
                    selectedVehicle = v;
                    break;
                }
                index++;
            }
        }

        if (selectedVehicle == null) {
            System.out.println("Invalid selection!");
            return;
        }

        selectedVehicle.displayDetails();

        System.out.print("\nEnter number of days: ");
        int days = Integer.parseInt(sc.nextLine());

        double total = BillGenerator.generateBill(selectedVehicle, days);

        selectedVehicle.isAvailable = false;

        FileManager.saveToFile(customerName, license, aadhar,
                address, selectedVehicle, days, total);
    }

    // ================= SELECT TYPE =================
    public static String selectType(Scanner sc) {

        System.out.println("\nSelect Vehicle Type:");
        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Sports Bike");
        System.out.println("4. Scooty");

        int choice = Integer.parseInt(sc.nextLine());

        switch (choice) {
            case 1: return "Car";
            case 2: return "Bike";
            case 3: return "Sports Bike";
            case 4: return "Scooty";
            default:
                System.out.println("Invalid Type!");
                return selectType(sc);
        }
    }

    // ================= SHOW VEHICLES =================
    public static void showVehiclesByType(String type) {

        System.out.println("\nAvailable " + type + "s:");

        int index = 1;

        for (Vehicle v : vehicles) {
            if (v.type.equalsIgnoreCase(type) && v.isAvailable) {
                System.out.println(index + ". " + v.name + " (₹" + v.pricePerDay + "/day)");
                index++;
            }
        }

        if (index == 1) {
            System.out.println("No vehicles available!");
        }
    }

    public static void showAllVehicles() {

        System.out.println("\n===== ALL VEHICLES =====");

        for (Vehicle v : vehicles) {
            System.out.println(
                    v.name + " | " +
                    v.type + " | Available: " +
                    v.isAvailable +
                    " | Price: " + v.pricePerDay
            );
        }
    }

    // ================= ADD NEW VEHICLE =================
    public static void addNewVehicle(Scanner sc) {

        System.out.print("Enter Vehicle Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Fuel Type: ");
        String fuel = sc.nextLine();

        System.out.print("Enter Mileage: ");
        int mileage = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Price Per Day: ");
        double price = Double.parseDouble(sc.nextLine());

        vehicles.add(new Vehicle(name, type, fuel, mileage, price));

        System.out.println("Vehicle Added Successfully!");
    }

    public static void updateVehiclePrice(Scanner sc) {

        System.out.print("Enter Vehicle Name to Update: ");
        String name = sc.nextLine();

        for (Vehicle v : vehicles) {

            if (v.name.equalsIgnoreCase(name)) {

                System.out.println("Current Price: " + v.pricePerDay);
                System.out.print("Enter New Price: ");
                v.pricePerDay = Double.parseDouble(sc.nextLine());

                System.out.println("Price Updated Successfully!");
                return;
            }
        }

        System.out.println("Vehicle Not Found!");
    }

    // ================= DEFAULT VEHICLES =================
    public static void addVehicles() {

        // 10 Cars
        vehicles.add(new Vehicle("Swift", "Car", "Petrol", 22, 1500));
        vehicles.add(new Vehicle("Baleno", "Car", "Petrol", 23, 1600));
        vehicles.add(new Vehicle("Creta", "Car", "Diesel", 19, 2500));
        vehicles.add(new Vehicle("Fortuner", "Car", "Diesel", 15, 5000));
        vehicles.add(new Vehicle("i20", "Car", "Petrol", 20, 1400));
        vehicles.add(new Vehicle("City", "Car", "Petrol", 18, 2000));
        vehicles.add(new Vehicle("Verna", "Car", "Diesel", 21, 2200));
        vehicles.add(new Vehicle("Thar", "Car", "Diesel", 14, 3500));
        vehicles.add(new Vehicle("Nexon", "Car", "Petrol", 17, 1800));
        vehicles.add(new Vehicle("Scorpio", "Car", "Diesel", 16, 3000));

        // 10 Bikes
        vehicles.add(new Vehicle("Shine", "Bike", "Petrol", 55, 600));
        vehicles.add(new Vehicle("Splendor", "Bike", "Petrol", 60, 500));
        vehicles.add(new Vehicle("FZ", "Bike", "Petrol", 45, 800));
        vehicles.add(new Vehicle("Unicorn", "Bike", "Petrol", 50, 700));
        vehicles.add(new Vehicle("Pulsar 125", "Bike", "Petrol", 48, 750));
        vehicles.add(new Vehicle("Apache 160", "Bike", "Petrol", 42, 900));
        vehicles.add(new Vehicle("Glamour", "Bike", "Petrol", 58, 550));
        vehicles.add(new Vehicle("Xtreme", "Bike", "Petrol", 46, 850));
        vehicles.add(new Vehicle("Hornet", "Bike", "Petrol", 40, 950));
        vehicles.add(new Vehicle("Discover", "Bike", "Petrol", 52, 650));

        // 10 Sports Bikes
        vehicles.add(new Vehicle("R15", "Sports Bike", "Petrol", 40, 1500));
        vehicles.add(new Vehicle("RC 200", "Sports Bike", "Petrol", 35, 2000));
        vehicles.add(new Vehicle("Ninja 300", "Sports Bike", "Petrol", 30, 3500));
        vehicles.add(new Vehicle("CBR 250R", "Sports Bike", "Petrol", 32, 2500));
        vehicles.add(new Vehicle("Dominar 400", "Sports Bike", "Petrol", 28, 2200));
        vehicles.add(new Vehicle("Gixxer SF", "Sports Bike", "Petrol", 38, 1800));
        vehicles.add(new Vehicle("MT-15", "Sports Bike", "Petrol", 45, 1700));
        vehicles.add(new Vehicle("Duke 390", "Sports Bike", "Petrol", 25, 3000));
        vehicles.add(new Vehicle("BMW G310R", "Sports Bike", "Petrol", 27, 4000));
        vehicles.add(new Vehicle("Z900", "Sports Bike", "Petrol", 20, 6000));

        // 10 Scooty
        vehicles.add(new Vehicle("Activa", "Scooty", "Petrol", 50, 400));
        vehicles.add(new Vehicle("Jupiter", "Scooty", "Petrol", 48, 450));
        vehicles.add(new Vehicle("Access 125", "Scooty", "Petrol", 47, 500));
        vehicles.add(new Vehicle("NTorq", "Scooty", "Petrol", 42, 600));
        vehicles.add(new Vehicle("Pleasure", "Scooty", "Petrol", 52, 350));
        vehicles.add(new Vehicle("RayZR", "Scooty", "Petrol", 49, 420));
        vehicles.add(new Vehicle("Burgman", "Scooty", "Petrol", 45, 650));
        vehicles.add(new Vehicle("Dio", "Scooty", "Petrol", 55, 380));
        vehicles.add(new Vehicle("Maestro", "Scooty", "Petrol", 50, 410));
        vehicles.add(new Vehicle("Fascino", "Scooty", "Petrol", 53, 430));
    }
}
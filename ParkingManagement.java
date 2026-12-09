package com.dec9;

import java.util.Scanner;

class Vehicle {

    private int vehicleId;
    private String ownerName;
    private String vehicleType;
    private double parkingFee;
    private boolean parked;

    Vehicle(int vehicleId, String ownerName,
            String vehicleType, double parkingFee) {

        this.vehicleId = vehicleId;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.parkingFee = parkingFee;
        this.parked = true;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public boolean isParked() {
        return parked;
    }

    public void displayVehicle() {

        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Fee: " + parkingFee);

        if (parked) {
            System.out.println("Status: Parked");
        } else {
            System.out.println("Status: Exited");
        }

        System.out.println("----------------------");
    }

    public void parkVehicle() {

        if (!parked) {
            parked = true;
            System.out.println("Vehicle Parked Successfully!");
        } else {
            System.out.println("Vehicle is already parked!");
        }
    }

    public void removeVehicle() {

        if (parked) {
            parked = false;
            System.out.println("Vehicle Exited Successfully!");
        } else {
            System.out.println("Vehicle has already exited!");
        }
    }
}

public class ParkingManagement {

    static Scanner sc = new Scanner(System.in);

    static Vehicle vehicles[] = new Vehicle[100];

    static int count = 0;

    static void addVehicle() {

        if (count == vehicles.length) {
            System.out.println("Parking Record is Full!");
            return;
        }

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (searchVehicleById(id) != null) {
            System.out.println("Vehicle ID already exists!");
            return;
        }

        System.out.print("Enter Owner Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Vehicle Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Parking Fee: ");
        double fee = sc.nextDouble();

        vehicles[count] = new Vehicle(id, name, type, fee);
        count++;

        System.out.println("Vehicle Added Successfully!");
    }

    static Vehicle searchVehicleById(int id) {

        for (int i = 0; i < count; i++) {

            if (vehicles[i].getVehicleId() == id) {
                return vehicles[i];
            }
        }

        return null;
    }

    static void searchVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();

        Vehicle v = searchVehicleById(id);

        if (v != null) {
            v.displayVehicle();
        } else {
            System.out.println("Vehicle Not Found!");
        }
    }

    static void displayVehicles() {

        if (count == 0) {
            System.out.println("No Vehicles Available!");
            return;
        }

        for (int i = 0; i < count; i++) {
            vehicles[i].displayVehicle();
        }
    }

    static void parkVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();

        Vehicle v = searchVehicleById(id);

        if (v != null) {
            v.parkVehicle();
        } else {
            System.out.println("Vehicle Not Found!");
        }
    }

    static void removeVehicle() {

        System.out.print("Enter Vehicle ID: ");
        int id = sc.nextInt();

        Vehicle v = searchVehicleById(id);

        if (v != null) {
            v.removeVehicle();
        } else {
            System.out.println("Vehicle Not Found!");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== PARKING LOT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Vehicle");
            System.out.println("2. Display Vehicles");
            System.out.println("3. Search Vehicle");
            System.out.println("4. Park Vehicle");
            System.out.println("5. Remove Vehicle");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addVehicle();
                    break;

                case 2:
                    displayVehicles();
                    break;

                case 3:
                    searchVehicle();
                    break;

                case 4:
                    parkVehicle();
                    break;

                case 5:
                    removeVehicle();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
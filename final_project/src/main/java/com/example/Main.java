package com.example;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        HashMap<Integer, Driver> drivers = new HashMap<>();
        HashMap<Integer, Maintenance> maintenanceRecords = new HashMap<>();
        HashMap<Integer, Trip> trips = new HashMap<>();
        HashMap<Integer, Vehicle> vehicles = new HashMap<>();
        FileOperations fileOperations = new FileOperations();
        fileOperations.getFilesOnStart(drivers, maintenanceRecords, trips, vehicles)
    }
}
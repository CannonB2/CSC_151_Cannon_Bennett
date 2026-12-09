package com.example;

import java.util.*;
import java.io.*;

public class FileOperations {

    private static final String BASE_FILE_PATH = "T:\\CSC_151_Cannon_Bennett\\final_project\\csv_files";
    private static final String DRIVERS_PATH = BASE_FILE_PATH + "\\drivers.csv";
    private static final String MAINTENANCE_PATH = BASE_FILE_PATH + "\\maintenance.csv";
    private static final String TRIPS_PATH = BASE_FILE_PATH + "\\trips.csv";
    private static final String VEHICLES_PATH = BASE_FILE_PATH + "\\vehicles.csv";

    public static void getFilesOnStart(HashMap<Integer, Driver> driverMap, HashMap<Integer, Maintenance> maintenanceMap, HashMap<Integer, Trip> tripMap, HashMap<Integer, Vehicle> vehicleMap) {
        Driver driver = new Driver();
        Maintenance maintenance = new Maintenance();
        Trip trip = new trip();
        Vehicle vehicle = new vehicle();
        String line;
        String[] fileList = {DRIVERS_PATH, MAINTENANCE_PATH, TRIPS_PATH, VEHICLES_PATH};

        try {
            BufferedReader fileReader = new BufferedReader();

            for (String file : fileList) {
                String[] splitLine = line
            }
        } catch (IOException e) {
            System.out.println("Error while handling Buffered Reader object.");
        }
    }
}
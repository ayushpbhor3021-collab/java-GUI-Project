package com.first;

import java.io.*;

public class FileManager {

    public static void saveToFile(String customerName, String license, String aadhar,
                                  String address, Vehicle vehicle, int days, double total) {

        try {
            FileWriter writer = new FileWriter("RentHistory.txt", true);

            writer.write("Customer: " + customerName + "\n");
            writer.write("License: " + license + "\n");
            writer.write("Aadhar: " + aadhar + "\n");
            writer.write("Address: " + address + "\n");
            writer.write("Vehicle: " + vehicle.name + "\n");
            writer.write("Type: " + vehicle.type + "\n");
            writer.write("Days: " + days + "\n");
            writer.write("Total Bill: " + total + "\n");
            writer.write("-----------------------------\n");

            writer.close();

            System.out.println("Rent history saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    // ✅ Now returns String
    public static String readFile() {

        StringBuilder data = new StringBuilder();

        try {
            BufferedReader br = new BufferedReader(new FileReader("RentHistory.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                data.append(line).append("\n");
            }

            br.close();

        } catch (IOException e) {
            return "No rental history found!";
        }

        return data.toString();
    }
}
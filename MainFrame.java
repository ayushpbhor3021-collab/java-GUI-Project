package com.first;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class MainFrame extends JFrame {

    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    public MainFrame() {
        setTitle("Vehicle Rental System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeVehicles();
        createUI();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }

    private void initializeVehicles() {
        vehicles.add(new Vehicle("Activa 6G", "Scooter", "Petrol", 50, 500));
        vehicles.add(new Vehicle("Jupiter", "Scooter", "Petrol", 48, 450));
        vehicles.add(new Vehicle("Pulsar 150", "Bike", "Petrol", 45, 800));
        vehicles.add(new Vehicle("Apache RTR", "Bike", "Petrol", 40, 900));
        vehicles.add(new Vehicle("Swift", "Car", "Petrol", 20, 2000));
    }

    private void createUI() {

        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));

        JButton viewBtn = new JButton("View Vehicles");
        JButton rentBtn = new JButton("Rent Vehicle");
        JButton historyBtn = new JButton("View History");
        JButton exitBtn = new JButton("Exit");

        panel.add(viewBtn);
        panel.add(rentBtn);
        panel.add(historyBtn);
        panel.add(exitBtn);

        add(panel);

        viewBtn.addActionListener(e -> showVehicles());
        rentBtn.addActionListener(e -> rentVehicle());
        historyBtn.addActionListener(e -> showHistory());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private void showVehicles() {

        String[] column = {"Name", "Type", "Price/Day", "Available"};
        DefaultTableModel model = new DefaultTableModel(column, 0);

        for (Vehicle v : vehicles) {
            model.addRow(new Object[]{
                    v.getName(),
                    v.getType(),
                    v.getPricePerDay(),
                    v.isAvailable() ? "Yes" : "No"
            });
        }

        JTable table = new JTable(model);
        JOptionPane.showMessageDialog(this, new JScrollPane(table));
    }

    private void rentVehicle() {

        String name = JOptionPane.showInputDialog("Enter Customer Name:");

        String[] vehicleNames = vehicles.stream()
                .filter(Vehicle::isAvailable)
                .map(Vehicle::getName)
                .toArray(String[]::new);

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "Select Vehicle:",
                "Vehicle Selection",
                JOptionPane.QUESTION_MESSAGE,
                null,
                vehicleNames,
                vehicleNames[0]);

        int days = Integer.parseInt(JOptionPane.showInputDialog("Enter days:"));

        for (Vehicle v : vehicles) {
            if (v.getName().equals(selected) && v.isAvailable()) {

                v.rentVehicle();

                double total = BillGenerator.generateBill(v, days);

                FileManager.saveToFile(name, "NA", "NA", "NA", v, days, total);

                JOptionPane.showMessageDialog(this, "Total Bill: " + total);
                return;
            }
        }
    }

    private void showHistory() {
        String history = FileManager.readFile();
        JTextArea area = new JTextArea(history);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area));
    }
}
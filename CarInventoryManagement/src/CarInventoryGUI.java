
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class CarInventoryGUI extends JFrame {

    JTextField brandField, modelField, yearField;
    JTextField priceField, quantityField;

    JComboBox<String> fuelBox;

    JTable carTable;
    DefaultTableModel model;

    JButton addButton, updateButton, deleteButton;
    JButton searchButton, clearButton, viewButton;

    public CarInventoryGUI() {

        setTitle("Car Inventory Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Heading
        JLabel heading = new JLabel("CAR INVENTORY MANAGEMENT SYSTEM");

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setHorizontalAlignment(JLabel.CENTER);

        mainPanel.add(heading, BorderLayout.NORTH);

        // Input Form
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        brandField = new JTextField();
        modelField = new JTextField();
        yearField = new JTextField();
        priceField = new JTextField();
        quantityField = new JTextField();

        String[] fuelTypes = {
            "Petrol", "Diesel", "Electric", "Hybrid", "CNG"
        };

        fuelBox = new JComboBox<>(fuelTypes);

        formPanel.add(new JLabel("Car Brand:"));
        formPanel.add(brandField);

        formPanel.add(new JLabel("Car Model:"));
        formPanel.add(modelField);

        formPanel.add(new JLabel("Manufacturing Year:"));
        formPanel.add(yearField);

        formPanel.add(new JLabel("Price:"));
        formPanel.add(priceField);

        formPanel.add(new JLabel("Fuel Type:"));
        formPanel.add(fuelBox);

        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(quantityField);

        // Table
        String[] columns = {
            "Car ID", "Brand", "Model", "Year",
            "Price", "Fuel Type", "Quantity"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        carTable = new JTable(model);
        carTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(carTable);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());

        addButton = new JButton("Add Car");
        updateButton = new JButton("Update");
        deleteButton = new JButton("Delete");
        searchButton = new JButton("Search");
        viewButton = new JButton("View All");
        clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(clearButton);

        // Center Panel
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(formPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // Button Actions
        addButton.addActionListener(e -> addCar());

        updateButton.addActionListener(e -> updateCar());

        deleteButton.addActionListener(e -> deleteCar());

        searchButton.addActionListener(e -> searchCar());

        viewButton.addActionListener(e -> loadCars());

        clearButton.addActionListener(e -> clearFields());

        // Select table row to fill input fields
        carTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = carTable.getSelectedRow();

                if (row != -1) {

                    brandField.setText(
                        model.getValueAt(row, 1).toString()
                    );

                    modelField.setText(
                        model.getValueAt(row, 2).toString()
                    );

                    yearField.setText(
                        model.getValueAt(row, 3).toString()
                    );

                    priceField.setText(
                        model.getValueAt(row, 4).toString()
                    );

                    fuelBox.setSelectedItem(
                        model.getValueAt(row, 5).toString()
                    );

                    quantityField.setText(
                        model.getValueAt(row, 6).toString()
                    );
                }
            }
        });

        loadCars();

        setVisible(true);
    }

    // Read and validate car details
    private Car readCarDetails() {

        String brand = brandField.getText().trim();
        String carModel = modelField.getText().trim();
        String yearText = yearField.getText().trim();
        String priceText = priceField.getText().trim();
        String quantityText = quantityField.getText().trim();

        if (brand.isEmpty() || carModel.isEmpty()
                || yearText.isEmpty() || priceText.isEmpty()
                || quantityText.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields!"
            );

            return null;
        }

        try {

            int year = Integer.parseInt(yearText);
            double price = Double.parseDouble(priceText);
            int quantity = Integer.parseInt(quantityText);

            if (year < 1886 || year > 2100) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid manufacturing year!"
                );
                return null;
            }

            if (!Double.isFinite(price) || price <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Price must be greater than zero!"
                );
                return null;
            }

            if (quantity <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Quantity must be greater than zero!"
                );
                return null;
            }

            return new Car(
                0,
                brand,
                carModel,
                year,
                price,
                fuelBox.getSelectedItem().toString(),
                quantity
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Enter valid numeric values for year, price and quantity!"
            );

            return null;
        }
    }

    // ADD CAR
    private void addCar() {

        Car car = readCarDetails();

        if (car == null) {
            return;
        }

        String sql = "INSERT INTO cars "
            + "(brand, model, year, price, fuel_type, quantity) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.connect()) {

            if (conn == null) {
                JOptionPane.showMessageDialog(
                    this, "Database connection failed!"
                );
                return;
            }

            try (PreparedStatement pstmt =
                    conn.prepareStatement(sql)) {

                pstmt.setString(1, car.getBrand());
                pstmt.setString(2, car.getModel());
                pstmt.setInt(3, car.getYear());
                pstmt.setDouble(4, car.getPrice());
                pstmt.setString(5, car.getFuelType());
                pstmt.setInt(6, car.getQuantity());

                pstmt.executeUpdate();

                JOptionPane.showMessageDialog(
                    this, "Car Added Successfully!"
                );

                clearFields();
                loadCars();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this, "Database Error: " + e.getMessage()
            );
        }
    }

    // DISPLAY ALL CARS
    private void loadCars() {

        model.setRowCount(0);

        String sql = "SELECT * FROM cars ORDER BY car_id";

        try (Connection conn = Database.connect()) {

            if (conn == null) {
                return;
            }

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {

                    model.addRow(new Object[] {
                        rs.getInt("car_id"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getInt("year"),
                        rs.getDouble("price"),
                        rs.getString("fuel_type"),
                        rs.getInt("quantity")
                    });
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this, "Error loading cars: " + e.getMessage()
            );
        }
    }

    // SEARCH CAR
    private void searchCar() {

        String keyword = JOptionPane.showInputDialog(
            this, "Enter car ID, brand or model to search:"
        );

        if (keyword == null || keyword.trim().isEmpty()) {
            return;
        }

        model.setRowCount(0);

        String sql = "SELECT * FROM cars "
            + "WHERE CAST(car_id AS TEXT) = ? "
            + "OR brand LIKE ? OR model LIKE ? "
            + "ORDER BY car_id";

        try (Connection conn = Database.connect()) {

            if (conn == null) {
                return;
            }

            try (PreparedStatement pstmt =
                    conn.prepareStatement(sql)) {

                String search = keyword.trim();

                pstmt.setString(1, search);
                pstmt.setString(2, "%" + search + "%");
                pstmt.setString(3, "%" + search + "%");

                try (ResultSet rs = pstmt.executeQuery()) {

                    while (rs.next()) {

                        model.addRow(new Object[] {
                            rs.getInt("car_id"),
                            rs.getString("brand"),
                            rs.getString("model"),
                            rs.getInt("year"),
                            rs.getDouble("price"),
                            rs.getString("fuel_type"),
                            rs.getInt("quantity")
                        });
                    }
                }
            }

            if (model.getRowCount() == 0) {

                JOptionPane.showMessageDialog(
                    this, "No matching car found!"
                );
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this, "Search Error: " + e.getMessage()
            );
        }
    }

    // UPDATE CAR
    private void updateCar() {

        int row = carTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a car from the table!"
            );

            return;
        }

        int id = Integer.parseInt(
            model.getValueAt(row, 0).toString()
        );

        Car car = readCarDetails();

        if (car == null) {
            return;
        }

        String sql = "UPDATE cars SET brand=?, model=?, "
            + "year=?, price=?, fuel_type=?, quantity=? "
            + "WHERE car_id=?";

        try (Connection conn = Database.connect()) {

            if (conn == null) {
                return;
            }

            try (PreparedStatement pstmt =
                    conn.prepareStatement(sql)) {

                pstmt.setString(1, car.getBrand());
                pstmt.setString(2, car.getModel());
                pstmt.setInt(3, car.getYear());
                pstmt.setDouble(4, car.getPrice());
                pstmt.setString(5, car.getFuelType());
                pstmt.setInt(6, car.getQuantity());
                pstmt.setInt(7, id);

                pstmt.executeUpdate();

                JOptionPane.showMessageDialog(
                    this, "Car Updated Successfully!"
                );

                clearFields();
                loadCars();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this, "Update Error: " + e.getMessage()
            );
        }
    }

    // DELETE CAR
    private void deleteCar() {

        int row = carTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a car to delete!"
            );

            return;
        }

        int id = Integer.parseInt(
            model.getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this car?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM cars WHERE car_id=?";

        try (Connection conn = Database.connect()) {

            if (conn == null) {
                return;
            }

            try (PreparedStatement pstmt =
                    conn.prepareStatement(sql)) {

                pstmt.setInt(1, id);

                pstmt.executeUpdate();

                JOptionPane.showMessageDialog(
                    this, "Car Deleted Successfully!"
                );

                clearFields();
                loadCars();
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this, "Delete Error: " + e.getMessage()
            );
        }
    }

    // CLEAR INPUT FIELDS
    private void clearFields() {

        brandField.setText("");
        modelField.setText("");
        yearField.setText("");
        priceField.setText("");
        quantityField.setText("");

        fuelBox.setSelectedIndex(0);

        carTable.clearSelection();
    }
}

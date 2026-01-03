# Triple A Bundle House - Order Management System

A Java Swing application for managing customer orders at Triple A Bundle House.

## Requirements
- Java 6-11
- MySQL Server
- mysql-connector-java-5.1.31.jar

## Features
- Menu bar with 4 menus (File, Order, View, Help)
- Order form with 10+ Swing components
- Database connection and CRUD operations
- Search functionality
- Confirmation dialogs
- Event handling

## Database Setup

1. Start MySQL server
2. Run the SQL script:

```bash
mysql -u root -p < database_setup.sql
```

## Configuration

Edit `DatabaseConnection.java` to match your MySQL settings:
```java
private static final String URL = "jdbc:mysql://localhost:3306/triple_a_bundle";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

## Compilation

```bash
javac -cp ".:mysql-connector-java-5.1.31.jar" *.java
```

For Windows:
```bash
javac -cp ".;mysql-connector-java-5.1.31.jar" *.java
```

## Running

```bash
java -cp ".:mysql-connector-java-5.1.31.jar" TripleABundleHouse
```

For Windows:
```bash
java -cp ".;mysql-connector-java-5.1.31.jar" TripleABundleHouse
```

## Components Used (10+)

1. JTextField - Order ID, Customer Name, Phone, Email
2. JComboBox - Product Type selection
3. JSpinner - Quantity selection
4. JRadioButton - Delivery/Pickup options
5. JCheckBox - Gift wrap option
6. JTextArea - Address input
7. JButton - Submit, Clear, Cancel, Search
8. JTable - Display orders
9. JScrollPane - Scrollable text area and table
10. JMenuBar/JMenu/JMenuItem - Navigation menus

## SQL Operations

- INSERT: Add new orders
- SELECT: Search and display orders
- Prepared Statements for security

## Project Structure

- `TripleABundleHouse.java` - Main application with menu bar
- `OrderForm.java` - Order creation form
- `SearchPage.java` - Search and display orders
- `DatabaseConnection.java` - Database connectivity
- `database_setup.sql` - Database schema and sample data

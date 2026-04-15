import java.sql.*;
import java.util.Scanner;

public class MunicipalTaxSystem {

    static final String URL = "jdbc:mysql://localhost:3306/municipal_db";
    static final String USER = "root";
    static final String PASSWORD = "root"; 

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            System.out.println("❌ Database Connection Failed!");
            return null;
        }
    }

    
    public static void createTable() {
        try {
            Connection con = getConnection();

            String query = "CREATE TABLE IF NOT EXISTS taxpayers (" +
                    "id INT PRIMARY KEY AUTO_INCREMENT," +
                    "name VARCHAR(100)," +
                    "property_type VARCHAR(50)," +
                    "tax_amount DOUBLE," +
                    "paid_amount DOUBLE)";

            Statement st = con.createStatement();
            st.execute(query);

            System.out.println("✅ Table Ready!");
            con.close();

        } catch (Exception e) {
            System.out.println("Error creating table!");
        }
    }


    public static void addTaxpayer(Scanner sc) {
        try {
            Connection con = getConnection();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Property Type: ");
            String property = sc.nextLine();

            System.out.print("Enter Tax Amount: ");
            double tax = sc.nextDouble();

            System.out.print("Enter Paid Amount: ");
            double paid = sc.nextDouble();
            sc.nextLine();

            String query = "INSERT INTO taxpayers(name, property_type, tax_amount, paid_amount) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, property);
            ps.setDouble(3, tax);
            ps.setDouble(4, paid);

            ps.executeUpdate();
            System.out.println("✅ Taxpayer Added!");

            con.close();

        } catch (Exception e) {
            System.out.println("Error adding taxpayer!");
        }
    }

 
    public static void viewTaxpayers() {
        try {
            Connection con = getConnection();

            String query = "SELECT * FROM taxpayers";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- TAXPAYER LIST ---");
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") +
                        " | Name: " + rs.getString("name") +
                        " | Property: " + rs.getString("property_type") +
                        " | Tax: " + rs.getDouble("tax_amount") +
                        " | Paid: " + rs.getDouble("paid_amount")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error fetching data!");
        }
    }

    public static void updatePayment(Scanner sc) {
        try {
            Connection con = getConnection();

            System.out.print("Enter Taxpayer ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Paid Amount: ");
            double paid = sc.nextDouble();
            sc.nextLine();

            String query = "UPDATE taxpayers SET paid_amount=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, paid);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Payment Updated!");
            else
                System.out.println("❌ ID Not Found!");

            con.close();

        } catch (Exception e) {
            System.out.println("Error updating data!");
        }
    }

    public static void deleteTaxpayer(Scanner sc) {
        try {
            Connection con = getConnection();

            System.out.print("Enter Taxpayer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            String query = "DELETE FROM taxpayers WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Record Deleted!");
            else
                System.out.println("❌ ID Not Found!");

            con.close();

        } catch (Exception e) {
            System.out.println("Error deleting data!");
        }
    }

    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        createTable();

        while (true) {
            System.out.println("\n===== MUNICIPAL TAX SYSTEM =====");
            System.out.println("1. Add Taxpayer");
            System.out.println("2. View Taxpayers");
            System.out.println("3. Update Payment");
            System.out.println("4. Delete Taxpayer");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addTaxpayer(sc);
                    break;
                case 2:
                    viewTaxpayers();
                    break;
                case 3:
                    updatePayment(sc);
                    break;
                case 4:
                    deleteTaxpayer(sc);
                    break;
                case 5:
                    System.out.println("✅ Exiting...");
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
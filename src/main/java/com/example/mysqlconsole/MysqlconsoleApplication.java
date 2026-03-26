package com.example.mysqlconsole;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.sql.*;
import java.util.Scanner;
@SpringBootApplication
public class MysqlconsoleApplication implements CommandLineRunner {

    static final String URL = "jdbc:mysql://localhost:3306/springboot";
    static final String USER = "root";
    static final String PASSWORD = "Mysql@123";

    public static void main(String[] args) {
        SpringApplication.run(MysqlconsoleApplication.class, args);
        System.out.println("🚀 MySQL Console App Started...");
    }

    @Override
    public void run(String... args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement st = con.createStatement();

            System.out.println("✅ Connected to Database!\n");

            while (true) {
                System.out.println("\n1.Insert  2.View  3.Update  4.Delete  5.Custom Query  6.Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1: // INSERT
                        System.out.print("Enter name: ");
                        String name = sc.next();

                        System.out.print("Enter age: ");
                        int age = sc.nextInt();

                        System.out.print("Enter salary: ");
                        double salary = sc.nextDouble();

                        PreparedStatement ps = con.prepareStatement(
                                "INSERT INTO student(name, age, salary) VALUES (?, ?, ?)"
                        );
                        ps.setString(1, name);
                        ps.setInt(2, age);
                        ps.setDouble(3, salary);
                        ps.executeUpdate();

                        System.out.println("✅ Inserted successfully");
                        break;

                    case 2: // VIEW
                        ResultSet rs = st.executeQuery("SELECT * FROM student");

                        System.out.println("\nID | Name | Age | Salary");
                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt("id") + " | " +
                                    rs.getString("name") + " | " +
                                    rs.getInt("age") + " | " +
                                    rs.getDouble("salary")
                            );
                        }
                        break;

                    case 3: // UPDATE
                        System.out.print("Enter ID to update: ");
                        int uid = sc.nextInt();

                        System.out.print("Enter new salary: ");
                        double newSalary = sc.nextDouble();

                        PreparedStatement ps2 = con.prepareStatement(
                                "UPDATE student SET salary=? WHERE id=?"
                        );
                        ps2.setDouble(1, newSalary);
                        ps2.setInt(2, uid);
                        ps2.executeUpdate();

                        System.out.println("✅ Updated successfully");
                        break;

                    case 4: // DELETE
                        System.out.print("Enter ID to delete: ");
                        int did = sc.nextInt();

                        PreparedStatement ps3 = con.prepareStatement(
                                "DELETE FROM student WHERE id=?"
                        );
                        ps3.setInt(1, did);
                        ps3.executeUpdate();

                        System.out.println("✅ Deleted successfully");
                        break;

                    case 5: // CUSTOM QUERY
                        sc.nextLine(); // clear buffer

                        System.out.println("Enter SQL Query:");
                        String query = sc.nextLine();

                        boolean isResult = st.execute(query);

                        if (isResult) {
                            ResultSet rs2 = st.getResultSet();
                            ResultSetMetaData md = rs2.getMetaData();
                            int cols = md.getColumnCount();

                            // print column names
                            for (int i = 1; i <= cols; i++) {
                                System.out.print(md.getColumnName(i) + "\t");
                            }
                            System.out.println();

                            // print rows
                            while (rs2.next()) {
                                for (int i = 1; i <= cols; i++) {
                                    System.out.print(rs2.getString(i) + "\t");
                                }
                                System.out.println();
                            }

                        } else {
                            int rows = st.getUpdateCount();
                            System.out.println(rows + " rows affected");
                        }
                        break;

                    case 6:
                        con.close();
                        System.out.println("👋 Exited");
                        return;

                    default:
                        System.out.println("❌ Invalid choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

// for run Clean Working Version (Your Requirement) is their any extentions in vs code.because if click run it shows errors like
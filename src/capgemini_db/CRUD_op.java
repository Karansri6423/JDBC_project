package capgemini_db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;



public class CRUD_op {

	static String url = "jdbc:mysql://localhost:3306/capgemini_db";
	static String username = "root";
	static String pass = "Karansri@6423";

	public Connection getConnection() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(url, username, pass);
	}

	public void insert(Scanner sc) {
		try (Connection con = getConnection()) {
			System.out.println("Enter the Employee id: ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter the Employee name: ");
			String name = sc.nextLine();

			System.out.println("Enter the Employee role: ");
			String role = sc.nextLine();

			PreparedStatement ps = con.prepareStatement("INSERT INTO Employee VALUES(?,?,?)");

			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, role);

			int rows = ps.executeUpdate();
			System.out.println(rows + " inserted successfully!!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updateName(Scanner sc) {
		try (Connection con = getConnection()) {
			System.out.println("Enter the id you want to change: ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter the updated name: ");
			String name = sc.nextLine();

			PreparedStatement ps = con.prepareStatement("UPDATE Employee SET E_name=? WHERE id=?");
			ps.setString(1, name);
			ps.setInt(2, id);

			int row = ps.executeUpdate();
			System.out.println(row + " UPDATED Successfully");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void upadateRole(Scanner sc) {
		try (Connection con = getConnection()) {
			System.out.println("Enter the id where you want to change: ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter the updated Role: ");
			String role = sc.nextLine();
			PreparedStatement ps = con.prepareStatement("UPDATE Employee SET E_role=? WHERE id=?");
			ps.setString(1, role);
			ps.setInt(2, id);

			int row = ps.executeUpdate();
			System.out.println(row + " UPDATED Successfully!!");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void deletd(Scanner sc) {
		try (Connection con = getConnection()) {
			System.out.println("Enter the id you want to delete: ");
			int id = sc.nextInt();

			PreparedStatement ps = con.prepareStatement("DELETE FROM Employee WHERE id=?");
			ps.setInt(1, id);

			int row = ps.executeUpdate();
			System.out.println(row + " DELETED successfull!!!");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}

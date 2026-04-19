package capgemini_db;

import java.util.Scanner;

public class application {

	public static void main(String[] args) {

		CRUD_op obj = new CRUD_op();
		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println("-----Menu-----");
			System.out.println("1. Insert");
			System.out.println("2. Update Name");
			System.out.println("3. Update Role");
			System.out.println("4. Delete");
			System.out.println("5. Exit");
			System.out.println("Enter your choice: ");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				obj.insert(sc);
				break;
			case 2:
				obj.updateName(sc);
				break;
			case 3:
				obj.upadateRole(sc);
				break;
			case 4:
				obj.deletd(sc);
				break;
			case 5:
				System.exit(0);
			}

		}

	}

}

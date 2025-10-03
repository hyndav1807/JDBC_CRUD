import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose operation:");
            System.out.println("1 - Add User");
            System.out.println("2 - View All Users");
            System.out.println("3 - Update User Email");
            System.out.println("4 - Delete User");
            System.out.println("5 - Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume leftover newline

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();

                    dao.addUser(name, email);
                    break;

                case 2:
                    System.out.println("All users:");
                    for (String user : dao.getAllUsers()) {
                        System.out.println(user);
                    }
                    break;

                case 3:
                    System.out.print("Enter user ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    System.out.print("Enter new email: ");
                    String newEmail = scanner.nextLine();

                    dao.updateUserEmail(updateId, newEmail);
                    break;

                case 4:
                    System.out.print("Enter user ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine(); // consume newline

                    dao.deleteUser(deleteId);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }
}

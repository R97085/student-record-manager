package Main;


import model.Student;
import service.StudentManager;
import Storage.FileStorage;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

   public class Mainclass {


    private static final String STORAGE_FILE = "students.csv";

    public static void main(String[] args) {

        FileStorage Storage = new FileStorage(STORAGE_FILE);
        StudentManager mgr = new StudentManager(Storage);
        Scanner sc = new Scanner(System.in);

        while (true) {
            showMenu();
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("ID: ");
                    String id = sc.nextLine().trim();

                    System.out.print("Name: ");
                    String name = sc.nextLine().trim();

                    System.out.print("Age: ");
                    int age = readInt(sc);

                    System.out.print("Email: ");
                    String email = sc.nextLine().trim();

                    Student s = new Student(id, name, age, email);

                    if (mgr.addStudent(s))
                        System.out.println("Student added.");
                    else
                        System.out.println("ID already exists.");

                    break;

                case "2":
                    System.out.print("ID to update: ");
                    String uid = sc.nextLine().trim();

                    Optional<Student> st = mgr.findById(uid);
                    if (!st.isPresent()) {
                        System.out.println("Not found.");
                        break;
                    }

                    Student existing = st.get();
                    System.out.println("Leave blank to keep value.");

                    System.out.print("New name (" + existing.getName() + "): ");
                    String nn = sc.nextLine().trim();
                    if (nn.isEmpty()) nn = null;

                    System.out.print("New age (" + existing.getAge() + "): ");
                    String na = sc.nextLine().trim();
                    Integer newAge = na.isEmpty() ? null : Integer.parseInt(na);

                    System.out.print("New email (" + existing.getEmail() + "): ");
                    String ne = sc.nextLine().trim();
                    if (ne.isEmpty()) ne = null;

                    if (mgr.updateStudent(uid, nn, newAge, ne))
                        System.out.println("Updated.");
                    else
                        System.out.println("Failed.");

                    break;

                case "3":
                    System.out.print("ID to delete: ");
                    String did = sc.nextLine().trim();

                    if (mgr.deleteStudent(did))
                        System.out.println("Deleted.");
                    else
                        System.out.println("Not found.");

                    break;

                case "4":
                    System.out.print("ID to find: ");
                    String fid = sc.nextLine().trim();

                    Optional<Student> found = mgr.findById(fid);
                    if (found.isPresent())
                        System.out.println(found.get());
                    else
                        System.out.println("Not found.");
                    break;

                case "5":
                    System.out.print("Name query: ");
                    String q = sc.nextLine().trim();

                    List<Student> results = mgr.searchByName(q);
                    if (results.isEmpty())
                        System.out.println("No matches.");
                    else
                        results.forEach(System.out::println);

                    break;

                case "6":
                    List<Student> all = mgr.listAll();
                    if (all.isEmpty())
                        System.out.println("No students.");
                    else
                        all.forEach(System.out::println);

                    break;

                case "0":
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("=== Student Management ===");
        System.out.println("1. Add student");
        System.out.println("2. Update student");
        System.out.println("3. Delete student");
        System.out.println("4. Find by ID");
        System.out.println("5. Search by name");
        System.out.println("6. List all");
        System.out.println("0. Exit");
    }

    private static int readInt(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Enter valid integer: ");
            }
        }
    }
}

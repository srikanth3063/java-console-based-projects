import java.io.*;
import java.util.*;

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return name + "," + phone;
    }
}

public class ContactManager {

    static final String FILE_NAME = "contacts.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Contact Management System =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Delete Contact");
            System.out.println("3. Search Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addContact(sc);
                    break;
                case 2:
                    deleteContact(sc);
                    break;
                case 3:
                    searchContact(sc);
                    break;
                case 4:
                    displayContacts();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Add contact
    static void addContact(Scanner sc) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter phone: ");
            String phone = sc.nextLine();

            fw.write(name + "," + phone + "\n");
            System.out.println("Contact added successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file!");
        }
    }

    // Display all contacts
    static void displayContacts() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n--- Contact List ---");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Name: " + data[0] + ", Phone: " + data[1]);
            }
        } catch (IOException e) {
            System.out.println("No contacts found!");
        }
    }

    // Search contact
    static void searchContact(Scanner sc) {
        System.out.print("Enter name to search: ");
        String searchName = sc.nextLine();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equalsIgnoreCase(searchName)) {
                    System.out.println("Found -> Name: " + data[0] + ", Phone: " + data[1]);
                    found = true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file!");
        }

        if (!found) {
            System.out.println("Contact not found!");
        }
    }

    // Delete contact
    static void deleteContact(Scanner sc) {
        System.out.print("Enter name to delete: ");
        String deleteName = sc.nextLine();

        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        boolean deleted = false;

        try (
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            FileWriter fw = new FileWriter(tempFile)
        ) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data[0].equalsIgnoreCase(deleteName)) {
                    deleted = true;
                    continue; // skip writing this contact
                }

                fw.write(line + "\n");
            }

        } catch (IOException e) {
            System.out.println("Error processing file!");
        }

        // Replace original file
        inputFile.delete();
        tempFile.renameTo(inputFile);

        if (deleted) {
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }
}

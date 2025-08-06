import java.io.*;
import java.util.*;

class Contact {
    String name;
    String phone;
    String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String toString() {
        return name + "," + phone + "," + email;
    }

    public static Contact fromString(String line) {
        String[] parts = line.split(",");
        return new Contact(parts[0], parts[1], parts[2]);
    }
}

public class task1 {
    static final String FILE_NAME = "contacts.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Contact> contacts = loadContacts();

        while (true) {
            System.out.println("\n--- Contact Manager ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    contacts.add(new Contact(name, phone, email));
                    saveContacts(contacts);
                    System.out.println("Contact added!");
                    break;

                case 2:
                    if (contacts.isEmpty()) {
                        System.out.println("No contacts found.");
                    } else {
                        for (int i = 0; i < contacts.size(); i++) {
                            Contact c = contacts.get(i);
                            System.out.println((i + 1) + ". " + c.name + " | " + c.phone + " | " + c.email);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter contact number to edit: ");
                    int editIndex = sc.nextInt() - 1;
                    sc.nextLine();
                    if (editIndex >= 0 && editIndex < contacts.size()) {
                        System.out.print("New Name: ");
                        contacts.get(editIndex).name = sc.nextLine();
                        System.out.print("New Phone: ");
                        contacts.get(editIndex).phone = sc.nextLine();
                        System.out.print("New Email: ");
                        contacts.get(editIndex).email = sc.nextLine();
                        saveContacts(contacts);
                        System.out.println("Contact updated!");
                    } else {
                        System.out.println("Invalid contact number.");
                    }
                    break;

                case 4:
                    System.out.print("Enter contact number to delete: ");
                    int delIndex = sc.nextInt() - 1;
                    sc.nextLine();
                    if (delIndex >= 0 && delIndex < contacts.size()) {
                        contacts.remove(delIndex);
                        saveContacts(contacts);
                        System.out.println("Contact deleted!");
                    } else {
                        System.out.println("Invalid contact number.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static List<Contact> loadContacts() {
        List<Contact> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Contact.fromString(line));
            }
        } catch (IOException e) {
        }
        return list;
    }

    static void saveContacts(List<Contact> contacts) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Contact c : contacts) {
                pw.println(c);
            }
        } catch (IOException e) {
            System.out.println("Error saving contacts.");
        }
    }
}

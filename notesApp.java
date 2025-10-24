import java.io.*;
import java.util.Scanner;

public class notesApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nNotes Manager");
            System.out.println("1. Create a new note");
            System.out.println("2. View a note");
            System.out.println("3. Append to a note");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    createNote(sc);
                    break;
                case 2:
                    readNote(sc);
                    break;
                case 3:
                    appendNote(sc);
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }


    public static void createNote(Scanner sc) {
        try {
            System.out.print("Enter file name (example: note.txt): ");
            String fileName = sc.nextLine();

            System.out.println("Enter your note content (end with a blank line):");
            StringBuilder content = new StringBuilder();
            String line;
            while (!(line = sc.nextLine()).isEmpty()) {
                content.append(line).append("\n");
            }

            try (FileWriter writer = new FileWriter(fileName)) {
                writer.write(content.toString());
                System.out.println("Note saved successfully in " + fileName);
            }

        } catch (IOException e) {
            System.out.println("An error occurred while writing the note.");
            e.printStackTrace();
        }
    }

    public static void readNote(Scanner sc) {
        try {
            System.out.print("Enter file name to read (example: note.txt): ");
            String fileName = sc.nextLine();

            try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
                System.out.println("\nNote Content");
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
                System.out.println("  ");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found! Please create the note first.");
        } catch (IOException e) {
            System.out.println("Error reading the file.");
            e.printStackTrace();
        }
    }

    public static void appendNote(Scanner sc) {
        try {
            System.out.print("Enter file name to append (example: note.txt): ");
            String fileName = sc.nextLine();

            System.out.println("Enter content to append (end with a blank line):");
            StringBuilder content = new StringBuilder();
            String line;
            while (!(line = sc.nextLine()).isEmpty()) {
                content.append(line).append("\n");
            }

            try (FileWriter writer = new FileWriter(fileName, true)) {
                writer.write(content.toString());
                System.out.println("Content appended successfully to " + fileName);
            }

        } catch (IOException e) {
            System.out.println("Error while appending to the file.");
            e.printStackTrace();
        }
    }
}

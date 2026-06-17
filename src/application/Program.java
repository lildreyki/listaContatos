package application;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Program {
    void main() throws IOException {
        Scanner sc = new Scanner(System.in);

        List<String> contacts = new ArrayList<>();

        IO.println("\n**********************");
        IO.println("**** CONTACT LIST ****");
        IO.println("**********************\n");
        IO.println("ADD CONTACT");
        IO.println("Enter (name + number)");
        IO.println("Example: Ian 21568479");
        IO.println("To end, enter: 'exit'\n");
        String list = "";
        do {
            list = sc.nextLine();
            if (!list.equals("exit")) {
                contacts.add(list);
            }
        } while (!list.equals("exit"));

        IO.println("\n*** UPDATED CONTACT LIST ***");
        IO.println("### TOTAL CONTACTS: " + contacts.size() + " ###");
        for (String l : contacts) {
            IO.println(l);
        }

        IO.println();
        IO.println("\nREMOVE CONTACT");
        IO.println("Enter (name + number)");
        IO.println("Example: Ian 21568479");
        IO.println("To end, enter: 'exit'\n");
        IO.println();
        list = "";
        do {
            list = sc.nextLine();
            if (!list.equals("exit")) {
                contacts.remove(list);
            }
        } while (!list.equals("exit"));
        IO.println("\n*** UPDATED CONTACT LIST ***");
        IO.println("### TOTAL CONTACTS: " + contacts.size() + " ###");
        for (String l : contacts) {
            IO.println(l);
        }

        File folder = new File("C:\\contacts");
        File archive = new File(folder, "list.txt");
        folder.mkdir();
        archive.createNewFile();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archive))) {
            for (String lt : contacts) {
                bw.write(lt);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

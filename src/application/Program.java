package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Program {
    void main() {
        Scanner sc = new Scanner(System.in);

        List<String> contacts = new ArrayList<>();

        IO.println("*************************");
        IO.println("*** LISTA DE CONTATOS ***");
        IO.println("*************************");
        IO.println("Digite: (nome + número)...");
        IO.println("para adicionar um contato");
        IO.println("Exemplo: Bill 01912345678");
        IO.println("Para sair, digite: 'sair'");
        IO.println();
        String list = "";
        do {
            list = sc.nextLine();
            if (!list.equals("sair")) {
                contacts.add(list);
            }
        } while (!list.equals("sair"));

        IO.println();
        IO.println("*** LISTA DE CONTATOS ATUALIZADA ***");
        IO.println("### TOTAL DE CONTATOS: " + contacts.size() + " ###");
        for (String l : contacts) {
            IO.println(l);
        }

        IO.println();
        IO.println("Digite: (nome + número)...");
        IO.println("para remover um contato");
        IO.println("Exemplo: Bill 01912345678");
        IO.println("Para sair, digite: 'sair'");
        IO.println();
        list = "";
        do {
            list = sc.nextLine();
            if (!list.equals("sair")) {
                contacts.remove(list);
            }
        } while (!list.equals("sair"));

        IO.println();
        IO.println("*** LISTA DE CONTATOS ATUALIZADA ***");
        IO.println("### TOTAL DE CONTATOS: " + contacts.size() + " ###");
        for (String l : contacts) {
            IO.println(l);
        }
    }
}

package Tp2_1.ClientPackage;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class Client {

        public static void main(String[] args) throws IOException {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connecté au serveur.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            Scanner scanner = new Scanner(System.in);
            String input;

            while (true) {
                System.out.print("Entrez une opération (ex: 12 + 5) ou 'exit' pour quitter : ");
                input = scanner.nextLine();

                if (input.equalsIgnoreCase("exit")) break;

                // Validation syntaxique côté client
                if (!input.matches("\\s*\\d+(\\.\\d+)?\\s*[+\\-*/]\\s*\\d+(\\.\\d+)?\\s*")) {
                    System.out.println("Erreur : syntaxe incorrecte. Format attendu : nombre opérateur nombre");
                    continue;
                }

                out.println(input); // envoie vers serveur
                String response = in.readLine();
                System.out.println("Réponse du serveur : " + response);
            }

            socket.close();
            scanner.close();
        }






}

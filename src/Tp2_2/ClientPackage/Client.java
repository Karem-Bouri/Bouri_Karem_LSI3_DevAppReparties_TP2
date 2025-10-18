package Tp2_2.ClientPackage;

import Tp2_2.Operation;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 5000;

        try (Socket socket = new Socket(host, port)) {
            Scanner scanner = new Scanner(System.in);


            System.out.print("Entrez le premier opérande : ");
            double op1 = scanner.nextDouble();

            System.out.print("Entrez l'opérateur (+, -, *, /) : ");
            char operator = scanner.next().charAt(0);

            System.out.print("Entrez le deuxième opérande : ");
            double op2 = scanner.nextDouble();


            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            Operation operation = new Operation(op1, operator, op2);
            oos.writeObject(operation);


            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            double result = (double) ois.readObject();
            System.out.println("Résultat : " + result);


            oos.close();
            ois.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


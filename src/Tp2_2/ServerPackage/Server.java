package Tp2_2.ServerPackage;

import Tp2_2.Operation;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveur en attente d'une connexion...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connecté.");


            ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
            Operation op = (Operation) ois.readObject();


            double result = 0;
            switch (op.getOperator()) {
                case '+':
                    result = op.getOperand1() + op.getOperand2();
                    break;
                case '-':
                    result = op.getOperand1() - op.getOperand2();
                    break;
                case '*':
                    result = op.getOperand1() * op.getOperand2();
                    break;
                case '/':
                    if (op.getOperand2() != 0)
                        result = op.getOperand1() / op.getOperand2();
                    else
                        throw new ArithmeticException("Division par zéro.");
                    break;
                default:
                    throw new IllegalArgumentException("Opérateur non valide.");
            }


            ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
            oos.writeObject(result);


            oos.close();
            ois.close();
            socket.close();
            System.out.println("Traitement terminé, serveur arrêté.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


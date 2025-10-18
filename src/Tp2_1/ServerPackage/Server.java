package Tp2_1.ServerPackage;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
        public static void main(String[] args) throws IOException {

                    ServerSocket serverSocket = new ServerSocket(5000);
                    System.out.println("Serveur en attente de connexion...");

                    Socket socket = serverSocket.accept();
                    System.out.println("Client connecté.");

                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                    String operation;
                    while ((operation = in.readLine()) != null) {
                        System.out.println("Opération reçue : " + operation);
                        String result = calculer(operation);
                        out.println(result);
                    }

                    socket.close();
                    serverSocket.close();
                }

                public static String calculer(String operation) {
                    try {
                        String[] tokens = operation.trim().split("\\s+");

                        if (tokens.length != 3) return "Erreur : format invalide (ex: 12 + 5)";

                        double op1 = Double.parseDouble(tokens[0]);
                        String operateur = tokens[1];
                        double op2 = Double.parseDouble(tokens[2]);
                        double resultat;

                        switch (operateur) {
                            case "+":
                                resultat = op1 + op2;
                                break;
                            case "-":
                                resultat = op1 - op2;
                                break;
                            case "*":
                                resultat = op1 * op2;
                                break;
                            case "/":
                                if (op2 == 0) return "Erreur : division par zéro";
                                resultat = op1 / op2;
                                break;
                            default:
                                return "Erreur : opérateur non supporté";
                        }

                        return "Résultat : " + resultat;
                    } catch (NumberFormatException e) {
                        return "Erreur : opérandes invalides";
                    }
                }





}

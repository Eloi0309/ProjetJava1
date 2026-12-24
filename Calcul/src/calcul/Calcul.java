/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calcul;

import java.util.Scanner;

/**
 *
 * @author eloic
 */
public class Calcul {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Ton nom ?");
        String nom = sc.nextLine();
        System.out.println("Ton age ?");
        int age = sc.nextInt();
        Joueur j = new Joueur(nom, age);
        j.multiplication();
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calcul;

import java.util.Scanner;

/**
 *
 * @author eloic
 */
public class Joueur {
    String nom;
    int age;

    Joueur(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }
    
    void multiplication (){
        int a = (int) (Math.random()*10)+1;
        int b = (int) (Math.random()*10)+1;
        System.out.println(nom + ", combien font " + a + " x " + b + " ?");
        int reponse = new Scanner(System.in).nextInt();
        if (reponse==a*b){
            System.out.println("Bravo !");
        }else {
            System.out.println("Faux, c'était " + (a*b));
        }
    }
}

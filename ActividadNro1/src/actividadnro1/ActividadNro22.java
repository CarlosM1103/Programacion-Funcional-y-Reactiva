/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadnro1;

import java.util.Scanner;

/**
 *
 * @author UTPL
 */
public class ActividadNro22 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una cadena: ");
        String texto = sc.nextLine();

        int cantidad = contarNoVocales(texto);
        System.out.println("Cantidad de caracteres que no son vocales: " + cantidad);
    }

    public static int contarNoVocales(String texto) {
      
        String sinVocales = texto.replaceAll("(?i)[aeiou]", "");
        return sinVocales.length();
    }
}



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
public class ActividadNro4 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una cadena: ");
        String texto = sc.nextLine();

        int cantidad = contarNoVocales(texto);
        System.out.println("Cantidad de digitos: " + cantidad);
    }

    public static int contarNoVocales(String texto) {
        texto = texto.toLowerCase(); 
        int contador = 0;

        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '0' || c == '1' || c == '2' || c == '3' || c == '4' || c == '5'
                    || c == '6' || c == '7' || c == '8' || c == '9') {
                contador++;
            }
        }
        return contador;
    }
}

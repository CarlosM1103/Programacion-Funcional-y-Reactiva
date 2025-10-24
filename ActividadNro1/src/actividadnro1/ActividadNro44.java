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
public class ActividadNro44 {
  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una cadena: ");
        String texto = sc.nextLine();

        int cantidad = contarDigitos(texto);
        System.out.println("Cantidad de dígitos: " + cantidad);
    }

    public static int contarDigitos(String texto) {
     
        String soloDigitos = texto.replaceAll("[^0-9]", "");
        return soloDigitos.length();
    }
}
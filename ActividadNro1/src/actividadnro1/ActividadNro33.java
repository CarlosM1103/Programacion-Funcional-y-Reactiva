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
public class ActividadNro33 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una cadena: ");
        String texto = sc.nextLine();

        String numeros = extraerNumeros(texto);
        System.out.println("Número obtenido: " + numeros);
    }

    public static String extraerNumeros(String texto) {
        return texto.replaceAll("[^0-9]", "");
    }
}

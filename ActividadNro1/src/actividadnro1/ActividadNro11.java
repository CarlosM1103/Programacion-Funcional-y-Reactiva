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
public class ActividadNro11 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero no negativo: ");
        int n = sc.nextInt();
        
        String binario = Integer.toBinaryString(n);
        System.out.println("Representación binaria: " + binario);
    }
}



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package actividadnro1;
 import java.util.Scanner;

/**
 *
 * @author UTPL
 */
public class ActividadNro1 {

    /**
     * @param args the command line arguments
     */
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número entero no negativo: ");
        int n = sc.nextInt();
        
        String binario = enteroABinario(n);
        System.out.println("Representación binaria: " + binario);
    }

    public static String enteroABinario(int n) {
        if (n == 0) return "0";
        
        String resultado = "";
        while (n > 0) {
            int residuo = n % 2;
            resultado = residuo + resultado;
            n = n / 2;
        }
        return resultado;
    }
}

    


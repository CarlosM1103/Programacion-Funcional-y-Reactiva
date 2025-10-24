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
public class ActividadNro66 {
  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un email: ");
        String email = sc.nextLine();

        boolean valido = email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
        System.out.println("¿Email válido?: " + valido);
    }
}


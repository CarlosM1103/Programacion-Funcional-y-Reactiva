/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadnro1;
import java.util.*;
/**
 *
 * @author UTPL
 */
public class ActividadNro77 {
    public static void main(String[] args) {
        List<Integer> numeros = Arrays.asList(1, 9, 2, 8, 3, 7);
        int maximo = numeros.stream().max(Integer::compare).orElseThrow();
        System.out.println("Máximo: " + maximo);
    }
}



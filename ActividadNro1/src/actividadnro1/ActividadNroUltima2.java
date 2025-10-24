/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package actividadnro1;
import java.util.*;
import java.util.stream.*;
/**
 *
 * @author UTPL
 */
public class ActividadNroUltima2 {
    public static void main(String[] args) {
        List<String> lista = Arrays.asList("B1", "A2", "C3", "D$", "#E");
        List<String> ordenada = lista.stream()
                .map(s -> s.replaceAll("[^A-Za-z]", ""))
                .filter(s -> !s.isEmpty())
                .sorted()
                .collect(Collectors.toList());
        System.out.println(ordenada);
    }
}





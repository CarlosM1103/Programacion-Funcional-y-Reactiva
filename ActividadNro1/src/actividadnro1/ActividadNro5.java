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
public class ActividadNro5 {
    
    public static void main(String[] args) {
        List<String> palabras = Arrays.asList("Hola", "Mundo", "Imperativo");
        String resultado = unirPalabras(palabras);
        System.out.println(resultado);
    }

    public static String unirPalabras(List<String> palabras) {
        String resultado = "";
        for (int i = 0; i < palabras.size(); i++) {
            resultado += palabras.get(i);
            if (i < palabras.size() - 1) {
                resultado += ", ";
            }
        }
        return resultado;
    }
}



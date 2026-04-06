package ediproyectos;

import java.util.Scanner;

/**
 * * Escribe un programa que solicite por teclado un nombre compuesto por dos
 * palabras separadas por un espacio. La cadena que se debe leer debe contener
 * un único espacio, ninguno más, y no puede ser ni el primer ni el último
 * carácter. El resto de caracteres deben ser letras minúsculas. Muestre por
 * pantalla cuál es el primer nombre y cuál el segundo.
 *
 * @author Natalia
 */
public class Actividad433Natalia2526 {

    public static void main(String[] args) {
            //clase scanner
        Scanner teclado = new Scanner(System.in);
        // variable de entrada
        String palabra;
        //variable auxiliar
        char letra;
        int espacio;
        boolean simbolo;
        int espacioMedio;
        //variable salida
        String nombre1, nombre2;
        //----------------------------------------------
        //          Declaración de variables 
        //----------------------------------------------
        do {
            espacio = 0;          // para reiniciar contador
            simbolo = false;   // devolvemos al booleano simbolo estado false
            System.out.println("Introduzca un nombre formado por dos palabras en minúscula separadas por un espacio:");
            palabra = teclado.nextLine().toLowerCase();     //convertimos todas la palabras en minusculas
            if (palabra.charAt(0) == ' ') {
                System.out.println("La primera letra no puede ser espacio");
            }
            if (palabra.charAt(palabra.length() - 1) == ' ') {
                System.out.println("La ultima letra no puede ser espacio");
            }
            // comprobamos todas las caracteres escritos. 
            for (int i = 1; i < palabra.length() - 1; i++) {
                letra = palabra.charAt(i);
                if (letra == ' ') {
                    espacio++;
                } else if (letra >= 'a' && letra <= 'z') {
                } else {
                    // si no es ni letra ni espacio 
                    simbolo = true;
                }
            }
            if (espacio > 1) {
                System.out.println("Entre dos nombres solo puede aparecer un espacio");
            }
            if (simbolo == true) {
                System.out.println("No se puede utilizar simbolos");
            }
        } while (palabra.charAt(0) == ' ' || (palabra.charAt(palabra.length() - 1) == ' ') || espacio != 1 || simbolo == true);

        // Comprobaremos cual son primer nombre y segundo ya que estan separados por un espacio
        espacioMedio = palabra.indexOf(' ');
        nombre1 = palabra.substring(0, espacioMedio);
        nombre2 = palabra.substring(espacioMedio + 1);
        System.out.println("El nombre introducido es: " + palabra);
        System.out.println("El 1 nombre introducido es: " + nombre1);
        System.out.println("El 2 nombre introducido es: " + nombre2);
        System.out.println("---------------------------------");

       
    }
    
}

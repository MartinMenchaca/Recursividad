/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Recursividad;

import java.util.Arrays;

/**
 *
 * @author martinmenchaca
 */
public class PruebaRecursividad {
    
    public static void main(String[] args) {
        // 1. Fibonacci
        System.out.println("Fibonacci de 5: " + Recursividad.fibonacci(5));
        System.out.println("Fibonacci de 40: " + Recursividad.fibonacci(40));

        // 2. MCD
        System.out.println("MCD de 45 y 75: " + Recursividad.mcd(45, 75));
        System.out.println("MCD de 47 y 91: " + Recursividad.mcd(47, 91));

        // 3. Contar ocurrencias
        Integer[] nums = {1, 2, 3, 3, 2, 3, 1};
        Character[] letras = {'A', 'B', 'C', 'B', 'A', 'B', 'D'};

        System.out.println("Ocurrencias de 3: " + Recursividad.count(nums, nums.length, 3));
        System.out.println("Ocurrencias de 1: " + Recursividad.count(nums, nums.length, 1));
        System.out.println("Ocurrencias de 'C': " + Recursividad.count(letras, letras.length, 'C'));
        System.out.println("Ocurrencias de 'E': " + Recursividad.count(letras, letras.length, 'E'));

        // 4. Invertir arreglos
        Integer[] arreglo1 = {1, 2, 3, 4, 5};
        Character[] arreglo2 = {'A', 'B', 'C', 'D'};

        Recursividad.reverse(arreglo1, 0, arreglo1.length - 1);
        Recursividad.reverse(arreglo2, 0, arreglo2.length - 1);

        System.out.println("Arreglo invertido (números): " + Arrays.toString(arreglo1));
        System.out.println("Arreglo invertido (letras): " + Arrays.toString(arreglo2));
    }
}

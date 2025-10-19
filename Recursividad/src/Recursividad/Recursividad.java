/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Recursividad;

/**
 *
 * @author martinmenchaca
 */
public class Recursividad {
    
    // 1. Fibonacci
    public static long fibonacci(int n) {
        if (n <= 1) {
            return n; 
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2); 
        }
    }

    // 2. Máximo Común Divisor (MCD)
    public static int mcd(int a, int b) {
        if (b == 0) {
            return a; 
        } else {
            return mcd(b, a % b); 
        }
    }

    // 3. Contar ocurrencias en un arreglo
    public static int count(Object datos[], int n, Object o) {
        if (n == 0) {
            return 0; 
        } else {
            int countActual = datos[n - 1].equals(o) ? 1 : 0;
            return countActual + count(datos, n - 1, o); 
        }
    }

    // 4. Invertir arreglo
    public static void reverse(Object datos[], int inicio, int fin) {
        if (inicio >= fin) {
            return; 
        } else {
            Object temp = datos[inicio];
            datos[inicio] = datos[fin];
            datos[fin] = temp;
            reverse(datos, inicio + 1, fin - 1); 
        }
    }
}
    


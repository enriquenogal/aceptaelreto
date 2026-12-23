package level20;

//TLE

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;

/**
 *
 * @author tarde
 */
public class Ejercicio852 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, c, ini, fin, suma;
        int[] a;
        do {
            n = sc.nextInt();
            if (n != 0) {
                a = new int[n];
                for (int i = 0; i < n; i++) {
                    a[i] = sc.nextInt();
                }
                c = sc.nextInt();
                for (int i = 0; i < c; i++) {
                    suma = 0;
                    ini = sc.nextInt();
                    fin = sc.nextInt();
                    for (int j = ini - 1; j <= fin - 1; j++) {
                        suma += a[j];
                    }
                    System.out.println(suma);
                }
                System.out.println("---");
            }
        } while (n != 0);
    }

}

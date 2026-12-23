package level20;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;

/**
 *
 * @author tarde
 */
public class Ejercicio852b {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, c, ini, fin, suma, tmp;
        int[] presumas;
        do {
            n = sc.nextInt();
            if (n != 0) {
                presumas = new int[n];
                for (int i = 0; i < n; i++) {
                    tmp = sc.nextInt();
                    if (i == 0) {
                        presumas[i] = tmp;
                    } else {
                        presumas[i] = tmp + presumas[i - 1];
                    }
                }
                c = sc.nextInt();
                for (int i = 0; i < c; i++) {
                    suma = 0;
                    ini = sc.nextInt() - 1;
                    fin = sc.nextInt() - 1;
                    if (ini != 0) {
                        suma = presumas[fin] - presumas[ini - 1];
                    } else {
                        suma = presumas[fin];
                    }
                    System.out.println(suma);
                }
                System.out.println("---");
            }
        } while (n != 0);
    }

}

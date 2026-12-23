package level21;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author tarde
 */
public class Ejercicio851 {

    static class Palabra implements Comparable<Palabra> {
        String s;
        public Palabra(String s) {
            this.s = s;
        }
        @Override
        public int compareTo(Palabra o) {
            String esta = darVuelta(this.s);
            String otra = darVuelta(o.s);
            return esta.compareTo(otra);
        }
        public String darVuelta(String s) {
            String salida = "";
            for (int i = 0; i < s.length(); i++) {
                salida = s.charAt(i) + salida;
            }
            return salida;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        Palabra[] a;
        do {
            n = sc.nextInt();
            if (n != 0) {
                a = new Palabra[n];
                for (int i = 0; i < n; i++) {
                    a[i] = new Palabra(sc.next());
                }
                Arrays.sort(a);
                for (int i = 0; i < n; i++) {
                    if (i < (n - 1)) {
                        System.out.print(a[i].s + " ");
                    } else {
                        System.out.println(a[i].s);
                    }
                }
            }
        } while (n != 0);
    }
}

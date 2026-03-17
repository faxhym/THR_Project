/*
 * Aryaeko Fathan Maryel
 * 2501082016
 */
package com.mycompany.aryaekofathanmaryel_thrproject;

/**
 *
 * @author LENOVO
 */
import java.util.Scanner;
public class soal4 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int angka;
        
        System.out.print("Masukkan bilangan genap : ");
        angka = in.nextInt();

        while (angka % 2 != 0) 
        {
            System.out.println("Bilangan yang dimasukkan ganjil, ulangi");
            System.out.print("Masukkan bilangan genap: ");
            angka = in.nextInt();
        }

        angka = angka + 1;

        System.out.println("Hasil = " + angka);
    }
}

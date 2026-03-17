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
public class soal1 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int total_halaman, bayar, x, uang_diterima, sisa_halaman, sisa_uang ;
        
        total_halaman=50;
        bayar=15000;
        
        System.out.print("Masukkan jumlah yang di print : ");
        x=in.nextInt();
        
        uang_diterima = x * bayar;
        sisa_halaman = total_halaman - x;
        sisa_uang = sisa_halaman * bayar;
        
        System.out.println("Uang yang diterima : "+uang_diterima);
        System.out.println("Uang yang masih bisa didapatkan : "+sisa_uang);
        
        
    }
}

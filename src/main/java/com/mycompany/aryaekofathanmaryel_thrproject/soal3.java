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
public class soal3 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int awal, akhir, jumlah, total;
        double rata;
        
        jumlah = 0;
        total = 0;
        rata = 0;
        
        System.out.print("Masukkan Awal : ");
        awal = in.nextInt();
        System.out.print("Masukkan Akhir : ");
        akhir = in.nextInt();
        System.out.println("Deret Bilangan : ");
        
        for(int i = awal; i <= akhir; i++) 
        { 
            if(i % 11 == 0 && i % 2 != 0) 
            {
                System.out.print(i + " ");
                total += i;
                jumlah++;
            }
        }
 
        if(jumlah != 0)
        {
            rata = (double) total / jumlah;
        }
        
        System.out.println();
        System.out.println("Jumlah deret = "+total);
        System.out.println("Rata-rata = "+rata);
    }
}

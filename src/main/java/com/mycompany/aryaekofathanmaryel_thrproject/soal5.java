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
public class soal5 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int awal, akhir;
        
        System.out.print("Masukkan nomor awal : ");
        awal = in.nextInt();
        
        System.out.print("Masukkan nomor akhir : ");
        akhir = in.nextInt();
        
        System.out.println("Misi yang dapat membuka portal :");
        
        for(int i = awal; i <= akhir; i++)
        {
            if(i % 3 == 0 && i % 4 == 0)
            {
                System.out.print(i + " ");
            }
        }
    }
}

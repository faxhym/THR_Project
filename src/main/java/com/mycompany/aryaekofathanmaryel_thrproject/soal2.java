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
public class soal2 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int harga,jumlah;
        char merek;
        double total,diskon,bayar;
        
        harga = 0;
        total = 0;
        diskon = 0;
        
        System.out.print("Masukkan merek susu : ");
        merek = in.next().charAt(0);
        
        System.out.print("Masukkan Jumlah : ");
        jumlah = in.nextInt();
        
        if (merek == 'X' || merek == 'x')
        {
            harga = 40000;
            total = harga * jumlah;
            
                if (jumlah >= 3)
                {
                    diskon = total * 0.10;
                }
        }
        else if (merek == 'Y' || merek == 'y')
        {
            harga = 50000;
            total = harga * jumlah;
            
                if (jumlah > 3)
                {
                    diskon = total * 0.12;
                }
        }
        else if (merek == 'Z' || merek == 'z')
        {
            harga = 60000;
            total = harga * jumlah;
            
                if (jumlah >= 2)
                {
                    diskon = (harga *(jumlah-1))*0.15;
                }
        }
        else
        {
            System.out.println("merek tidak ada");
            return;
        }
        
        bayar = total - diskon;
        
        System.out.println("Total Pembelian :Rp"+total);
        System.out.println("Diskon :Rp"+diskon);
        System.out.println("Total Pembayaran :Rp"+bayar);
    }
}

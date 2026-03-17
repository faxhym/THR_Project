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
public class soal7 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int jam, upah, total;
        
        System.out.print("Masukkan jam lembur : ");
        jam = in.nextInt();
        if(jam > 50)
        {
            jam = 50;
        }
        
        if(jam <= 20)
        {
            upah = 2000;
        }
        else
        {
            upah = 3000;
        }
        
        total = jam * upah;
        
        System.out.println("Total upah lembur = Rp"+total);
    }
}

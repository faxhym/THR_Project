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
public class soal6 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int umur, dekade;
        
        System.out.print("Masukkan umur PNP : ");
        umur = in.nextInt();
        
        if(umur %10 == 0)
        {
            dekade = umur/10;
            System.out.print("Dekade PNP ke : "+dekade);
        }
        else
        {
            System.out.print("Dies Natalis PNP ke : "+umur);
        }
    }
}

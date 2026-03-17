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
public class soal9 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int i,n,j,k;
        
        System.out.print("Input ukuran: ");
        n = in.nextInt();
        
        for(i = n; i >= 1; i--)
        {
            for(k = 1; k < i; k++)
            {
                System.out.print("  ");
            }
            
            for(j = i; j <= n; j++)
            {
                System.out.print(j + " ");
            }
            
            System.out.println();
        }
    }        
}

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
public class soal8 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int i, j;
        
        for(i = 1; i <= 5; i++)
        {
            for(j = 1; j <= 5; j++)
            {
                if(i == 1 || i == 5 || i == j)
                {
                    System.out.print("0 ");
                }
                else
                {
                    System.out.print("x ");
                }
            }
            System.out.println();
        }
    }
}

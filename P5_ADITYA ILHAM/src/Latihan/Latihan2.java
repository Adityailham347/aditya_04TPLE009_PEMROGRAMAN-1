/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("masukan nilai n: ");
        int n = input.nextInt();
        
        if (n >=80){
            System.out.println("proses P1 dijalankan.");
        }
        else if (n >= 70){
            System.out.println("proses p2 dijalankan.");
        }
        else{
            System.out.println("proses P5 dijalankan.");
        }
        System.out.print("masukan persentase kehadiran: ");
        int kehadiran = input.nextInt();
        int batasvalidasi= 75;
        
        if (kehadiran >= batasvalidasi){
            System.out.println("Output: A (status valid)");
        }
        else{
            System.out.println("Output: B (status tidak valid)");
            System.out.println("apakah ada nilai tambahan? (1 untuk ya, 0 untuk tidak): ");
            int tambahan = input.nextInt();
            
            if (tambahan ==1){
                System.out.println("Hasil akhir: Nilai D");
            }
            else{
                System.out.println("Hasil akhir: Nilai E");
            }
        }
        System.out.println("selesai (finish).");
    }
}

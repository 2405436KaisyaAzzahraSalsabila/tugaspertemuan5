/*
* Kaisya Azzahra Saslabila
* 2405436
* PILKOM 4A
* PBO PERT 5 NO 2
* Method di Java
 */

import java.util.Scanner;

public class tugaspert5_2 {
    static void myMethod(int batasAwal, int batasAkhir, int i, int jumlahDeret) {
        for (i = 2; i <= batasAkhir; i++) {
            if (i % 2 ==0) {
                System.out.print(i + " ");
            } 
        }
        jumlahDeret = ((batasAkhir - batasAwal) / 2) + 1;

        System.out.println(" ");
        System.out.println("Jumlah deret bilangan genap: " + jumlahDeret);
    }

    public static void main (String[] args) {
        Scanner input = new Scanner(System.in); 
        int batasAwal, batasAkhir;
        
        System.out.print("Masukkan batas awal: ");
        batasAwal = input.nextInt();    
        
        System.out.print("Masukkan batas akhir: ");
        batasAkhir = input.nextInt();
        
        int i = 2;  
        int jumlahDeret = 0;
        myMethod(batasAwal, batasAkhir, i, jumlahDeret);
    }
}

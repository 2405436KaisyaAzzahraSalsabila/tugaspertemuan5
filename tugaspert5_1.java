/*
* Kaisya Azzahra Saslabila
* 2405436
* PILKOM 4A
* PBO PERT 5 NO 1
* Method di Java
 */

import java.util.Scanner;
public class tugaspert5_1 {
    static void myMethod(String kalimat, int N) {
        for (int i = 1; i < N; i++) {
            System.out.println(kalimat);
        }
    } 

    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan banyak kalimat yang akan muncul (N):");
        int N = input.nextInt();

        myMethod("Saya senang belajar bahasa Java", N);
        
    }
}
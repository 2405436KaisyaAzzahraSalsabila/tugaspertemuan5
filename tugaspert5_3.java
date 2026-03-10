/*
* Kaisya Azzahra Saslabila
* 2405436
* PILKOM 4A
* PBO PERT 5 NO 3
* Method di Java
* pembagi bersama terbesar 
*/

import java.util.Scanner;
public class tugaspert5_3 {
    static void myMethod(int a, int b) {
        for (int i = 1; i <= Math.min(a, b); i++) {
            if (a % i == 0 && b % i == 0) {
                System.out.println("Pembagi bersama terbesar: " + i);
            }
        }
    }
        
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in); 
        int a,b;
        
        System.out.print("Masukkan angka a: ");
        a = input.nextInt();    
        
        System.out.print("Masukkan b: ");
        b = input.nextInt();
        
        myMethod(a, b);
    }    
    
}

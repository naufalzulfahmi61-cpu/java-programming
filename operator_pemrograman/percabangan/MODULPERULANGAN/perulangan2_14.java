package percabangan.MODULPERULANGAN;

import java.util.Scanner;

public class perulangan2_14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Tinggi pirmida: ");
        int tinggi = input.nextInt();

        System.out.println("Output: ");
        for (int i = tinggi; i >= 1; i--){
            for (int j = i; j <= tinggi - 1; j++) {
                System.out.println(" ");
            }
            for (int k = 1; k <= (i * 2) - 1; k++) {
                System.out.println("*");
            }
            System.out.println();

            
        }
    }
    
}

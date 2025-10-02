package percabangan.MODULPERULANGAN;

import java.util.Scanner;

public class perulangan_12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu = 0;
        do {
            System.out.println("-----------------------------------");
            System.out.println("Menu: \n1. penjumlahan\n2. pengurangan\n3. keluar");
            System.out.println("Masukan menu pilihan anda: ");
            menu = input.nextInt();
            switch (menu) {
                case 1:
                    System.out.println("Anda memilih menu penjumlahan ");
                    break;
                case 2:
                   System.out.println("Anda memilih menu PENGURANGAN");
                   break;
                case 3:
                    System.out.println("Progam berhenti!");
                    break;
                    
            }
            System.out.println("\n");
        }while (menu != 3 );
    }
    
}

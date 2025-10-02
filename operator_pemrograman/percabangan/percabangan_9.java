package percabangan;
import java.util.Scanner;

public class percabangan_9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angka1 = 0;
        int angka2 = 0;

        System.out.println("Pilihan menu");
        System.out.println("1 penentuan Angka Terbesar");
        System.out.println("2 penentuan Angka Ganjil dan Genap ");
        System.out.println("Masukan pilihan Anda ");
        int pilihanmenu = input.nextInt();

        switch (pilihanmenu) {//struktur percabangan yang digunakan untuk memilih satu blok kode dari beberapa pilihan berdasarkan nilai suatu variabel/ekspresi.
            case 1:
                System.out.println("Inputkan Angka pertama: ");
                angka1 = input.nextInt();

                System.out.println("Inputkan Angka kedua: ");
                angka2 = input.nextInt();

                if (angka1 > angka2) {
                     System.out.println("Angka pertama: " + angka1 + "lebih besar dari angka kedua: " + angka2);
                }else{
                     System.out.println("Angka pertama: " + angka2 + "lebih besar dari angka pertama: " + angka1);
                }
                break;
            case 2:
                System.out.println("Inputkan angka pertama: ");
                angka1 = input.nextInt();

                System.out.println("Inputkan Angka pertama: ");
                angka2 = input.nextInt();

                if (angka1 % 2 == 0) {
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP");
                }else{
                    System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL");
                }

                if (angka1 % 2 == 0) {
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP");
                }else{
                    System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL");

                }
                break;
            default:
                System.out.println("Pilihan anda tidak tersedia");



        }
    }
    
}

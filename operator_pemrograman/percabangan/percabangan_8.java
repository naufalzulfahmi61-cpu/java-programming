package percabangan; // mendeklarasikan bahwa file ini berada di dalam package 'percabangan'
import java.util.Scanner; // mengimpor class Scanner untuk membaca input dari keyboard

public class percabangan_8 { // mendefinisikan kelas utama bernama percabangan_8
    public static void main(String[] args) { // metode utama, titik awal eksekusi program
        Scanner input = new Scanner(System.in); // membuat objek Scanner untuk membaca data dari keyboard

        System.out.println("Inputkan Angka pertama: "); // menampilkan teks ke layar
        int angka1 = input.nextInt(); // membaca input user (integer) lalu menyimpannya ke variabel angka1

        System.out.println("Inputkan Angka kedua: "); // menampilkan teks ke layar
        int angka2 = input.nextInt(); // membaca input user (integer) lalu menyimpannya ke variabel angka2

        if (angka1 % 2 == 0) { // jika sisa pembagian angka1 dengan 2 == 0
            System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GENAP"); 
            // berarti angka1 genap
        } else { // jika kondisi di atas salah
            System.out.println("Angka pertama: " + angka1 + " adalah BILANGAN GANJIL"); 
            // berarti angka1 ganjil
        }

        if (angka2 % 2 == 0) { // jika sisa pembagian angka2 dengan 2 == 0
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GENAP"); 
            // berarti angka2 genap
        } else { // jika kondisi di atas salah
            System.out.println("Angka kedua: " + angka2 + " adalah BILANGAN GANJIL"); 
            // berarti angka2 ganjil


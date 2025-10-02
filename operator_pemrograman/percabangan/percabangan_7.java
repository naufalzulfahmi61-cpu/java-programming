package percabangan; // mendeklarasikan bahwa file ini berada di dalam package 'percabangan'
import java.util.Scanner; // mengimpor class Scanner untuk membaca input dari keyboard

public class percabangan_7 { // mendefinisikan kelas utama bernama percabangan_7
    public static void main(String[] args) { // metode utama, titik awal eksekusi program
        Scanner input = new Scanner(System.in); // membuat objek Scanner untuk membaca data dari keyboard

        System.out.println("Inputkan Angka pertama:"); // menampilkan teks ke layar
        int angka1 = input.nextInt(); // membaca input user (integer) lalu menyimpannya ke variabel angka1

        System.out.println("Inputkan angka kedua: "); // menampilkan teks ke layar
        int angka2 = input.nextInt(); // membaca input user (integer) lalu menyimpannya ke variabel angka2
        
        if (angka1 > angka2) { // jika angka1 lebih besar dari angka2
            System.out.println("Angka pertama: " + angka1 + " lebih besar dari angka kedua: " + angka2);
            // tampilkan pesan bahwa angka pertama lebih besar
        } else { // jika kondisi angka1 > angka2 salah (berarti angka2 >= angka1)
            System.out.println("Angka kedua: " + angka2 + " lebih besar dari angka pertama: " + angka1);
            // tampilkan pesan bahwa angka kedua lebih besar
        }
    }
}


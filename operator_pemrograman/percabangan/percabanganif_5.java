package percabangan; // mendeklarasikan bahwa file ini berada di dalam package 'percabangan'
import java.util.Scanner; // mengimpor class Scanner untuk membaca input dari keyboard

public class percabanganif_5 { // mendefinisikan kelas utama bernama percabanganif_5
    public static void main(String[] args ) { // metode utama, titik awal eksekusi program
        Scanner input = new Scanner(System.in); // membuat objek 'input' untuk membaca data dari keyboard

        System.out.println("Inputkan angka hari: "); // menampilkan teks ke layar
        int angkahari = input.nextInt(); // membaca input angka dari user dan menyimpannya ke variabel 'angkahari'

        switch (angkahari) { // percabangan switch untuk memilih hari berdasarkan angka yang diinput
            case 1: // menyediakan cabang pilihan jika angkahari == 1
                System.out.println("Hari Minggu"); // tampilkan hari Minggu
                // tidak ada 'break', jadi akan lanjut ke case berikutnya (*fall-through*)
            case 2: // jika angkahari == 2
                System.out.println("Hari senin");
            case 3: // jika angkahari == 3
                System.out.println("Hari selasa");
            case 4: // jika angkahari == 4
                System.out.println("Hari rabu");
            case 5: // jika angkahari == 5
                System.out.println("Hari kamis");
            case 6: // jika angkahari == 6
                System.out.println("Hari jum at");
            case 7: // jika angkahari == 7
                System.out.println("Hari sabtu");
                break; // menghentikan eksekusi switch setelah case 7 dijalankan
            default: // jika angkahari bukan 1-7
                 System.out.println("Angka yang anda inputkan tidak tersedia");
        }
    }
}

package percabangan; //kumpulan perintah atau struktur logika yang digunakan untuk mengatur alur progam berdasarkan kondisi tertentu.
import java.util.Scanner; //perkuintah dalam java untuk mengimpor kelas scanner dari package.

public class percabanganif_1 { //deklarasi sebuah class dalam bahasa pemrogaman java
    public static void main(String[] args ) { //menthod utama dalam progam java
        Scanner input = new Scanner(System.in); //kode java untuk membuat objek scanner yang berfungsi membaca input dari keyboard
        int belanja; //untuk menyediakan tempat(wadah) menyimpan data berupa angka bulat yang berkaitan dengan variabel belanja.

        System.out.println("Inputkan total belanja Anda");//perintah di java yang digunakan untuk menampilkan teks atau nilai ke layar (console) sekaligius pindah baris
        belanja = input.nextInt();//kode java berfungsi umtuk membaca input angka bulat(integer) dari keyboard lalu menyimpanya ke dalam variabel belanja

        if(belanja >= 500000) {//percabangan if dalam java yang dipakai untuk mengecek suatu kondisi
            System.out.println("Selamat! Anda mendapatkan gantungan kunci");
        }
    }
    
}

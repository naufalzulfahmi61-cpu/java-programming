package percabangan;//kumpulan perintah atau struktur logika yang digunakan untuk mengatur alur progam berdasarkan kondisi tertentu.
import java.util.Scanner;//perkuintah dalam java untuk mengimpor kelas scanner dari package.


public class percabanganif_2 {//deklarasi sebuah class dalam bahasa pemrogaman java
    public static void main(String[] args) {//menthod utama dalam progam java
        Scanner input = new Scanner(System.in);//kode java untuk membuat objek scanner yang berfungsi membaca input dari keyboard
        int belanja;//untuk menyediakan tempat(wadah)

        System.out.println("Inputkan total belanja Anda");//perintah di java yang digunakan untuk menampilkan teks atau nilai ke layar
        belanja = input.nextInt();//kode java berfungsi umtuk membaca input angka bulat(integer)

        if(belanja >= 500000) {//percabangan if dalam java yang dipakai untuk mengecek suatu kondisi
            System.out.println("selamat! Anda ,menadaptkan hadiah gantungan kunci");
        } else {//memberikan alternatif perintah ketika kondisi if tidak terpenuhi(false)
            int selisihbelanja =  500000 - belanja;//menghitung selisih uang belanja uang belanja dengan batas 50.000
            System.out.println("Belanja anda kurang dari Rp. 500.000");
            System.out.println("Silahkan tambah lasi Belanjanya senilai Rp." + selisihbelanja);
            System.out.println("Agar bisa Mendapatkan bonus gantungan kunci");

        




        }     
    }
    
}

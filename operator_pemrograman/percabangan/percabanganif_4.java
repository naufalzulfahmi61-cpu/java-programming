package percabangan; // kumpulan perintah/struktur logika untuk mengatur alur program berdasarkan kondisi tertentu

import java.io.*; // mengimpor seluruh kelas yang ada di dalam package java.io (misalnya BufferedReader, InputStreamReader, dll)

public class percabanganif_4 { // mendefinisikan kelas utama bernama percabanganif_4
    public static void main(String [] args) throws IOException { // metode utama tempat program mulai berjalan, ditambahkan throws IOException agar bisa menangani input/output

        BufferedReader input = new BufferedReader(new InputStreamReader(System.in)); // membuat objek input untuk membaca teks dari keyboard

        System.out.println("Merknya apa: "); // menampilkan teks "Merknya apa:" ke layar
        String merk = input.readLine(); // membaca input user (string) lalu menyimpannya ke variabel merk
        
        int ukuran = 0; // deklarasi variabel ukuran dengan nilai awal 0
        int harga = 0;  // deklarasi variabel harga dengan nilai awal 0

        if (merk.equals("ABC")) { // jika merk yang diinput user adalah "ABC"
            System.out.println("Ukuran apa: "); // tampilkan pertanyaan ukuran
            ukuran = Integer.parseInt(input.readLine()); // membaca input ukuran (string) lalu mengubahnya menjadi integer

            if (ukuran >= 26 && ukuran <= 30) { // jika ukuran antara 26-30
                harga = 180000; // harga sepatu = 180000
            } else if (ukuran >= 31 && ukuran <= 34) { // jika ukuran antara 31-34
                harga = 180000; // harga sepatu tetap 180000
            }

            System.out.println("Merk: " + merk); // tampilkan merk yang dipilih
            System.out.println("Ukuran: " + ukuran); // tampilkan ukuran yang dipilih
            System.out.println("Harga: Rp. " + harga); // tampilkan harga sesuai kondisi di atas

        } else if (merk.equals("DEF")) { // jika merk yang diinput user adalah "DEF"
            System.out.println("Ukuran apa: "); // tampilkan pertanyaan ukuran
            ukuran = Integer.parseInt(input.readLine()); // membaca input ukuran dan mengubahnya menjadi integer

            if (ukuran >= 26 && ukuran <= 30) { // jika ukuran antara 26-30
                harga = 210000; // harga sepatu = 210000
            } else if (ukuran >= 31 && ukuran <= 30) { // ❌ kondisi ini keliru (31 <= 30 tidak pernah benar)
                harga = 220000; // harusnya mungkin (ukuran >= 31 && ukuran <= 34)
            }

            System.out.println("Merk: " + merk); // tampilkan merk yang dipilih
            System.out.println("Ukuran: " + ukuran); // tampilkan ukuran yang dipilih
            System.out.println("Harga: " + harga); // tampilkan harga sesuai kondisi di atas

        } else { // jika merk bukan "ABC" atau "DEF"
            System.out.println("Maaf, tidak ada merk yang anda inputkan"); // tampilkan pesan error
        }
    }
}

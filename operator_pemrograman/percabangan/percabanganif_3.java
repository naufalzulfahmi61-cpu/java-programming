package percabangan;//kumpulan perintah atau struktur logika yang digunakan untuk mengatur alur progam berdasarkan kondisi tertentu.
import java.util.Scanner;;//perkuintah dalam java untuk mengimpor kelas scanner dari package.

public class percabanganif_3 {
    public static void main (String[] args ) {
        Scanner input = new Scanner(System.in);

        System.out.println("Inputkan score angka: ");
        int score =  input.nextInt();//mendeklarasikan sebuah variabel bernama score dengan tipedata int 
        String nilaihuruf;//mendeklarikan variabel bernama nilaihuruf dengan tipe data string

        if (score >= 80 && score <= 100) {// membuat percabangan pengambilan berdasarkan nilai dari variabel score
            nilaihuruf = "A";
        } else if (score >= 71 && score <= 80) {//menambahkan kondisi percabangan lain
            nilaihuruf = "B";
        }else if (score >= 51 && score <= 70) {//menambahkan kondisi percabangan lain
            nilaihuruf = "C";
        }else if (score >= 21 && score <= 50) {//menambahkan kondisi percabangan lain
            nilaihuruf = "D";
        }else {
            nilaihuruf = "E";
        }

        System.out.println("Nilainya adlah " + nilaihuruf);
   
    
    }
    }
    

    


package JavaFundaMental.operator_pemrograman;
//Dengan package, kode jadi lebih rapi, terstruktur, dan mudah dicari.
import java.io.*;

public class operatorAritmatika_2 {
    //untuk mendeklarasikan sebuah kelas
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Inputkan nilai a: ");
        int a = Integer.parseInt(input.readLine());

        System.out.print("Inputkan nilai b: ");
        int b = Integer.parseInt(input.readLine());

        System.out.print("Inputkan nilai c: ");
        int c = Integer.parseInt(input.readLine());

        int hasil = a + b * c; 
        //Sesuai aturan matematika (operator precedence), perkalian dilakukan lebih dulu.

        System.out.println("\nMaka Hasil perhitungan = " + hasil);
        //Menampilkan hasil akhir ke layar



    }
    
}

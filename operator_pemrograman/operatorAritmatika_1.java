package JavaFundaMental.operator_pemrograman;
//Dengan package, kode jadi lebih rapi, terstruktur, dan mudah dicari.
import java.util.Scanner;
//adalah package (kumpulan class) yang disediakan oleh Java.

public class operatorAritmatika_1 {
    //untuk mendeklarasikan sebuah kelas
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Inputkan alas: ");
        int alas = input.nextInt();
        
        System.out.print("Inputkan tinggi: ");
        int tinggi = input.nextInt();

        double luasSegitiga = 0.5 * (alas * tinggi);
        System.out.println("\nMaKa Luas Segitiga = " + luasSegitiga);
        //MaKa Luas Segitiga = " lalu menambahkan nilai dari variabel luasSegitiga di belakangnya.



    }
    
}

package JavaFundaMental.operator_pemrograman;
//Dengan package, kode jadi lebih rapi, terstruktur, dan mudah dicari.
public class operatorAritmatika {
//untuk mendeklarasikan sebuah kelas
    public static void main(String[] args ) { 
        // biar progam java bisa jalan

        int angka1 = 10; 
        int angka2 = 5;
        int hasil;
        //angka1 dan angka2 → menyimpan nilai awal yang bisa dipakai untuk operasi matematika.

        // penjumlahan
        hasil = angka1 + angka2;
        System.out.println("Hasil penjualan = " + hasil);
        //hanya catatan untuk programmer. Tidak akan dijalankan oleh program.

        // penguranagan 
        hasil = angka1 - angka2;
        System.out.println("Hasil pengurangan = " + hasil);
        //hanya penjelasan untuk programmer (tidak dieksekusi).

        //perkalian
        hasil = angka1 / angka2;
        System.out.println("Hasil perkalian = " + hasil);
        //seharusnya ditulis sesuai operasi yang dilakukan.

        // pembagian 
        hasil = angka1 / angka2;
        System.out.println("Hasil pembagian = " + hasil);
        //hanya penjelasan untuk programmer. Tidak akan dijalankan.

        //Modulus
        hasil = angka1 % angka2;
        System.out.println("Hasil modulus = " + hasil);
        //hanya catatan bagi programmer.

        

    }
    
}

import java.util.Scanner;

public class tugas_01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("inputkan nama lengkap: ");
        String nama = input.nextLine();

        System.out.print("inputkan Usia: ");
        int usia = input.nextInt();

        System.out.print("inputkan kota asal: ");
        String kotaasal = input.next();

        System.out.print("inputkan tinggi: ");
        double tinggi = input.nextDouble();

        System.out.println("======Output======");
        System.out.println("Nama Lengkap: " + nama);
        System.out.println("Usia: " + usia);
        System.out.println("kota Asal: " + kotaasal);
        System.out.println("Tinggi Badan: " + tinggi);


    }
}

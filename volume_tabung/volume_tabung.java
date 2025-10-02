import java.util.Scanner;


public class volume_tabung {
    public static void main(String[] args ) {
        Scanner input = new Scanner (System.in);

        System.out.print("Inputkan Jarijari ");
        Double Jarijari = input.nextDouble();

        System.out.print("Inputkan tinggi tabung ");
        Double tinggi = input.nextDouble();

        Double Volumetabung = 2 * 3.14 * Jarijari * Jarijari * tinggi;
        System.out.print("\nMaka Volume tabung = " + Volumetabung);

    

    





    

    }
    

}
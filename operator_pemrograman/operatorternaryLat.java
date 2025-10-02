import java.util.Scanner;
public class operatorternaryLat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Jawab pertanyaan dengan memasukan(ya) atau (tidak) ");
        System.out.println("Apakah nilai akademik kamu lebih dari 70? ");
        String a = input.next();
        System.out.println("Apakah ketidakhadiran kamu selama 1 semester kurang dari 10?");
        String b = input.next();

        String hasil;

        //contoh operator ternary
        hasil = a.equals("ya") && b.equals("ya") ? "selamat kamu naik kelas"... :)" : "semangat belajar lagi";
        
    }

    
}

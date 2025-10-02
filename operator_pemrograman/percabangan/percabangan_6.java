package percabangan; // mendeklarasikan bahwa file ini berada di dalam package 'percabangan'
import javax.sound.sampled.SourceDataLine; // (sebenarnya tidak dipakai di program ini, jadi bisa dihapus)
import javax.swing.JOptionPane; // mengimpor JOptionPane untuk menampilkan dialog input GUI

public class percabangan_6 { // mendefinisikan kelas utama bernama percabangan_6
    public static void main(String[] args ) { // metode utama, titik awal eksekusi program
        String platnomor = JOptionPane.showInputDialog("Inputkan kode nomor kendaraan"); 
        // menampilkan dialog input, lalu menyimpan teks yang diketik user ke variabel 'platnomor'

        switch (platnomor) { // percabangan switch berdasarkan input 'platnomor'
         case "P": // jika user mengetik "P"
            System.out.println("Jember, Banyuwangi, Bondowoso, Situbondo"); // tampilkan daftar kota dengan kode P
            break; // menghentikan eksekusi switch agar tidak lanjut ke case berikutnya

        case "N": // jika user mengetik "N"
            System.out.println("Lumajang, Probolinggo, Pasuruan, Malang"); 
            break;

        case "L": // jika user mengetik "L"
            System.out.println("Surabaya"); 
            break;

        default: // jika input tidak sama dengan "P", "N", atau "L"
            System.out.println("Yang anda inputkan tidak tersedia dalam"); 
        }
    }
}


import javax.swing.JOptionPane;

public class seleksisiswa_1{
    public static void main(String[] args) {
        // Input nilai rapor
        String nilaiInput = JOptionPane.showInputDialog("Masukkan nilai rapor:");
        int nilai = Integer.parseInt(nilaiInput);

        // Input umur
        String umurInput = JOptionPane.showInputDialog("Masukkan umur:");
        int umur = Integer.parseInt(umurInput);

        // Seleksi berdasarkan aturan
        boolean lulus = (nilai >= 78) && (umur >= 15);

        // Output hasil seleksi
        JOptionPane.showMessageDialog(null, "Hasil seleksi: " + lulus);
    }
}

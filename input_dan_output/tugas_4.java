import javax.swing.JOptionPane;

public class tugas_4 {
    public static void main(String[] args) {
        String nama = JOptionPane.showInputDialog("inputkan nama lengkap");
        String nis = JOptionPane.showInputDialog("inputkan NIS");
        int umur = Integer.parseInt(JOptionPane.showInputDialog("inputkan umur"));

        // menampilkan output
        System.out.println("=======Output========");
        System.out.println("nama lengkap:" + nama);
        System.out.println("NIS:" + nis);
        System.out.println("umur: " + umur);
    }
}
package method1;
import javax.swing.JOptionPane;
public class Method1 {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Menghitung Luas Persegi Panjang");
        double panjang = Double.parseDouble(
                JOptionPane.showInputDialog("Masukkan Ukuran Panjang: ")
        );
        double lebar = Double.parseDouble(
                JOptionPane.showInputDialog("Masukkan Ukuran Lebar: ")
        );
        Method1 A = new Method1();
        double luas = A.luasPP(panjang, lebar);
        JOptionPane.showMessageDialog(
                null,
                "Luasnya adalah: " + luas,
                "Luas Persegi Panjang",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
    double luasPP(double panjang, double lebar) {
        double luas = panjang * lebar;
        return luas;
    }   
}

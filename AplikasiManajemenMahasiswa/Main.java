import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MahasiswaManager manager = new MahasiswaManager();
            MahasiswaGUI gui = new MahasiswaGUI(manager);
            gui.setVisible(true);
        });
    }
}

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        Database.createTable();

        SwingUtilities.invokeLater(() -> {
            new CarInventoryGUI();
        });
    }
}

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class PawPal {
    private JPanel mainPanel;
    private JLabel naslov;
    private JTextField imeField;
    private JLabel ime;
    private JTextField dobField;
    private JTextField pasminaField;
    private JLabel dob;
    private JLabel pasmina;
    private JComboBox statusCombo;
    private JLabel status;
    private JComboBox velicinaCombo;
    private JLabel velicina;
    private JButton udomiButton;
    private JButton brisanjeButton;
    private JButton azuriranjeButton;
    private JButton upisButton;
    private JButton exportButton;
    private JTable psiTable;

    private PasDAO pasDAO;

    public PawPal(PasDAO pasDAO) {
        this.pasDAO = pasDAO;

        ucitajPseUTabelu();
    }

    private void ucitajPseUTabelu() {
        ArrayList<Pas> lista = pasDAO.getSviPsi();

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Status");
        model.addColumn("Velicina");

        for (Pas p : lista) {

            model.addRow(new Object[]{

                    p.getIme(),
                    p.getDob(),
                    p.getPasmina(),
                    p.getStatus(),
                    p.getVelicina()
            });
        }
        psiTable.setModel(model);
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }

}

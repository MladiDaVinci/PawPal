import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.io.FileWriter;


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
    private ArrayList<Pas> lista;


    public PawPal(PasDAO pasDAO) {
        this.pasDAO = pasDAO;

        ucitajPseUTabelu();

        //Upis psa
        upisButton.addActionListener(e -> {
            try {
                String ime = imeField.getText();
                int dob = Integer.parseInt(dobField.getText());
                //Provjera negativne dobi
                if(dob < 0){
                    JOptionPane.showMessageDialog(null,
                            "Dob psa ne može biti negativna.");
                    return;
                }
                String pasmina = pasminaField.getText();
                String status = (String) statusCombo.getSelectedItem();
                String velicina = (String) velicinaCombo.getSelectedItem();
                //Provjera da li su ime i pasmina upisani
                if(ime.isEmpty() || pasmina.isEmpty()){
                    JOptionPane.showMessageDialog(null,
                            "Ime i pasmina ne mogu biti prazni.");
                        return;
                }
                Pas pas = new Pas(ime, dob, pasmina, status, velicina);

                pasDAO.dodavanjePsa(pas);

                ucitajPseUTabelu();

                imeField.setText("");
                dobField.setText("");
                pasminaField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Dob mora biti broj.");
            }
        });

        //Izbor psa iz tabele
        psiTable.getSelectionModel().addListSelectionListener(e -> {
            int red = psiTable.getSelectedRow();

            if(red != -1){
                Pas pas = lista.get(red);

                imeField.setText(pas.getIme());
                dobField.setText(String.valueOf(pas.getDob()));
                pasminaField.setText(pas.getPasmina());
                statusCombo.setSelectedItem(pas.getStatus());
                velicinaCombo.setSelectedItem(pas.getVelicina());
            }
        });

        //Azuriranje psa
        azuriranjeButton.addActionListener(e -> {
            int red = psiTable.getSelectedRow();

            if(red == -1){
                JOptionPane.showMessageDialog(null,
                        "Odaberite psa iz tabele.");
                return;
            }
        try{
            Pas pas = lista.get(red);

            String ime = imeField.getText();
            int dob = Integer.parseInt(dobField.getText());
            if(dob < 0){
                JOptionPane.showMessageDialog(null,
                        "Dob psa ne može biti negativna.");
                return;
            }
            String pasmina = pasminaField.getText();
            String status = (String) statusCombo.getSelectedItem();
            String velicina = (String) velicinaCombo.getSelectedItem();

            if(ime.isEmpty() || pasmina.isEmpty()){
                JOptionPane.showMessageDialog(null,
                        "Ime i pasmina ne mogu biti prazn.");
                return;
            }

            pasDAO.azuriranjePsa(pas.getId().toString(),
                    ime, dob, pasmina, status, velicina);

            ucitajPseUTabelu();
        } catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(null,
                    "Dob mora biti broj.");
        }
        });

        //Brisanje psa
        brisanjeButton.addActionListener(e -> {
            int red =  psiTable.getSelectedRow();

            if(red == -1){
                JOptionPane.showMessageDialog(null,
                        "Odaberite psa iz tabele.");
                return;
            }

            int potvrda = JOptionPane.showConfirmDialog(null,
                    "Jeste li sigurni da želite obrisati ovaj karton?",
                    "Potvrda brisanja", JOptionPane.YES_NO_OPTION);

            if(potvrda == JOptionPane.YES_OPTION){
                Pas pas = lista.get(red);

                pasDAO.brisanjePsa(pas.getId().toString());

                ucitajPseUTabelu();

                imeField.setText("");
                dobField.setText("");
                pasminaField.setText("");
            }
        });

        //Udomljavanje psa
        udomiButton.addActionListener(e -> {
            int red = psiTable.getSelectedRow();

            if(red == -1){
                JOptionPane.showMessageDialog(null,
                        "Odaberite psa iz tabele.");
                return;
            }

            int potvrda= JOptionPane.showConfirmDialog(null,
                    "Jeste li sigurni da želite udomiti ovog psa?",
                    "Potvrda udomljavanja", JOptionPane.YES_NO_OPTION);

            if(potvrda == JOptionPane.YES_OPTION){
                Pas pas = lista.get(red);

                pasDAO.udomljavanjePsa(pas.getId().toString());

                ucitajPseUTabelu();

            }
        });

        exportButton.addActionListener(e -> {
            exportIzvjestaja();
        });
    }

    //Metoda za ucitavanje pasa u tabelu
    private void ucitajPseUTabelu() {
        lista = pasDAO.getSviPsi();

        DefaultTableModel model = new DefaultTableModel() {
            @Override
            //Iskljucivanje uredjivanja tabele
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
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

    //Metoda za export izvjestaja u txt fajl
    private void exportIzvjestaja() {
        ArrayList<Pas> psi = pasDAO.getSviPsi();

        int ukupno = psi.size();

        //Brojac pasa po statusu
        int uSklonistu = 0;
        int udomljeni = 0;
        int naLijecenju = 0;

        //Brojac pasa po velicini
        int mali = 0;
        int srednji = 0;
        int veliki = 0;

        //Prolazak kroz listu i brojanje
        for (Pas p : psi) {
            if (p.getStatus().equals("U skloništu")) {
                uSklonistu++;
            }
            if (p.getStatus().equals("Udomljen")) {
                udomljeni++;
            }
            if (p.getStatus().equals("Na liječenju")) {
                naLijecenju++;
            }
            if (p.getVelicina().equals("Mali")) {
                mali++;
            }
            if (p.getVelicina().equals("Srednji")) {
                srednji++;
            }
            if (p.getVelicina().equals("Veliki")) {
                veliki++;
            }

        }

        try {
            FileWriter writer = new FileWriter("izvjestaj.txt");

            writer.write("PAWPAL KARTOTEKA - IZVJEŠTAJ\n\n");

            writer.write("Ukupan broj pasa: " + ukupno + "\n\n");

            writer.write("Prema statusu:\n");
            writer.write("U skloništu: " + uSklonistu + "\n");
            writer.write("Udomljen: " + udomljeni + "\n");
            writer.write("Na liječenju: " + naLijecenju + "\n\n");

            writer.write("Prema veličini:\n");
            writer.write("Mali: " + mali + "\n");
            writer.write("Srednji: " + srednji + "\n");
            writer.write("Veliki: " + veliki + "\n");

            writer.close();

            JOptionPane.showMessageDialog(null,
                    "Izvještaj je uspješno sačuvan.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Greška prilikom zapisivanja izvještaja.");
        }
    }

    //Getter za glavni panel
    public JPanel getMainPanel() {
        return mainPanel;
    }

}

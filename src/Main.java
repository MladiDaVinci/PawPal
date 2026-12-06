import com.mongodb.client.MongoDatabase;

import javax.swing.*;


public class Main {
    public static void main(String[] args) {

        //Povezivanje sa bazom
        MongoDatabase database = MongoDBConnection.connect();

        //Provjera konekcije
        if (database == null) {
            return;
        }

        PasDAO pasDAO = new PasDAO(database);

        //Dodavanje pocetnih pasa ako je kolekcija prazna
        pasDAO.dodavanjePocetnihPasa();

        //Kreiranje glavnog prozora i postavljanje grafickog interfejsa
       JFrame frame = new JFrame("PawPal Kartoteka");
       frame.setContentPane(new PawPal(pasDAO).getMainPanel());
       //Podesavanje i prikaz prozora
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setSize(700, 550);
       frame.setVisible(true);

    }
}

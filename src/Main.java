import com.mongodb.client.MongoDatabase;

import javax.swing.*;


public class Main {
    public static void main(String[] args) {

        MongoDatabase database = MongoDBConnection.connect();
        if (database == null) {
            return;
        }
        PasDAO pasDAO = new PasDAO(database);

        pasDAO.dodavanjePocetnihPasa();

       JFrame frame = new JFrame("PawPal Kartoteka");
       frame.setContentPane(new PawPal(pasDAO).getMainPanel());
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setSize(700, 550);
       frame.setVisible(true);

    }
}

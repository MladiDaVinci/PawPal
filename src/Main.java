import com.mongodb.client.MongoDatabase;

import javax.swing.plaf.synth.SynthDesktopIconUI;

public class Main {
    public static void main(String[] args) {

        MongoDatabase database = MongoDBConnection.connect();
        if (database == null) {
            return;
        }
        PasDAO pasDAO = new PasDAO(database);

        Pas pas = new Pas("Rex", 3, "Mješanac", "U skloništu", "Srednji");

        //pasDAO.dodavanjePsa(pas);

        for(Pas p : pasDAO.getSviPsi()){
            System.out.println(p.getIme());
            System.out.println(p.getDob());
            System.out.println(p.getPasmina());
            System.out.println(p.getStatus());
            System.out.println(p.getVelicina());
        }

        MongoDBConnection.disconnect();
    }
}

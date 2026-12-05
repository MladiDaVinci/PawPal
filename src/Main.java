import com.mongodb.client.MongoDatabase;


public class Main {
    public static void main(String[] args) {

        MongoDatabase database = MongoDBConnection.connect();
        if (database == null) {
            return;
        }
        PasDAO pasDAO = new PasDAO(database);

        Pas pas = new Pas("Rex", 3, "Mješanac", "U skloništu", "Srednji");

        //pasDAO.dodavanjePsa(pas);
        //pasDAO.azuriranjePsa("6b13f3661537532f172a1648", "Rex", 4, "Mješanac", "U skloništu", "Srednji");
        //pasDAO.brisanjePsa("6b13f3661537532f172a1648");
        //pasDAO.udomljavanjePsa("6b13f3661537532f172a1648");
        pasDAO.dodavanjePocetnihPasa();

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

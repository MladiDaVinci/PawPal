import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCursor;
import org.bson.Document;
import java.util.ArrayList;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.types.ObjectId;

public class PasDAO {
    private MongoCollection <Document> collection;

    //Povezivanje sa kolekcijom
    public PasDAO(MongoDatabase database) {
        this.collection = database.getCollection("psi");
    }

    //Dodavanje psa
    public void dodavanjePsa(Pas pas) {
        collection.insertOne(pas.toDocument());}


    public ArrayList<Pas> getSviPsi() {

        //Kreiranje liste i dohvatanje dokumenata iz kolekcije
        ArrayList<Pas> lista = new ArrayList<>();
        MongoCursor <Document> cursor = collection.find().iterator();

        while (cursor.hasNext()) {
            Document d = cursor.next();

            Pas pas = new Pas(
                    d.getString("ime"),
                    d.getInteger("dob"),
                    d.getString("pasmina"),
                    d.getString("status"),
                    d.getString("velicina")
            );
            pas.setId(d.getObjectId("_id"));
            lista.add(pas);
        }
        return lista;
    }

    //Azuriranje psa
    public void azuriranjePsa(String id, String NovoIme, int NovaDob, String NovaPasmina, String NoviStatus, String NovaVelicina) {

        ObjectId objectid = new ObjectId(id);

        var rezultat = collection.updateOne(
                Filters.eq("_id", objectid),
                Updates.combine(
                        Updates.set("ime", NovoIme),
                        Updates.set("dob", NovaDob),
                        Updates.set("pasmina", NovaPasmina),
                        Updates.set("status", NoviStatus),
                        Updates.set("velicina", NovaVelicina)

                )
        );
        if(rezultat.getMatchedCount() > 0){
            System.out.println("Pas je uspješno ažuriran");
        }else{
            System.out.println("Pas nije pronađen");
        }

    }

    //Brisanje psa
    public void brisanjePsa(String id){

        ObjectId objectid = new ObjectId(id);

        var rezultat = collection.deleteOne(
                Filters.eq("_id", objectid)
        );

        if (rezultat.getDeletedCount() > 0){
            System.out.println("Pas je uspješno izbrisan");
        }else{
            System.out.println("Pas nije pronađen");
        }
    }

    //Udomljavanje psa
    public void udomljavanjePsa(String id){

        ObjectId objectid = new ObjectId(id);

        var rezultat = collection.updateOne(
                Filters.eq("_id", objectid),
                Updates.set("status", "Udomljen")
        );
        if(rezultat.getMatchedCount() > 0){
            System.out.println("Pas je uspješno udomljen");
        }else{
            System.out.println("Pas nije pronađen");
        }
    }

    //Dodavanje pocetnih pasa
    public void dodavanjePocetnihPasa(){

        if(getSviPsi().isEmpty()){
            Pas rex = new Pas("Rex", 3, "Mješanac", "U skloništu", "Srednji");
            Pas luna = new Pas("Luna", 2, "Labrador", "U skloništu", "Veliki");
            Pas boris = new Pas("Boris", 7, "Mješanac", "U skloništu", "Srednji");
            Pas zara = new Pas("Zara", 1, "Husky", "U skloništu", "Veliki");

            dodavanjePsa(rex);
            dodavanjePsa(luna);
            dodavanjePsa(boris);
            dodavanjePsa(zara);

        }
    }

    }


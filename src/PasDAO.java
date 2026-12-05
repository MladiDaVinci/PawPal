import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCursor;
import org.bson.Document;
import java.util.ArrayList;

public class PasDAO {
    private MongoCollection <Document> collection;

    public PasDAO(MongoDatabase database) {
        this.collection = database.getCollection("psi");
    }

    public void dodavanjePsa(Pas pas) {
        collection.insertOne(pas.toDocument());}

    public ArrayList<Pas> getSviPsi() {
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

    }


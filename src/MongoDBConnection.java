import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
public class MongoDBConnection {

    //Adresa MongoDB servera
    private static final String CONNECTION_STRING =
            "mongodb://localhost:27017";
    private static MongoClient mongoClient;

    //Metoda za povezivanje sa bazom
    public static MongoDatabase connect() {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            MongoDatabase database =
                    mongoClient.getDatabase("JavaMongoDB");
            // Stvarna provjera komunikacije sa serverom
            database.runCommand(new Document("ping", 1));
            System.out.println("Uspjesno povezivanje na MongoDB!");
            System.out.println("Baza: " + database.getName());
            return database;
        } catch (Exception e) {
            System.out.println("Greska prilikom povezivanja!");
            e.printStackTrace();
            return null;
        }
    }
    //<Metoda za zatvaranje konekcije
    public static void disconnect() {
        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
            System.out.println("MongoDB konekcija zatvorena.");
        }
    }
}

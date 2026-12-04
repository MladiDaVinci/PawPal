import com.mongodb.client.MongoDatabase;

public class Main {
    public static void main(String[] args) {

        MongoDatabase database = MongoDBConnection.connect();
        if (database == null) {
            return;
        }

        System.out.println("Aplikacija koristi bazu: " + database.getName());
        MongoDBConnection.disconnect();
    }
}

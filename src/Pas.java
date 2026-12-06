import org.bson.Document;
import org.bson.types.ObjectId;
public class Pas {
    private ObjectId id;
    private String ime;
    private int dob;
    private String pasmina;
    private String status;
    private String velicina;

    //Konstruktor
    public Pas(String ime, int dob, String pasmina, String status, String velicina) {
        this.ime = ime;
        this.dob = dob;
        this.pasmina = pasmina;
        this.status = status;
        this.velicina = velicina;
    }
        //getter i setter za ime
    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }
        //getter i setter za dob
    public int getDob() {
        return dob;

    }
    public void setDob(int dob) {

        this.dob = dob;
    }
        //getter i setter za pasminu
    public String getPasmina() {

        return pasmina;
    }

    public void setPasmina(String pasmina) {

        this.pasmina = pasmina;
    }
        //getter i setter za status
    public String getStatus() {

        return status;
    }

    public void setStatus(String status) {

        this.status = status;
    }
        //getter i setter za veličinu
    public String getVelicina() {

        return velicina;
    }

    public void setVelicina(String velicina) {

        this.velicina = velicina;
    }

    //getter i setter za ID
    public ObjectId getId() {
        return id;
    }
    public void setId(ObjectId id) {
        this.id = id;
    }

    //Metoda za konverziju
    public Document toDocument() {
        return new Document("ime", ime)
                .append("dob", dob)
                .append("pasmina", pasmina)
                .append("status", status)
                .append("velicina", velicina);
    }

}

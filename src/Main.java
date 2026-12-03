public class Main {
    public static void main(String[] args) {

        Pas rex = new Pas ("Rex", 3, "Mješanac", "U skloništu", "Srednji");

        System.out.println(rex.getIme());
        System.out.println(rex.getDob());
        System.out.println(rex.getPasmina());
        System.out.println(rex.getStatus());
        System.out.println(rex.getVelicina());
        rex.setStatus("Udomljen");
        System.out.println(rex.getStatus());


    }
}

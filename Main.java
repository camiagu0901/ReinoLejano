import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Personaje1 personaje1 = new Personaje1("Campanita", 25, "Ada");
        Personaje2 personaje2 = new Personaje2("Grof", 1000, "Bestia");
        Personaje3 personaje3 = new Personaje3("Clarion", 100, "Reina");

        ArrayList<Personaje> personajes = new ArrayList<>();
        personajes.add(personaje1);
        personajes.add(personaje2);
        personajes.add(personaje3);

        for (Personaje personaje : personajes) {
            personaje.mostrarInfo();
            personaje.Secreto();
            System.out.println("-------------");
    
        }
    }
}

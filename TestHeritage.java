package techstore;

public class TestHeritage {
    public static void main(String[] args) {
        // Partie 2 : héritage
        Adulte a1 = new Adulte("Amine", 35, "20123456", "Ingénieur");
        a1.afficherIdentite();                       // Partie 3 : interface
        Enfant e1 = new Enfant("Sami", 10, "20654321", "École primaire");
        Bebe b1 = new Bebe("Lina", 1, "20111222", true);

        System.out.println(a1);
        System.out.println(e1);
        System.out.println(b1);

        // Question 20 : appel de getNom() et getTelephone()
        System.out.println("Nom de a1 : " + a1.getNom());
        System.out.println("Téléphone de a1 : " + a1.getTelephone());

        // Partie 3 : énumération
        TypePersonne type = TypePersonne.ADULTE;
        System.out.println(type);
        for (TypePersonne t : TypePersonne.values()) {
            System.out.println(t);
        }
    }
}

package iut.bad;

public class Femme extends Humain {
    public Femme(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }

    public static void main(String[] args) {
        Homme h = new Homme("Nere", "Josia", 20);
        Femme f = new Femme("Marie", "jeanne", 28);

        	f.ami(h);
        	 f.ami(h, 365);
    }
}

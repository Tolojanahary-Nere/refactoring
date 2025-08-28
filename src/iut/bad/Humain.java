package iut.bad;
import java.util.ArrayList;
import java.util.List;
public class Humain implements Consommation {
    protected String nom;
    protected String prenom;
    protected int age;
    // Liste pour stocker les amis
    protected List<Humain> amis = new ArrayList<>();

    @Override
    public String toString() {
        return nom + " " + prenom + ", " + age + " ans";
    }

    public void details() {
        System.out.println(toString());
    }

    @Override
	public void manger() {
        System.out.println(nom + " est en train de manger.");
    }

    @Override
	public void boire() {
        System.out.println(nom + " est en train de boire.");
    }
    // Méthode principale avec durée en paramètre
    public void ami(Humain autreHumain, int duree) {
        if (!amis.contains(autreHumain)) {
            amis.add(autreHumain);
            System.out.println(nom + " est maintenant ami avec " + autreHumain.nom +
                               " pour " + duree + " jours.");
        } else {
            System.out.println(nom + " et " + autreHumain.nom + " sont déjà amis.");
        }
    }

    // Surcharge pour utiliser la valeur par défaut de 100 jours
    public void ami(Humain autreHumain) {
        ami(autreHumain, 100);
        ami(autreHumain, 200);
    }
    
   
}

/* 9-Si on déplaces toString() dans les sous-classes (Homme et Femme), ça  risques soit de perdre l’affichage lisible pour celles qui n’ont pas la méthode, soit de dupliquer inutilement du code.
Il vaut donc mieux garder toString() dans la classe parente Humain et ne le redéfinir que si un affichage spécifique est nécessaire.*/

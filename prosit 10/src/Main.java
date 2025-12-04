public class Main {
    public static void main(String[] args) {

        DepartementHashSet gestion = new DepartementHashSet();

        Departement d1 = new Departement("Informatique", 1, 50);
        Departement d2 = new Departement("Ressources Humaines", 2, 10);
        Departement d3 = new Departement("Marketing", 3, 25);

        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);

        gestion.afficherDepartements();

        System.out.println("Recherche 'Informatique': " + gestion.rechercherDepartement("Informatique"));
        System.out.println("Recherche d2: " + gestion.rechercherDepartement(d2));

        gestion.trierDepartementsParId();

        gestion.supprimerDepartement(d2);
        System.out.println("Après suppression de d2 :");
        gestion.afficherDepartements();
    }
    import java.util.TreeMap;

    public class Main {
        public static void main(String[] args) {
            AffectationHashMap gestion = new AffectationHashMap();

            Employe e1 = new Employe(1, "Ahmed", "Dev");
            Employe e2 = new Employe(3, "Sarra", "RH");
            Employe e3 = new Employe(2, "Khaled", "Comptable");

            Departement d1 = new Departement(100, "Informatique", 50);
            Departement d2 = new Departement(200, "Ressources Humaines", 10);

            gestion.ajouterEmployeDepartement(e1, d1);
            gestion.ajouterEmployeDepartement(e2, d2);
            gestion.ajouterEmployeDepartement(e3, d1);


            gestion.afficherEmployesEtDepartements();


            gestion.ajouterEmployeDepartement(e1, d2);
            gestion.afficherEmployesEtDepartements();


            gestion.afficherEmployes();


            gestion.afficherDepartements();


            System.out.println("Existe Ahmed? " + gestion.rechercherEmploye(e1));
            System.out.println("Existe Dept Info? " + gestion.rechercherDepartement(d1));

            TreeMap<Employe, Departement> mapTriee = gestion.trierMap();
            System.out.println(mapTriee);

            gestion.supprimerEmploye(e1);
            gestion.afficherEmployesEtDepartements();
        }
    }
}
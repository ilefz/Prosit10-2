import java.util.*;

public class DepartementHashSet implements IDepartement<Departement> {
    private Set<Departement> departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement t) {
        departements.add(t);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equals(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement t) {
        return departements.contains(t);
    }

    @Override
    public void supprimerDepartement(Departement t) {
        departements.remove(t);
    }

    @Override
    public void afficherDepartements() {
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParId() {
        List<Departement> list = new ArrayList<>(departements);

        Collections.sort(list, new Comparator<Departement>() {
            @Override
            public int compare(Departement o1, Departement o2) {
                return o1.getId() - o2.getId();
            }
        });

        for (Departement d : list) {
            System.out.println(d);
        }
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        List<Departement> list = new ArrayList<>(departements);

        Collections.sort(list, new Comparator<Departement>() {
            @Override
            public int compare(Departement o1, Departement o2) {

                int resNom = o1.getNomDepartement().compareTo(o2.getNomDepartement());
                if(resNom == 0) {

                    return o1.getNombreEmployes() - o2.getNombreEmployes();
                }
                return resNom;
            }
        });

        for (Departement d : list) {
            System.out.println(d);
        }
    }
}
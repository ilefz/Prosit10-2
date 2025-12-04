import java.util.Objects;

public class Employe implements Comparable<Employe> {
    private int id;
    private String nom;
    private String poste;

    public Employe() {}

    public Employe(int id, String nom, String poste) {
        this.id = id;
        this.nom = nom;
        this.poste = poste;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPoste() { return poste; }
    public void setPoste(String poste) { this.poste = poste; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employe employe = (Employe) o;
        return id == employe.id && Objects.equals(nom, employe.nom);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nom);
    }

    @Override
    public String toString() {
        return "Employe{id=" + id + ", nom='" + nom + "'}";
    }

    @Override
    public int compareTo(Employe o) {
        return this.id - o.id;
    }
}
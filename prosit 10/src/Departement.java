import java.util.Objects;

public class Departement {
    String nomDepartement;
    int nombreEmployes;
    int id;


    Departement(){}
    Departement (String nomDepartement, int nombreEmployes , int id ){
        this.nomDepartement=nomDepartement;
        this.id=id;
        this.nombreEmployes=nombreEmployes;

    }

    public String getNomDepartement() {
        return nomDepartement;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNombreEmployes() {
        return nombreEmployes;
    }

    public void setNombreEmployes(int nombreEmployes) {
        this.nombreEmployes = nombreEmployes;
    }

    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }
    public boolean equals (Object o){
        if (this == o)return true;
        if (o==null|| getClass()!=o.getClass()) return false ;
        Departement dep = (Departement ) o;
        return id==dep.id && Objects.equals(nomDepartement,dep.nomDepartement);


    }
    public String toString (){
        return "le nom est"+ nomDepartement + "nombre desemployes est " + nombreEmployes + "le id est " + id ;
    }


}


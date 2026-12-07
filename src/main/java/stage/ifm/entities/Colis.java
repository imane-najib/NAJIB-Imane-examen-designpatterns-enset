package stage.ifm.entities;



public class Colis {
    private String Ref;
    private Double Poids;

    public Colis(String Ref, double poids) {


        if (poids <= 0) {
            throw new IllegalArgumentException(
                    "Le Poids doit être positif"
            );
        }

        this.Ref = Ref;
        this.Poids = poids;
    }

    public String getRef() {
        return Ref;
    }

    public void setRef(String ref) {
        Ref = ref;
    }

    public Double getPoids() {
        return Poids;
    }

    public void setPoids(Double poids) {
        Poids = poids;
    }

    @Override
    public String toString() {
        return "Colis{" +
                "Ref='" + Ref + '\'' +
                ", Poids=" + Poids +
                '}';
    }
}

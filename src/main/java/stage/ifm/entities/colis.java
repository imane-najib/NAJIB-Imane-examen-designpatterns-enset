package stage.ifm.entities;



public class colis {
    private String Ref;
    private Double Poids;

    public colis(String Ref, double poids) {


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
        return "colis{" +
                "Ref='" + Ref + '\'' +
                ", Poids=" + Poids +
                '}';
    }
}

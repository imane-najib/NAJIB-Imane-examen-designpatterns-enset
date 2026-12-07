package stage.ifm.entities;

public class Troncon {
    private Site siteDepart;
    private Site siteArrivee;
    private Double distance;

    public Troncon(Site siteDepart, Double distance, Site siteArrivee) {
        this.siteDepart = siteDepart;
        this.distance = distance;
        this.siteArrivee = siteArrivee;
    }

    public Troncon() {
    }

    public Site getSiteDepart() {
        return siteDepart;
    }

    public void setSiteDepart(Site siteDepart) {
        this.siteDepart = siteDepart;
    }

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public Site getSiteArrivee() {
        return siteArrivee;
    }

    public void setSiteArrivee(Site siteArrivee) {
        this.siteArrivee = siteArrivee;
    }

    @Override
    public String toString() {
        return "Troncon{" +
                "siteDepart=" + siteDepart +
                ", siteArrivee=" + siteArrivee +
                ", distance=" + distance +
                '}';
    }
}

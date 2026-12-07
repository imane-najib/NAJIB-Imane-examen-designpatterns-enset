package stage.ifm.entities;

import org.springframework.stereotype.Component;
import stage.ifm.DPStrategy.PolitiqueTarifaire;
@Component
public class Troncon {
    private Site siteDepart;
    private Site siteArrivee;
    private Double distance;

    private PolitiqueTarifaire politiqueTarifaire;

    public Troncon(Site siteDepart, Double distance, Site siteArrivee, PolitiqueTarifaire politiqueTarifaire) {
        this.siteDepart = siteDepart;
        this.distance = distance;
        this.siteArrivee = siteArrivee;
        this.politiqueTarifaire = politiqueTarifaire;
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

    public void setPolitiqueTarifaire(PolitiqueTarifaire politiqueTarifaire) {
        this.politiqueTarifaire = politiqueTarifaire;
    }

    @Override
    public String toString() {
        return "Troncon{" +
                "siteDepart=" + siteDepart +
                ", siteArrivee=" + siteArrivee +
                ", distance=" + distance +
                '}';
    }


    public Double CalculerCout(Double poids) {

        return politiqueTarifaire.CalculerCout(
                poids,
                distance
        );
    }
}

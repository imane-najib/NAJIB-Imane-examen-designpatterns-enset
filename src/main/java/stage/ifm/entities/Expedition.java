package stage.ifm.entities;

import stage.ifm.enums.EtatExpedition;

import java.util.List;

public class Expedition {
    private Colis colis;

    private List<Troncon> itineraires;

    private EtatExpedition etatExpedition;

    public Colis getColis() {
        return colis;
    }

    public void setColis(Colis colis) {
        this.colis = colis;
    }

    public EtatExpedition getEtatExpedition() {
        return etatExpedition;
    }

    public void setEtatExpedition(EtatExpedition etatExpedition) {
        this.etatExpedition = etatExpedition;
    }
}

package stage.ifm.entities;


import org.springframework.stereotype.Component;
import stage.ifm.DPObserver.ObservateurExpedition;
import stage.ifm.aspects.SecuredBy;
import stage.ifm.enums.EtatExpedition;

import java.util.ArrayList;
import java.util.List;
@Component
public class Expedition {
    private Colis colis;

    private List<Troncon> itineraires;

    private EtatExpedition etatExpedition;

    private List<ObservateurExpedition> observers;


    public Expedition(Colis colis) {

        this.colis = colis;

        this.itineraires = new ArrayList<>();

        this.etatExpedition = EtatExpedition.PREPARATION;

        this.observers = new ArrayList<>();
    }


    public void ajouterTroncon(Troncon troncon) {
        if (this.etatExpedition != EtatExpedition.PREPARATION) {

            throw new IllegalStateException(
                    "Impossible de modifier l'itinéraire"
            );
        }

        if (troncon == null) {
            throw new IllegalArgumentException(
                    "Tronçon invalide"
            );
        }


        if (!itineraires.isEmpty()) {

            Troncon dernier =
                    itineraires.get(itineraires.size() - 1);

            if (!dernier.getSiteArrivee().equals(
                    troncon.getSiteDepart())) {

                throw new IllegalArgumentException(
                        "Les tronçons ne sont pas continus"
                );
            }
        }

        itineraires.add(troncon);
    }



    public boolean verifierItineraire() {

        if (itineraires.isEmpty()) {
            return false;
        }

        for (int i = 0; i < itineraires.size() - 1; i++) {

            Troncon actuel = itineraires.get(i);

            Troncon suivant = itineraires.get(i + 1);

            if (!actuel.getSiteArrivee().equals(
                    suivant.getSiteDepart())) {

                return false;
            }
        }

        return true;
    }



    public double estimerCout() {

        if (!verifierItineraire()) {

            throw new IllegalStateException(
                    "Impossible d'estimer : itinéraire invalide"
            );
        }

        double total = 0;

        for (Troncon troncon : itineraires) {

            total += troncon.CalculerCout(
                    colis.getPoids()
            );
        }

        return total;
    }


    @SecuredBy(roles={"AGENT"})
    public void expedier() {

        if (this.etatExpedition != EtatExpedition.PREPARATION) {

            throw new IllegalStateException(
                    "L'expédition doit être en préparation"
            );
        }

        if (!verifierItineraire()) {

            throw new IllegalStateException(
                    "L'itinéraire est invalide"
            );
        }


        this.etatExpedition = EtatExpedition.EN_TRANSIT;


        notifierObservateurs();
    }


    public void confirmerLivraison() {

        if (this.etatExpedition != EtatExpedition.EN_TRANSIT) {

            throw new IllegalStateException(
                    "L'expédition doit être en transit"
            );
        }


        this.etatExpedition = EtatExpedition.LIVREE;


        notifierObservateurs();
    }



    public void ajouterObservateur(ObservateurExpedition observateur) {
            observers.add(observateur);
    }



    public void supprimerObservateur(ObservateurExpedition observateur) {
        observers.remove(observateur);
    }



    public void notifierObservateurs() {

        for (ObservateurExpedition observateur :observers) {

            try {
                observateur.notifier(this, this.etatExpedition);
            } catch (RuntimeException e) {
                System.err.println(
                        "Erreur lors de la notification : "
                                + e.getMessage()
                );
            }
        }
    }


    public Colis getColis() {
        return colis;
    }

    public void setColis(Colis colis) {
        this.colis = colis;
    }

    public List<ObservateurExpedition> getObservers() {
        return observers;
    }

    public void setObservers(List<ObservateurExpedition> observers) {
        this.observers = observers;
    }

    public EtatExpedition getEtatExpedition() {
        return etatExpedition;
    }

    public void setEtatExpedition(EtatExpedition etatExpedition) {
        this.etatExpedition = etatExpedition;
    }

    public List<Troncon> getItineraires() {
        return itineraires;
    }

    public void setItineraires(List<Troncon> itineraires) {
        this.itineraires = itineraires;
    }
}

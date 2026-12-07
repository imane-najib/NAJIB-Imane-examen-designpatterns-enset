package stage.ifm.DPObserver;

import stage.ifm.entities.Expedition;
import stage.ifm.enums.EtatExpedition;

public class TableauDeBord implements ObservateurExpedition{
    @Override
    public void notifier(Expedition expedition, EtatExpedition nouvelEtat) {
        System.out.println(
                "TABLEAU DE BORD : L'expédition du colis "
                        + expedition.getColis().getRef()
                        + " est maintenant : "
                        + nouvelEtat
        );
    }
}

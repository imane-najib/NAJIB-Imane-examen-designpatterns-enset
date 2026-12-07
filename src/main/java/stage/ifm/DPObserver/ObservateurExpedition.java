package stage.ifm.DPObserver;

import stage.ifm.entities.Expedition;
import stage.ifm.enums.EtatExpedition;

public interface ObservateurExpedition {

    void notifier(
            Expedition expedition,
            EtatExpedition nouvelEtat
    );

}

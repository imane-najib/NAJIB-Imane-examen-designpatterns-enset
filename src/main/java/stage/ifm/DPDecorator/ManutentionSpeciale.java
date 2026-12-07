package stage.ifm.DPDecorator;

import stage.ifm.entities.Troncon;

public class ManutentionSpeciale extends OptionTronconDecorator {

    public ManutentionSpeciale(Troncon troncon) {
        super(troncon);
    }

    @Override
    public Double CalculerCout(Double poids) {
        return super.CalculerCout(poids) + 7;
    }
}
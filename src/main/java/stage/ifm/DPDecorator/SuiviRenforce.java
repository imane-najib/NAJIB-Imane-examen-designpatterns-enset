package stage.ifm.DPDecorator;

import stage.ifm.entities.Troncon;

public class SuiviRenforce extends OptionTronconDecorator {

    public SuiviRenforce(Troncon troncon) {
        super(troncon);
    }

    @Override
    public Double CalculerCout(Double poids) {
        return super.CalculerCout(poids) + 3;
    }
}
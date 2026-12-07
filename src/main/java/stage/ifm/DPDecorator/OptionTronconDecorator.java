package stage.ifm.DPDecorator;

import stage.ifm.entities.Troncon;

public abstract class OptionTronconDecorator extends Troncon {

    protected Troncon troncon;

    public OptionTronconDecorator(Troncon troncon) {
        this.troncon = troncon;
    }

    @Override
    public Double CalculerCout(Double poids) {
        return troncon.CalculerCout(poids);
    }
}
package stage.ifm.DPStrategy;

public class TarifExpress implements PolitiqueTarifaire{
    @Override
    public Double CalculerCout(Double Poids, Double Distance) {
        System.out.println("CalculerCout en utilisant TarifExpress");
        return 10 + 0.12 * Distance + 2 * Poids;
    }
}

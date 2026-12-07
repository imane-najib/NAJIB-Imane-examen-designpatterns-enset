package stage.ifm.DPStrategy;

public class TarifStandard implements PolitiqueTarifaire {
    @Override
    public Double CalculerCout(Double Poids, Double Distance) {
        System.out.println("CalculerCout en utilisant TarifStandard");
        return 5 + 0.08 * Distance + 1.50 * Poids;
    }
}

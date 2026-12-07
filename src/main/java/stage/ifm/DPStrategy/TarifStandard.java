package stage.ifm.DPStrategy;

import org.springframework.stereotype.Component;
import stage.ifm.aspects.Log;
@Component
public class TarifStandard implements PolitiqueTarifaire {
    @Override
    @Log
    public Double CalculerCout(Double Poids, Double Distance) {
        System.out.println("CalculerCout en utilisant TarifStandard");
        return 5 + 0.08 * Distance + 1.50 * Poids;
    }
}

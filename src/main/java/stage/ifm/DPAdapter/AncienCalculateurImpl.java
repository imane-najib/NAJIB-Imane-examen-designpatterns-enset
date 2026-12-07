package stage.ifm.DPAdapter;

public class AncienCalculateurImpl implements AncienCalculateur{
    public int prixCentimes(int poidsGrammes, Double distanceKm) {
        System.out.println("prixCentimes en utilisant AncienCalculateurImpl ");

        double prixDH =
                5 + 0.08 * distanceKm
                        + 1.50 * (poidsGrammes / 1000.0);

        return (int) Math.round(prixDH * 100);
    }
}

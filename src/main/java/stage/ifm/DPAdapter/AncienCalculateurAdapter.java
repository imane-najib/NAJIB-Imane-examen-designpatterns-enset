package stage.ifm.DPAdapter;

import stage.ifm.DPStrategy.PolitiqueTarifaire;

public class AncienCalculateurAdapter implements PolitiqueTarifaire {

    private AncienCalculateur ancienCalculateur;

    public AncienCalculateurAdapter(
            AncienCalculateur ancienCalculateur) {

        this.ancienCalculateur = ancienCalculateur;
    }

    @Override
    public Double CalculerCout(Double Poids, Double Distance) {

        int poidsGrammes = (int) Math.round(Poids * 1000);


        int prixCentimes =
                ancienCalculateur.prixCentimes(
                        poidsGrammes,
                        Distance
                );


        return prixCentimes / 100.0;
    }
}

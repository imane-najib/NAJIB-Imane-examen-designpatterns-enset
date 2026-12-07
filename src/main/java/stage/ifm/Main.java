package stage.ifm;

import stage.ifm.DPAdapter.AncienCalculateurAdapter;
import stage.ifm.DPAdapter.AncienCalculateurImpl;
import stage.ifm.DPDecorator.OptionTronconDecorator;
import stage.ifm.DPDecorator.SuiviRenforce;
import stage.ifm.DPStrategy.TarifExpress;
import stage.ifm.DPStrategy.TarifStandard;
import stage.ifm.entities.Colis;
import stage.ifm.entities.Site;
import stage.ifm.entities.Troncon;
import stage.ifm.enums.TypeSite;

import java.lang.reflect.Type;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Site siteDepart = new Site("1234","siteDepart",TypeSite.DEPOT);
        Site siteArrive = new Site("4567","siteArrive",TypeSite.CENTRE_TRI);
        Troncon troncon = new Troncon(siteDepart,90.,siteArrive,new TarifExpress());
        System.out.println(troncon.CalculerCout(100.));
        OptionTronconDecorator option = new SuiviRenforce(troncon);
        System.out.println("Le cout en ajoutant 3 ");
        System.out.println(option.CalculerCout(100.));
    }
}
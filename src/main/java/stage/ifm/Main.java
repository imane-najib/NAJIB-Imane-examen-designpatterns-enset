package stage.ifm;

import stage.ifm.entities.Colis;
import stage.ifm.entities.Site;
import stage.ifm.enums.TypeSite;

import java.lang.reflect.Type;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Colis colis = new Colis("REF1",-100);
        System.out.println(colis.toString());
    }
}
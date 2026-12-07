package stage.ifm;

import stage.ifm.entities.Site;
import stage.ifm.enums.TypeSite;

import java.lang.reflect.Type;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Site site = new Site("codeSite1","Site1", TypeSite.DEPOT);
        System.out.println(site.toString());
    }
}
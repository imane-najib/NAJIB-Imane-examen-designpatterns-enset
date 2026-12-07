package stage.ifm;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;


import stage.ifm.entities.Colis;
import stage.ifm.entities.Expedition;
import stage.ifm.entities.Site;
import stage.ifm.entities.Troncon;
import stage.ifm.enums.TypeSite;


@ComponentScan(basePackages = {"stage.ifm"})
@EnableAspectJAutoProxy(proxyTargetClass = true)
public class Main {
    public static void main(String[] args) {

        SecurityContext.authenticate("root","1234",new String[]{"USER"});

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(Main.class);

        Site siteDepart = new Site("1234", "siteDepart", TypeSite.DEPOT);
        Site siteArrive = new Site("4567", "siteArrive", TypeSite.CENTRE_TRI);

        Troncon troncon = applicationContext.getBean(Troncon.class);
        troncon.setSiteArrivee(siteArrive);
        troncon.setSiteDepart(siteDepart);
        troncon.setDistance(90.);
        Expedition expedition = applicationContext.getBean(Expedition.class, new Colis("REF1", 100.));
        expedition.ajouterTroncon(troncon);
        expedition.expedier();

    }
}
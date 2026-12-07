package stage.ifm.aspects;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class logAspect {
    Logger logger = Logger.getLogger(logAspect.class.getName());

    @Around("@annotation(stage.ifm.aspects.Log)")
    public Object Log(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        String nomMethode =
                proceedingJoinPoint.getSignature().getName();

        logger.info(
                "Nom de Methode : " + nomMethode
        );

        try {
            Object resultat = proceedingJoinPoint.proceed();

            logger.info(
                    "La methode : " + nomMethode + " executé avec success"
            );

            return resultat;

        } catch (Throwable e) {

            logger.info(
                    "EXCEPTION : " + nomMethode
                            + " -> " + e.getMessage()
            );

            throw e;
        }


    }
}

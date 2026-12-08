package sn.edu.ept.milia.ScolariteApi.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Profile({"dev", "test"})  //pour dire qu'on doit executer cette classe uniquement pour le profile dev ou test
@Order(3)
@Component
public class InitClasse implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Init classe");
    }
}

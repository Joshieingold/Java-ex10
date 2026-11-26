package itsd.spring1;

import itsd.spring1.Entity.MenuItem;
import itsd.spring1.repos.MenuItemRepo;
import java.util.Random;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Spring1Application {

    public static void main(String[] args) {
        System.out.println("Main Hello!");
        SpringApplication.run(Spring1Application.class, args);
        System.out.println("Main Done!");
    }
    public class Rando {
        public Rando() { System.out.println("Rando ctor"); }
        Random rand = new Random();
        public int generate() { return rand.nextInt(100); }
    }
    @Bean
    public Rando rando() {
        return new Rando();
    }
    @Bean
    public CommandLineRunner runner1(Rando r) {
        System.out.println("Runner1 bean has been created");
        return (args) -> {
            System.out.println("Runner 1 sayss hello!");
            System.out.println("Random Num: " + r.generate());
        };
    }
    @Bean
    public CommandLineRunner runner2(MenuItemRepo repo) {
        return (args) -> {
            System.out.println("MenuItems:");
            var list = repo.findAll();
            for (MenuItem mi : list) {
                System.out.println(mi);
            }
        };
    }
}

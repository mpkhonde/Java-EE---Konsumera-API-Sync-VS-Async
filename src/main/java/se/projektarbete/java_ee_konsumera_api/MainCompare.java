package se.projektarbete.java_ee_konsumera_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import se.projektarbete.java_ee_konsumera_api.service.AsyncService;
import se.projektarbete.java_ee_konsumera_api.service.SyncService;

@SpringBootApplication // markerar att detta är en Spring Boot-applikation
public class MainCompare {

    public static void main(String[] args) {

        // Startar Spring och skapar context där alla beans laddas in
        ApplicationContext context = SpringApplication.run(MainCompare.class, args);

        // Hämtar service-klasserna från contextet
        SyncService sync = context.getBean(SyncService.class);
        AsyncService async = context.getBean(AsyncService.class);

        // Här väljer man vad som ska köras ===
        boolean körSync = false;   // kör synkrona anrop om true
        boolean körAsync = true;   // kör asynkrona anrop om true
        boolean jämför = true;     // visar jämförelse mellan båda

        // Kör SYNC-versionen
        if (körSync) {
            System.out.println(">>> KÖR SYNC...");
            sync.getMultipleDogsSync(10); // hämtar 10 hundar synkront
        }

        // Kör ASYNC-versionen
        if (körAsync) {
            System.out.println(">>> KÖR ASYNC...");
            async.getMultipleDogsAsync(5).blockLast(); // väntar tills alla async-anrop är klara
        }

        // jämförelse mellan SYNC och ASYNC
        if (jämför) {
            System.out.println("\n=== JÄMFÖRELSE ===");
            System.out.println("SYNC kör sekventiellt (väntar på varje anrop).");
            System.out.println("ASYNC kör parallellt (flera anrop samtidigt).");
            System.out.println("Resultatet är att ASYNC oftast går snabbare.\n");
        }
    }
}

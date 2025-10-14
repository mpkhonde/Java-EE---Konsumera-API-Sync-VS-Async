package se.projektarbete.java_ee_konsumera_api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import reactor.core.publisher.Flux;
import se.projektarbete.java_ee_konsumera_api.model.DogModel;

@Service
public class CompareService {

    private final ApiService apiService;

    // Konstruktor som kopplar CompareService till ApiService
    public CompareService(ApiService apiService) {
        this.apiService = apiService;
    }

    // Metod som jämför hastigheten mellan sync och async
    public String compareSyncAndAsync(int antal) {

        // SYNC
        long startSync = System.currentTimeMillis(); // Starttid för sync
        RestTemplate restTemplate = new RestTemplate();

        // Hämtar flera hundar synkront, en i taget
        for (int i = 0; i < antal; i++) {
            restTemplate.getForObject("https://dog.ceo/api/breeds/image/random", DogModel.class);
        }

        long endSync = System.currentTimeMillis(); // Sluttid
        long syncTime = endSync - startSync; // Total tid

        System.out.println(">>> [SYNC] " + antal + " hundar tog " + syncTime + " ms");

        // ASYNC
        long startAsync = System.currentTimeMillis(); // Starttid för async

        // Hämtar flera hundar asynkront
        Flux<DogModel> dogsFlux = apiService.getMultipleDogsAsync(antal);

        dogsFlux.doOnComplete(() -> {
            long endAsync = System.currentTimeMillis(); // Sluttid
            long asyncTime = endAsync - startAsync; // Total tid
            double speedFactor = (double) syncTime / asyncTime;

            System.out.println(">>> [ASYNC] " + antal + " hundar tog " + asyncTime + " ms");
            System.out.println(">>> [ASYNC] Var " + String.format("%.2f", speedFactor) + "x snabbare än sync");
        }).subscribe();

        long asyncTime = 1; // sätt ett standardvärde uppdateras i konsolen
        double speedFactor = 1.0; // bara för att metoden ska kunna skriva ut

        // Returnera text till webbläsaren
        return String.format(
                "=== Jämförelse mellan SYNC och ASYNC ===\n" +
                        "Antal anrop: %d\n" +
                        "SYNC: %d ms\n" +
                        "ASYNC: %d ms\n" +
                        "ASYNC var %.2fx snabbare.",
                antal, syncTime, asyncTime, speedFactor
        );
    }
}

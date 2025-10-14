package se.projektarbete.java_ee_konsumera_api.controller;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import se.projektarbete.java_ee_konsumera_api.model.DogModel;
import se.projektarbete.java_ee_konsumera_api.service.ApiService;
import se.projektarbete.java_ee_konsumera_api.service.CompareService;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final ApiService apiService;
    private final CompareService compareService;

    // Konstruktor för att koppla ihop controller med services
    public ApiController(ApiService apiService, CompareService compareService) {
        this.apiService = apiService;
        this.compareService = compareService;
    }

    // INFO root endpoint för att visa instruktioner
    @GetMapping("/")
    public String info() {
        // En text som visar användbara endpoints i webbläsaren
        return """
                 Välkommen till Dog API-konsumenten!

                Tillgängliga endpoints:
                ------------------------
                ▶ /api/posts            → Testanrop (JSONPlaceholder)
                ▶ /api/dog              → Hämta 1 slumpmässig hund (asynkront)
                ▶ /api/dogs/{antal}     → Hämta flera slumpmässiga hundar (asynkront)
                ▶ /api/dogs/saved       → Visa sparade hundar i databasen
                ▶ /api/compare/{antal}  → Jämför SYNC och ASYNC hastighet
                """;
    }

    // UPPGIFT 0 testmetod för att hämta data från jsonplaceholder
    @GetMapping("/posts")
    public Mono<String> getPost() {
        // Hämtar en testpost (asynkront)
        return apiService.getPosts();
    }

    // UPPGIFT 4 hämta en hund asynkront
    @GetMapping("/dog")
    public Mono<DogModel> getRandomDog() {
        // Hämtar en slumpmässig hund från API
        return apiService.getDogAsync();
    }

    // UPPGIFT 6 och 8 hämta flera hundar asynkront
    @GetMapping("/dogs/{antal}")
    public Flux<DogModel> getMultipleDogs(@PathVariable int antal) {
        // Hämtar flera hundar (antal styrs i URL, t.ex. /api/dogs/5)
        // Flux betyder att flera värden kommer asynkront
        return apiService.getMultipleDogsAsync(antal);
    }

    // Hämtar sparade hundar från databasen
    @GetMapping("/dogs/saved")
    public Flux<DogModel> getSavedDogs() {
        // Hämtar alla hundar som sparats i databasen
        return apiService.getSavedDogsFromDatabase();
    }

    // UPPGIFT 8 jämför SYNC och ASYNC hastighet
    @GetMapping("/compare/{antal}")
    public String compareSyncAndAsync(@PathVariable int antal) {
        // Anropar CompareService för att jämföra synk och asynk hämtning
        // Returnerar text som visar hur lång tid båda tog
        return compareService.compareSyncAndAsync(antal);
    }
}

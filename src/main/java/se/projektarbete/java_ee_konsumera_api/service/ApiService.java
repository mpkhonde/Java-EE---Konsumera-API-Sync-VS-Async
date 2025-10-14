package se.projektarbete.java_ee_konsumera_api.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import se.projektarbete.java_ee_konsumera_api.model.DogModel;
import se.projektarbete.java_ee_konsumera_api.model.DogEntity;
import se.projektarbete.java_ee_konsumera_api.repository.DogRepository;

@Service
public class ApiService {

    private static final Logger log = LoggerFactory.getLogger(ApiService.class);
    private final WebClient webClient;
    private final DogRepository dogRepository;

    // Konstruktor, här sätts bas-url och repository
    public ApiService(WebClient.Builder builder, DogRepository dogRepository) {
        this.webClient = builder.baseUrl("https://jsonplaceholder.typicode.com").build();
        this.dogRepository = dogRepository;
    }

    // Uppgift 0 – hämta testpost från jsonplaceholder
    public Mono<String> getPosts() {
        return webClient.get()
                .uri("/posts/1")
                .retrieve()
                .bodyToMono(String.class);
    }

    // Uppgift 4 – hämta en hund från Dog API asynkront
    public Mono<DogModel> getDogAsync() {
        return webClient
                .get()
                .uri("https://dog.ceo/api/breeds/image/random")
                .retrieve()
                .bodyToMono(DogModel.class)
                .doOnNext(dog -> {
                    System.out.println(">>> [ASYNC] Hunddata mottagen!");
                    System.out.println(">>> Bild-URL: " + dog.getMessage());
                    saveDogToDatabase(dog); // sparar hunden i databasen
                });
    }

    // Uppgift 6–8 – hämta flera hundar asynkront
    public Flux<DogModel> getMultipleDogsAsync(int antal) {
        return Flux.range(1, antal)
                .flatMap(i -> webClient
                        .get()
                        .uri("https://dog.ceo/api/breeds/image/random")
                        .retrieve()
                        .bodyToMono(DogModel.class)
                        .doOnNext(dog -> {
                            System.out.println(">>> [ASYNC] Hund " + i + ": " + dog.getMessage());
                            saveDogToDatabase(dog); // sparar varje hund
                        })
                )
                .doOnComplete(() -> System.out.println(">>> [ASYNC] Alla hundar hämtade!"));
    }

    // Sparar hund i databasen
    private void saveDogToDatabase(DogModel dog) {
        try {
            DogEntity entity = new DogEntity();
            entity.setImageUrl(dog.getMessage());
            entity.setStatus(dog.getStatus());
            entity.setSavedAt(java.time.LocalDateTime.now());

            dogRepository.save(entity);
            log.info("Hund sparad i databasen: {}", dog.getMessage());
        } catch (Exception e) {
            log.error("Kunde inte spara hund i databasen: {}", e.getMessage());
        }
    }

    // Hämta alla sparade hundar från databasen
    public Flux<DogModel> getSavedDogsFromDatabase() {
        return Flux.fromIterable(dogRepository.findAll())
                .map(entity -> {
                    DogModel model = new DogModel();
                    model.setMessage(entity.getImageUrl());
                    model.setStatus(entity.getStatus());
                    return model;
                });
    }
}

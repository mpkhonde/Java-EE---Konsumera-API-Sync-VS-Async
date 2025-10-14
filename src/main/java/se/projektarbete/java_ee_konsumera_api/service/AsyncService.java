package se.projektarbete.java_ee_konsumera_api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import se.projektarbete.java_ee_konsumera_api.model.DogModel;

@Service
public class AsyncService {

    // WebClient används för att göra asynkrona HTTP-anrop
    private final WebClient webClient = WebClient.create();

    // Hämtar en slumpmässig hund asynkront
    public Mono<DogModel> getDogAsync() {
        return webClient.get()
                .uri("https://dog.ceo/api/breeds/image/random") // Dog API
                .retrieve()
                .bodyToMono(DogModel.class) // konverterar svaret till DogModel
                .doOnNext(dog -> System.out.println(">>> [ASYNC] Hunddata mottagen: " + dog.getMessage()));
    }

    // Hämtar flera hundar asynkront
    public Flux<DogModel> getMultipleDogsAsync(int antal) {
        // Skapar en serie (range) av async-anrop
        return Flux.range(0, antal)
                .flatMap(i -> getDogAsync()) // hämtar varje hund asynkront
                .doOnComplete(() -> System.out.println(">>> [ASYNC] Alla hundar mottagna!"));
    }

    // Mäter hur lång tid det tar att hämta flera hundar asynkront
    public long measureAsyncTime(int antal) {
        long start = System.currentTimeMillis(); // starttid
        getMultipleDogsAsync(antal).blockLast(); // väntar tills alla async-anrop är klara
        long end = System.currentTimeMillis(); // sluttid
        return end - start; // skillnaden blir total tid
    }
}

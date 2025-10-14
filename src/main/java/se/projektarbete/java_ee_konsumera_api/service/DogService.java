package se.projektarbete.java_ee_konsumera_api.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import se.projektarbete.java_ee_konsumera_api.model.DogModel;

public interface DogService {

    // Uppgift 0
    Mono<String> getPosts();

    // Uppgift 4
    Mono<DogModel> getDogAsync();

    // Uppgift 6–8
    Flux<DogModel> getMultipleDogsAsync(int antal);
}

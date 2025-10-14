package se.projektarbete.java_ee_konsumera_api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import se.projektarbete.java_ee_konsumera_api.model.DogModel;

@Service
public class SyncService {

    // Hämtar en slumpmässig hund synkront (väntar på svar)
    public DogModel getDogSync() {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject("https://dog.ceo/api/breeds/image/random", DogModel.class);
    }

    // Hämtar flera hundar synkront, en i taget
    public String getMultipleDogsSync(int antal) {
        RestTemplate restTemplate = new RestTemplate();
        StringBuilder result = new StringBuilder();

        long start = System.currentTimeMillis(); // starttid

        // loopar igenom och hämtar antal hundar
        for (int i = 1; i <= antal; i++) {
            DogModel dog = restTemplate.getForObject("https://dog.ceo/api/breeds/image/random", DogModel.class);
            result.append("Hund ").append(i).append(": ").append(dog.getMessage()).append("\n");
        }

        long end = System.currentTimeMillis(); // sluttid
        long total = end - start; // total tid

        System.out.println(">>> [SYNC] Klar på " + total + " ms");
        result.append("Totaltid (SYNC): ").append(total).append(" ms\n");

        return result.toString(); // returnerar resultatet som text
    }

    // Mäter tiden för att hämta flera hundar synkront
    public long measureSyncTime(int antal) {
        long start = System.currentTimeMillis(); // starttid
        getMultipleDogsSync(antal); // kör synkront anrop
        long end = System.currentTimeMillis(); // sluttid
        return end - start; // returnerar hur lång tid det tog
    }
}

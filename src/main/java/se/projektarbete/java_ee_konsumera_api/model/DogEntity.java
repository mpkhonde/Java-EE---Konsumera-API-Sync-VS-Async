package se.projektarbete.java_ee_konsumera_api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "dogs")
public class DogEntity {

    // Primärnyckel (ID skapas automatiskt)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Bildens URL från API:et
    private String imageUrl;

    // Status (t.ex. "success")
    private String status;

    // Datum och tid när hunden sparades
    private LocalDateTime savedAt;

    // Tom konstruktor krävs av JPA
    public DogEntity() {
    }

    // Getters och setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getSavedAt() {
        return savedAt;
    }

    public void setSavedAt(LocalDateTime savedAt) {
        this.savedAt = savedAt;
    }
}

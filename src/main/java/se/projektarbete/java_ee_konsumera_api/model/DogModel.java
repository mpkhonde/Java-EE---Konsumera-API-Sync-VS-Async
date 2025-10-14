package se.projektarbete.java_ee_konsumera_api.model;

// Klass som används för att ta emot data från Dog API
public class DogModel {

    // URL till hundbilden
    private String message;

    // Status (t.ex. "success")
    private String status;

    // Tom konstruktor behövs
    public DogModel() {
    }

    // Getters och setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

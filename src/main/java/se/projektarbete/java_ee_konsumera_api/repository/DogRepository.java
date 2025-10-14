package se.projektarbete.java_ee_konsumera_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.projektarbete.java_ee_konsumera_api.model.DogEntity;

@Repository

// Använder JpaRepository för att hantera databasen automatiskt
public interface DogRepository extends JpaRepository<DogEntity, Long> {


}

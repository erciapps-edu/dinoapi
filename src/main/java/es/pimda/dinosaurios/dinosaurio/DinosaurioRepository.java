package es.pimda.dinosaurios.dinosaurio;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DinosaurioRepository extends JpaRepository<Dinosaurio, String> {
}

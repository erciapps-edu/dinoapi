package es.pimda.dinosaurios.dinosaurio;

import es.pimda.dinosaurios.dinosaurio.dto.DinosaurioRequestDto;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "\"Dinosaurios\"", schema = "dinosaruios")
public class Dinosaurio {
  @Id
  @Column(name = "\"Id\"", columnDefinition = "text", nullable = false)
  private String id;

  @Column(name = "\"Nombre\"", columnDefinition = "text", nullable = false)
  private String nombre;

  @Column(name = "\"Especie\"", columnDefinition = "text", nullable = false)
  private String especie;

  @Column(name = "\"Peso\"", nullable = false)
  private Double peso;

  protected Dinosaurio() { }

  public Dinosaurio(DinosaurioRequestDto datos) {
    id = UUID.randomUUID().toString();
    actualizar(datos);
  }

  public void actualizar(DinosaurioRequestDto datos) {
    nombre = datos.nombre();
    especie = datos.especie();
    peso = datos.peso();
  }

  public String getId() { return id; }
  public String getNombre() { return nombre; }
  public String getEspecie() { return especie; }
  public Double getPeso() { return peso; }
}

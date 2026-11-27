package es.pimda.dinosaurios.dinosaurio;

import es.pimda.dinosaurios.dinosaurio.dto.DinosaurioRequestDto;

import java.util.List;
import es.pimda.dinosaurios.dinosaurio.dto.DinosaurioResponseDto;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class DinosaurioService {
  private final DinosaurioRepository repository;

  public DinosaurioService(DinosaurioRepository repository) {
    this.repository = repository;
  }

  public List<DinosaurioResponseDto> listar() {
    return repository.findAll(Sort.by("id")).stream().map(this::toDto).toList();
  }

  public DinosaurioResponseDto buscar(String id) {
    return toDto(buscarEntidad(id));
  }

  private Dinosaurio buscarEntidad(String id) {
    return repository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dinosaurio no encontrado"));
  }

  @Transactional
  public DinosaurioResponseDto crear(DinosaurioRequestDto datos) {
    return toDto(repository.save(new Dinosaurio(datos)));
  }

  @Transactional
  public DinosaurioResponseDto actualizar(String id, DinosaurioRequestDto datos) {
    Dinosaurio dinosaurio = buscarEntidad(id);
    dinosaurio.actualizar(datos);
    return toDto(dinosaurio);
  }

  @Transactional
  public void eliminar(String id) {
    repository.delete(buscarEntidad(id));
  }
  private DinosaurioResponseDto toDto(Dinosaurio dinosaurio) {
    return new DinosaurioResponseDto(dinosaurio.getId(), dinosaurio.getNombre(), dinosaurio.getEspecie(), dinosaurio.getPeso());
  }
}

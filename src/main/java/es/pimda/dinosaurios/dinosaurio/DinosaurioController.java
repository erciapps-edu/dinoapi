package es.pimda.dinosaurios.dinosaurio;

import es.pimda.dinosaurios.dinosaurio.dto.DinosaurioRequestDto;

import java.net.URI;
import es.pimda.dinosaurios.dinosaurio.dto.DinosaurioResponseDto;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dinosaurios")
public class DinosaurioController {
  private final DinosaurioService service;

  public DinosaurioController(DinosaurioService service) {
    this.service = service;
  }

  @GetMapping
  public List<DinosaurioResponseDto> listar() {
    return service.listar();
  }

  @GetMapping("/{id}")
  public DinosaurioResponseDto buscar(@PathVariable String id) {
    return service.buscar(id);
  }

  @PostMapping
  public ResponseEntity<DinosaurioResponseDto> crear(@Valid @RequestBody DinosaurioRequestDto datos) {
    DinosaurioResponseDto dinosaurio = service.crear(datos);
    return ResponseEntity.created(URI.create("/api/dinosaurios/" + dinosaurio.id())).body(dinosaurio);
  }

  @PutMapping("/{id}")
  public DinosaurioResponseDto actualizar(@PathVariable String id, @Valid @RequestBody DinosaurioRequestDto datos) {
    return service.actualizar(id, datos);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable String id) {
    service.eliminar(id);
    return ResponseEntity.noContent().build();
  }
}

package co.edu.ue.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import co.edu.ue.entities.Categoria;
import co.edu.ue.service.CategoriaService;

// Marcamos con @RestController y @RequestMapping para exponer los endpoints en la API
@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    // Inyectamos el servicio por constructor
    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // Peticion GET: nos trae la lista de categorias
    @GetMapping
    public ResponseEntity<List<Categoria>> listar() {
        return ResponseEntity.ok(categoriaService.listarCategorias());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> buscarPorId(@PathVariable Long id) {
        return categoriaService.buscarPorId(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Peticion POST: recibe el RequestBody en JSON y crea la categoria
    @PostMapping
    public ResponseEntity<Categoria> guardar(@RequestBody Categoria categoria) {
        return ResponseEntity.ok(categoriaService.guardarCategoria(categoria));
    }

    // Peticion PUT: recibe el RequestBody completo con lo que vamos a modificar
    @PutMapping
    public ResponseEntity<Categoria> actualizar(@RequestBody Categoria categoria) {
        return ResponseEntity.ok(categoriaService.guardarCategoria(categoria));
    }

 // Peticion DELETE: dar de baja / eliminar por id y devolver el estatus de respuesta
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        categoriaService.darDeBajaCategoria(id);
        return ResponseEntity.ok().build();
    }
}

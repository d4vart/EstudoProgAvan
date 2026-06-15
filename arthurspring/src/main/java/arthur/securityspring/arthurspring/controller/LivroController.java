package arthur.securityspring.arthurspring.controller;

import arthur.securityspring.arthurspring.model.LivroModel;
import arthur.securityspring.arthurspring.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/Livros")
public class LivroController {
    @Autowired
    private LivroService livroService;

    @PostMapping
    @PreAuthorize("HasRole('ADMIN')")
    public ResponseEntity<LivroModel>criar(@RequestBody LivroModel livro){
        return ResponseEntity.status(HttpStatus.CREATED).body(livroService.criar(livro));
    }

    @GetMapping
    public ResponseEntity<List<LivroModel>> listarTodos(){
        return ResponseEntity.ok(livroService.listarTodos());
    }

    @GetMapping("/{Id}")
    public ResponseEntity<Optional<LivroModel>> buscarPorId(@PathVariable UUID id){
        return ResponseEntity.ok(livroService.buscarPorId(id));
    }

    @DeleteMapping("/{Id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<void> deletar(@PathVariable UUID Id){
        livroService.deletar(Id);
        return ResponseEntity.noContent().build();
    }

}

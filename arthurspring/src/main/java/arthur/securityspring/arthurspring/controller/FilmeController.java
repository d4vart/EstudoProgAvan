package arthur.securityspring.arthurspring.controller;

import arthur.securityspring.arthurspring.model.FilmeModel;
import arthur.securityspring.arthurspring.service.FilmeService;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    @Autowired
    private FilmeService filmeService;

    @PostMapping
    public FilmeModel criar(@RequestBody FilmeModel filmeModel) {
        return filmeService.criar(filmeModel);
    }

    @GetMapping
    public List<FilmeModel> buscarTodos() {
        return filmeService.buscarTodo();
    }

    @GetMapping("/{id}")
    public Optional<FilmeModel> buscarPorId(@PathVariable Long id) {
        return filmeService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public FilmeModel atualizar(@PathVariable Long id, @RequestBody FilmeModel filmeModel) {
        return filmeService.atualizar(id, filmeModel);
    }

    @DeleteMapping("/{id}")
    public void deletarr(@PathVariable Long Id) {
        filmeService.deletarPorId(Id);
    }
}
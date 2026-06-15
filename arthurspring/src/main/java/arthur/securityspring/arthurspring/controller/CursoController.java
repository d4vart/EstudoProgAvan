package arthur.securityspring.arthurspring.controller;

import arthur.securityspring.arthurspring.model.CursoModel;
import arthur.securityspring.arthurspring.service.CursoService;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @PostMapping
    public CursoModel criar (@RequestBody CursoModel cursoModel){
        return cursoService.criar(cursoModel);
    }

    @GetMapping
    public CursoModel buscarAll(){
        return cursoService.buscarTodos();
    }

    @GetMapping("/{Id}")
    public Optional<CursoModel> buscarPorId(@PathVariable Long Id){
        return cursoService.buscarPorId(Id);
    }

    @DeleteMapping
    public Optional<CursoModel> deletar(@PathVariable Long Id){
        cursoService.deletar(Id);
    }

    @PutMapping
    public Optional<CursoModel> atualizar(@PathVariable Long Id, @RequestBody CursoModel cursoModel ){
        return cursoService.atualizar(Id, cursoModel);
    }

}

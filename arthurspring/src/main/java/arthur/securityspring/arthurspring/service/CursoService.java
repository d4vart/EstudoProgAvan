package arthur.securityspring.arthurspring.service;

import arthur.securityspring.arthurspring.model.CursoModel;
import arthur.securityspring.arthurspring.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    public CursoModel criar(CursoModel curso) {
        return cursoRepository.save(curso);
    }

    public List<CursoModel> buscarTodos() {
        return cursoRepository.findAll();
    }

    public Optional<CursoModel> buscarPorId(Long id) {
        return cursoRepository.findById(id);
    }

    public CursoModel atualizar(Long id, CursoModel curso) {
        curso.setId(id);
        return cursoRepository.save(curso);
    }

    public void deletar(Long id) {
        cursoRepository.deleteById(id);
    }
}
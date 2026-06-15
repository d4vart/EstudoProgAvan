package arthur.securityspring.arthurspring.service;

import arthur.securityspring.arthurspring.model.LivroModel;
import arthur.securityspring.arthurspring.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public LivroModel criar(LivroModel livro){
        return livroRepository.save(livro);
    }

    public List<LivroModel> listarTodos(){
        return livroRepository.findAll();
    }

    public Optional<LivroModel> buscarPorId(Long Id){
        return livroRepository.findById(Id);
    }

    public void deletar(Long Id){
        livroRepository.deleteById(Id);
    }




}

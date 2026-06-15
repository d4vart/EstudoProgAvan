package arthur.securityspring.arthurspring.service;

import arthur.securityspring.arthurspring.model.FilmeModel;
import arthur.securityspring.arthurspring.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FilmeService {

    @Autowired
    private FilmeRepository filmeRepository;

    public FilmeModel criar(FilmeModel filme){
        return filmeRepository.save(filme);
    }

    public List<FilmeModel> buscarTodo(){
        return filmeRepository.findAll();
    }

    public Optional<FilmeModel> buscarPorId(Long id) {
        return filmeRepository.findById(id);
    }

    public void deletarPorId(Long Id){
        filmeRepository.deleteById(Id);
    }

    public FilmeModel atualizar( Long Id, FilmeModel filmeModel){
        filmeModel.setId(Id);
        return filmeRepository.save(filmeModel);
    }
}

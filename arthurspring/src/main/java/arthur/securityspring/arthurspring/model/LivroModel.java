package arthur.securityspring.arthurspring.model;

import jakarta.annotation.sql.DataSourceDefinitions;
import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Data
@Entity(name ="Livro")
@Table(name = "tb_livro")
public class LivroModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private  UUID Id;

    @Column(name = "titulo_livro")
    private String titulo;

    @Column(name = "nome_autor")
    private String autor;

    private Integer anopublicação;


}

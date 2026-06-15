package arthur.securityspring.arthurspring.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "TBL_CURSOS")
public class CursoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_curso")
    private String nome;

    @Column(name = "nome_instrutor")
    private String instrutor;

    private Integer duracao;

    private String categoria;

    public CursoModel() {}
}
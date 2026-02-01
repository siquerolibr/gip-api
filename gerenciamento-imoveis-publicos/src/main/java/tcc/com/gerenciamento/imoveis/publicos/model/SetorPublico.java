package tcc.com.gerenciamento.imoveis.publicos.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "setor_publico")
public class SetorPublico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(length = 200)
    private String nome;
}

package br.eng.ricardoperes.srvcliente.model;

import br.eng.ricardoperes.srvcliente.dto.ClienteDto;
import java.util.UUID;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "tb_cliente")
@Data
@NoArgsConstructor
public class ClienteModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID idCliente;
    @Column(nullable = false, length = 60)
    private String nome;
    @Column(length = 80)
    private String email;

    @Embedded
    private EnderecoModel endereco;

    public ClienteModel(ClienteDto clienteDto) {
        this.nome = clienteDto.nome();
        this.email = clienteDto.email();
        this.endereco = new EnderecoModel();
        this.endereco.setLogradouro(clienteDto.endereco().logradouro());
        this.endereco.setNumero(clienteDto.endereco().numero());
        this.endereco.setComplemento(clienteDto.endereco().complemento());
        this.endereco.setBairro(clienteDto.endereco().bairro());
        this.endereco.setCidade(clienteDto.endereco().cidade());
        this.endereco.setUf(clienteDto.endereco().uf());
        this.endereco.setCep(clienteDto.endereco().cep());
    }

}

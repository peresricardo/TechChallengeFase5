package br.eng.ricardoperes.srvcliente.service;


import java.util.UUID;
import br.eng.ricardoperes.srvcliente.dto.ClienteDto;
import br.eng.ricardoperes.srvcliente.dto.EnderecoDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface ClienteService {
    ClienteDto cadastrarCliente(ClienteDto clienteDto);
    ClienteDto atualizarCliente(ClienteDto clienteDto);
    boolean excluirCliente(ClienteDto clienteDto);
    ClienteDto buscarClientePorId(UUID id);
    Page<ClienteDto> listarClientes(Pageable pageable);
    EnderecoDto buscarEnderecoPorCep(String cep);
}

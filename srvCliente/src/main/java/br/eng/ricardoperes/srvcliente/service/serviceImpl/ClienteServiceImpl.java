package br.eng.ricardoperes.srvcliente.service.serviceImpl;

import java.util.UUID;
import br.eng.ricardoperes.srvcliente.dto.ClienteDto;
import br.eng.ricardoperes.srvcliente.dto.EnderecoDto;
import br.eng.ricardoperes.srvcliente.exception.MensagemFoundException;
import br.eng.ricardoperes.srvcliente.exception.MensagemNotFoundException;
import br.eng.ricardoperes.srvcliente.model.ClienteModel;
import br.eng.ricardoperes.srvcliente.repository.ClienteRepository;
import br.eng.ricardoperes.srvcliente.service.ClienteService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository clienteRepository;
    private final ViacepClient viacepClient;

    public ClienteServiceImpl(ClienteRepository clienteRepository, ViacepClient viacepClient) {
        this.clienteRepository = clienteRepository;
        this.viacepClient = viacepClient;
    }

    @Override
    public ClienteDto cadastrarCliente(ClienteDto clienteDto) {
        boolean existe = clienteRepository.existsByNome(clienteDto.nome());
        if (existe) {
            throw new MensagemFoundException("Cliente já cadastrado com esse nome.");
        }
        ClienteModel entity = new ClienteModel(clienteDto);
        clienteRepository.save(entity);
        return ClienteDto.fromEntity(entity);
    }

    @Override
    public ClienteDto atualizarCliente(ClienteDto clienteDto) {
        ClienteModel entity = clienteRepository.findById(clienteDto.id())
                .orElseThrow(() -> new MensagemNotFoundException("Cliente não encontrado."));
        ClienteModel cliente = new ClienteModel(clienteDto);
        cliente.setIdCliente(entity.getIdCliente());
        clienteRepository.save(cliente);
        return ClienteDto.fromEntity(cliente);
    }

    @Override
    public boolean excluirCliente(ClienteDto clienteDto) {
        var dto = buscarClientePorId(clienteDto.id());
        ClienteModel cliente = new ClienteModel(dto);
        clienteRepository.delete(cliente);
        return true;
    }

    @Override
    public ClienteDto buscarClientePorId(UUID id) {
        var cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new MensagemNotFoundException("Cliente não encontrado."));
        return ClienteDto.fromEntity(cliente);
    }

    @Override
    public Page<ClienteDto> listarClientes(Pageable pageable) {
        Page<ClienteModel> lista = clienteRepository.findAll(pageable);
        return lista.map(ClienteDto::fromEntity);
    }

    @Override
    public EnderecoDto buscarEnderecoPorCep(String cep) {
        var endereco = viacepClient.getEndereco(cep);
        if (endereco != null) {
            EnderecoDto dto = new EnderecoDto(
                    endereco.logradouro(),
                    "",
                    "",
                    endereco.bairro(),
                    endereco.localidade(),
                    endereco.uf(),
                    endereco.cep());
            return dto;
        } else {
            return null;
        }
    }
}

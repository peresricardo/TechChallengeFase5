package br.eng.ricardoperes.srvcliente.service.serviceImpl;

import br.eng.ricardoperes.srvcliente.dto.EnderecoViaCep;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "viacep", url = "https://viacep.com.br/ws/")
public interface ViacepClient {

    @GetMapping("{cep}/json")
    EnderecoViaCep getEndereco(@PathVariable String cep);
}

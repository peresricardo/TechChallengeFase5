package br.eng.ricardoperes.srvautenticacao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SrvAutenticacaoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SrvAutenticacaoApplication.class, args);
    }

}

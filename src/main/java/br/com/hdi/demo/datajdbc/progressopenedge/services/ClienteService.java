package br.com.hdi.demo.datajdbc.progressopenedge.services;

import org.springframework.stereotype.Service;

import br.com.hdi.demo.datajdbc.progressopenedge.models.ClienteDTO;
import br.com.hdi.demo.datajdbc.progressopenedge.models.PageImplDTO;
import br.com.hdi.demo.datajdbc.progressopenedge.models.PageableDTO;
import br.com.hdi.demo.datajdbc.progressopenedge.repositories.ClienteRepository;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public PageImplDTO<ClienteDTO> findAll(PageableDTO page) {        
        return clienteRepository.findAll(page);
        
    }
}

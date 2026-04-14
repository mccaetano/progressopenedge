package br.com.hdi.demo.datajdbc.progressopenedge.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.hdi.demo.datajdbc.progressopenedge.models.ClienteDTO;
import br.com.hdi.demo.datajdbc.progressopenedge.models.PageImplDTO;
import br.com.hdi.demo.datajdbc.progressopenedge.models.PageableDTO;
import br.com.hdi.demo.datajdbc.progressopenedge.services.ClienteService;

@RestController
@RequestMapping("/api/v1/customers")
public class ClienteController {
    
    private final ClienteService clienteService;


    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public PageImplDTO<ClienteDTO> getAll(@RequestParam(required = false) Integer page, 
            @RequestParam(required = false) Integer size, @RequestParam(required = false) String sort) {
        return clienteService.findAll(new PageableDTO(page, size, sort));
    }
}

package br.com.hdi.demo.datajdbc.progressopenedge.models;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ClienteDTO {
    private Integer codCliente;
    private String nome;
    private String endereco;
    private String phone;
}

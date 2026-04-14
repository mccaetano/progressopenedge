package br.com.hdi.demo.datajdbc.progressopenedge.repositories;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;

import br.com.hdi.demo.datajdbc.progressopenedge.models.ClienteDTO;
import br.com.hdi.demo.datajdbc.progressopenedge.models.PageImplDTO;
import br.com.hdi.demo.datajdbc.progressopenedge.models.PageableDTO;

@Component
public class ClienteRepository  {
   
   private final JdbcClient jdbcClient;


   public ClienteRepository(JdbcClient jdbcClient) {
      this.jdbcClient = jdbcClient;
   }


   public PageImplDTO<ClienteDTO> findAll(PageableDTO page) {
      final String QUERY_COUNT = """
         SELECT 
            COUNT(1)
         FROM 
            BAS.PUB.CLIENTE
         """;
      final Long total_records = jdbcClient
         .sql(QUERY_COUNT)
         .query(Long.class)
         .single();

      final String QUERY_SORT = page.getSort().isEmpty() ? " ORDER BY \"cod-cliente\"" : " ORDER BY " + page.getSort().toString();
      final String QUERY_PAGE = page.isUnpaged() ? " " : 
         String.format(" OFFSET %d ROWS FETCH NEXT %d ROWS ONLY", page.getOffset(), page.getSize());
      

      final String QUERY_ALL = """
         SELECT 
            "cod-cliente" as 'codCliente',
            "nome-cliente" as 'nome',
            endereco as 'endereco',
            "tel-celular" as 'phone'
         FROM 
            BAS.PUB.CLIENTE
         """;

      return new PageImplDTO<>(jdbcClient
         .sql(QUERY_ALL + QUERY_SORT + QUERY_PAGE)
         .query(ClienteDTO.class)
         .list(), 
         page, 
         total_records);
   }
}

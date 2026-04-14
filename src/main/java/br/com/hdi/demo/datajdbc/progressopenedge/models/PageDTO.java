package br.com.hdi.demo.datajdbc.progressopenedge.models;

public record PageDTO(
    Integer size,
    Integer number,
    Long totalElements,
    Long totalPages) {    
}

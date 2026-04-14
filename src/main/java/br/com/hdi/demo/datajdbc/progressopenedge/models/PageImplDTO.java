package br.com.hdi.demo.datajdbc.progressopenedge.models;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PageImplDTO<T> {
    private List<T> content;
    private PageDTO page;    

    public PageImplDTO(List<T> content, PageableDTO page, Long total) {
        this.content = content;
        this.page = new PageDTO(page.getSize(), 
            page.getPage(), total, (total / page.getSize()));
    }
}

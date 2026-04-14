package br.com.hdi.demo.datajdbc.progressopenedge.models;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PageableDTO {
    private Integer page;
    private Integer size;
    private List<String> sort;
    
    public PageableDTO(Integer page, Integer size, String sort) {
        this.page = (page == 0) ? 1 : page;
        this.size = size;
        this.sort = List.of();
        sort = sort == null ? "" : sort;
        if (!sort.isEmpty()) {            
            String[] sorts = sort.split(",");
            for (String itemSort : sorts) {
                this.sort.add(itemSort.trim());
            }
        }
    }

    public boolean isUnpaged() {
        return page == null && size == null;
    }
    public int getOffset() {
        int numPage = (page == null) ? 0 : page;
        int numSize = (size == null) ? 0 : size;
        return (numPage > 0) ? ((numPage - 1) * numSize) : 0;
    }
}

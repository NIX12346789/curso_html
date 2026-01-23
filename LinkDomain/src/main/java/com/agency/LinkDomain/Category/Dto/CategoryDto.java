package com.agency.LinkDomain.Category.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {
    private Long idCategory;
    private String categoryName;
    private Integer status;
}

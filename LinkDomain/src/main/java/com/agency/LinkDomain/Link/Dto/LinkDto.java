package com.agency.LinkDomain.Link.Dto;
import java.net.URL;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LinkDto {
    private Long idLink;
    private String linkName;
    private URL url;
    private String obs;
    private Long idCategory;   
    private String linkUserName;
    private String linkPassword;
}

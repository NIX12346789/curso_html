package com.agency.LinkDomain.Link;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.net.URL;

import com.agency.LinkDomain.Category.Category;
@NoArgsConstructor
@Data
@Entity
@Table(name = "t_link")
public class LinkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_link")
    private Long idLink;

    @NotBlank
    @Column(name = "link_name", nullable = false, unique = true)
    private String linkName;

    @Column(name = "url", nullable = false)
    private URL url;

    @Column(name = "obs", columnDefinition = "TEXT")
    private String obs;

    @Column(name = "link_user_name", columnDefinition = "TEXT")
    private String linkUserName;

    @Column(name = "link_password", columnDefinition = "TEXT")
    private String linkPassword;

    @ManyToOne
    @JoinColumn(name = "id_category", nullable = false)
    private Category category;

}

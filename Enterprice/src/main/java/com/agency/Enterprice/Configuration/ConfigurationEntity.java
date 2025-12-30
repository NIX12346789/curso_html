package com.agency.Enterprice.Configuration;

import com.agency.Enterprice.Enterprice.Enterprice;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "t_configuration")

public class ConfigurationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_configuration")
    // @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idConfiguration;

    @NotBlank
    @Column(name = "dias", nullable = false)
    private String dias;

    @NotBlank
    @Column(name = "horario", nullable = false)
    private String horario;

    @OneToOne
    @JsonBackReference
    @JoinColumn(name = "id_enterprice", referencedColumnName = "id_enterprice", unique = true)
    private Enterprice enterprice;
}

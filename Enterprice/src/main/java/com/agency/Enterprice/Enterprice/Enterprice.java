package com.agency.Enterprice.Enterprice;

import java.time.LocalDateTime;

import com.agency.Enterprice.Configuration.ConfigurationEntity;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;

// import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "t_enterprice")

public class Enterprice {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_enterprice")
    // @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idEnterprice;

    @NotBlank(message = "El nombre de la empresa no puede estar vacio")
    @Column(name = "enterprice_name", nullable = false, unique = true)
    private String enterpriceName;

    // @NotBlank(message = "El tipo de documento no puede estar vacio")
    @Column(name = "document_type", nullable = false)
    private String documentType;

    @NotBlank(message = "El Numero de documento no puede estar vacio")
    @Column(name = "domument_number", nullable = false, unique = true)
    // @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String documentNumber;

    @NotBlank(message = "El representante legal no puede estar vacio")
    @Column(name = "legal_representative")
    private String LegalRepresentative;

    @Column(name = "legal_name")
    private String legalName;

    @Column(name = "is_main")
    // @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Boolean isMain;

    @Column(name = "enterprice_reference")
    // @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long idEnterpriceReference;

    @Column(name = "country")
    private String country;

    @Column(name = "address")
    private String address;

    @Pattern(regexp = "^[+]?[0-9]{9,15}$", message = "Formato de teléfono inválido")
    @Column(name = "phone")
    private String phone;

    @Email(message = "El email debe tener un formato válido")
    @Column(name = "email")
    private String email;

    @DecimalMin(value = "-90.0", message = "La latitud debe estar entre -90 y 90")
    @DecimalMax(value = "90.0", message = "La latitud debe estar entre -90 y 90")
    @Column(name = "latitude")
    private Double latitude;

    @DecimalMin(value = "-180.0", message = "La longitud debe estar entre -180 y 180")
    @DecimalMax(value = "180.0", message = "La longitud debe estar entre -180 y 180")
    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "photo")
    // @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String photo;

    @Column(name = "slogan")
    private String slogan;

    @Column(name = "status")
    private Integer status;

    @JsonManagedReference
    @OneToOne(mappedBy = "enterprice", cascade = CascadeType.ALL, orphanRemoval = true)
    private ConfigurationEntity configuration;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

}
package com.agency.Enterprice.Configuration;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfigurationRepository extends JpaRepository<ConfigurationEntity, Long> {
// aquí puedes agregar métodos personalizados si quieres
}
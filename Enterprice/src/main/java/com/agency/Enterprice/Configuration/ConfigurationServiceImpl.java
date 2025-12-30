package com.agency.Enterprice.Configuration;

// import org.hibernate.engine.config.spi.ConfigurationService;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor

public class ConfigurationServiceImpl implements ConfigurationService {

    private final ConfigurationRepository configurationRepository;

    @Transactional
    @Override

    public ConfigurationEntity save(ConfigurationEntity configuration){
        try {

            configuration = configurationRepository.save(configuration);
            return configuration;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}

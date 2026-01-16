package com.agency.Enterprice.Configuration;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class ConfigurationServiceImpl implements ConfigurationService {

    private final ConfigurationRepository configurationRepository;

    @Transactional
    @Override

    public ConfigurationEntity save(ConfigurationEntity configuration){
        try {
            return configurationRepository.save(configuration);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}

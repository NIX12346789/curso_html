package com.agency.Enterprice.Enterprice;

import java.time.LocalDateTime;
import java.util.Set;

import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.PropertyName;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class EnterpriceServiceImpl implements EnterpriceService {

    private final EnterpriceRepository enterpriceRepository;

    @Transactional
    @Override

    public Enterprice save(Enterprice enterprice){
        try {
            //Validar Ruc solo Peru
            // if (!EnterpriceUtils.isValidRuc(enterprice.getDocumentNumber())) {
            //     throw new IllegalArgumentException("Ruc Invalido " + enterprice.getDocumentNumber());
            // }

            enterprice = enterpriceRepository.save(enterprice);
            return enterprice;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private static final Set<String> NON_EDITABLE_FIELDS = Set.of(
        "idEnterprice",
        // "documentNumber",
        "isMain",
        "enterPriceReference",
        "photo"
        //campos no editables
    );

    public Enterprice update(Long id, Enterprice updateEnterprice) {
        try {
            Enterprice existing = enterpriceRepository.findById(id).orElseThrow(() -> new RuntimeException("Empresa no encontrada con id: " + id));
            
            copyEditableProporties(updateEnterprice, existing);
            
            existing.setUpdatedAt(LocalDateTime.now());
            return save(existing);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private void copyEditableProporties(Object source, Object target){
        BeanWrapper srcWrap = new BeanWrapperImpl(source);
        BeanWrapper tgtWrap = new BeanWrapperImpl(target);
        for(java.beans.PropertyDescriptor pd : srcWrap.getPropertyDescriptors()){
            String propertyNames = pd.getName();

            if("class".equals(propertyNames) || NON_EDITABLE_FIELDS.contains(propertyNames)){
                continue;
            }

            Object value = srcWrap.getPropertyValue(propertyNames);

            if (value!=null && tgtWrap.isWritableProperty(propertyNames)) {
                tgtWrap.setPropertyValue(propertyNames, value);
            }
        }
    }
}
package com.corpcazorla.location.application.service;

import com.corpcazorla.location.application.model.DataPage;
import com.corpcazorla.location.domain.model.AdministrativeDivision;
import com.corpcazorla.location.domain.ports.out.AdministrativeDivisionRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AdministrativeDivisionServiceImpl implements AdministrativeDivisionService{
	private final AdministrativeDivisionRepository administrativeDivisionRepositoryPort;

    public AdministrativeDivisionServiceImpl(AdministrativeDivisionRepository repository) {
        this.administrativeDivisionRepositoryPort = repository;
    }
    public DataPage<AdministrativeDivision> listAdministrativeDivision(Integer parentId) {
        return administrativeDivisionRepositoryPort.listAdministrativeDivision(parentId);
    }

}

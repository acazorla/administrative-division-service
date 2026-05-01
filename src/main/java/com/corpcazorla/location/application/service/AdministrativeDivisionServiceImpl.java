package com.corpcazorla.location.application.service;

import com.corpcazorla.location.domain.model.Complaint;
import com.corpcazorla.location.domain.model.DataPage;
import com.corpcazorla.location.domain.ports.out.ComplaintRepositoryPort;
import com.corpcazorla.location.infrastructure.adapter.in.dto.ComplaintsRequest;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AdministrativeDivisionServiceImpl implements AdministrativeDivisionService{
	private final ComplaintRepositoryPort complaintRepositoryPort;

    public AdministrativeDivisionServiceImpl(ComplaintRepositoryPort repository) {
        this.complaintRepositoryPort = repository;
    }
    public DataPage<Complaint> listAdministrativeDivision(ComplaintsRequest request) {
        return complaintRepositoryPort.register(request);
    }

}

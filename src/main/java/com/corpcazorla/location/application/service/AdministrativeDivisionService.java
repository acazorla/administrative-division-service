package com.corpcazorla.location.application.service;

import com.corpcazorla.location.domain.model.Complaint;
import com.corpcazorla.location.domain.model.DataPage;
import com.corpcazorla.location.infrastructure.adapter.in.dto.ComplaintsRequest;

public interface AdministrativeDivisionService {
	DataPage<Complaint> listAdministrativeDivision(ComplaintsRequest request);

}

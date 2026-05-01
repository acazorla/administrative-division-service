package com.corpcazorla.location.domain.ports.out;

import com.corpcazorla.location.domain.model.Complaint;
import com.corpcazorla.location.domain.model.DataPage;
import com.corpcazorla.location.infrastructure.adapter.in.dto.ComplaintsRequest;

public interface ComplaintRepositoryPort {
	DataPage<Complaint> register(ComplaintsRequest request);
}

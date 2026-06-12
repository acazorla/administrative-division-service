package com.corpcazorla.location.application.service;

import com.corpcazorla.location.application.model.DataPage;
import com.corpcazorla.location.domain.model.AdministrativeDivision;

public interface AdministrativeDivisionService {
	DataPage<AdministrativeDivision> listAdministrativeDivision(Integer parentId);

}

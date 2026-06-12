package com.corpcazorla.location.domain.ports.out;

import com.corpcazorla.location.application.model.DataPage;
import com.corpcazorla.location.domain.model.AdministrativeDivision;

public interface AdministrativeDivisionRepository {
	DataPage<AdministrativeDivision> listAdministrativeDivision(Integer parentId);
}

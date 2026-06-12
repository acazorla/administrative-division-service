package com.corpcazorla.location.infrastructure.adapter.in.mapper;

import org.mapstruct.Mapper;
import java.util.List;

import com.corpcazorla.location.domain.model.AdministrativeDivision;
import com.corpcazorla.location.infrastructure.adapter.in.dto.AdministrativeDivisionResponse;

@Mapper(componentModel = "jakarta")
public interface AdministrativeDivisionResponseMapper {

	AdministrativeDivisionResponse toResponse(AdministrativeDivision administrativeDivision);

    List<AdministrativeDivisionResponse> toResponseList(List<AdministrativeDivision> list);
}

package com.corpcazorla.location.infrastructure.adapter.out.persistence.mapper;

import jakarta.enterprise.context.ApplicationScoped;

import com.corpcazorla.location.domain.model.AdministrativeDivision;
import com.corpcazorla.location.infrastructure.adapter.in.dto.*;

import java.util.Collections;
import java.util.List;


@ApplicationScoped
public class AdministrativeDivisionPersistenceMapper {

	// MÉTODO: Convierte Dominio -> DTO de Respuesta
	public List<AdministrativeDivisionResponse> toResponseList(List<AdministrativeDivision> administrativeDivision) {
		return administrativeDivision.stream().map(this::toResponse).toList();
	}

	public AdministrativeDivisionResponse toResponse(AdministrativeDivision administrativeDivision) {
		AdministrativeDivisionResponse dto = new AdministrativeDivisionResponse();
		dto.setDivisionId(administrativeDivision.getDivisionId());
		dto.setDivisionName(administrativeDivision.getDivisionName());
		dto.setLevelDepth(administrativeDivision.getLevelDepth());
		dto.setChildLabel(administrativeDivision.getChildLabel());
		dto.setIsoCode(administrativeDivision.getIsoCode());
		return dto;
	}

    public List<AdministrativeDivision> fromRows(List<Object[]> rows) {

        if (rows == null || rows.isEmpty()) {
            return Collections.emptyList();
        }

        return rows.stream()
                .map(this::mapRow)
                .toList();
    }
    private AdministrativeDivision mapRow(Object[] row) {

        AdministrativeDivision division = new AdministrativeDivision();

        division.setDivisionId(getInteger(row, 0));
        division.setDivisionName(getString(row, 1));
        division.setLevelDepth(getShort(row, 2));
        division.setChildLabel(getString(row, 3));
        division.setIsoCode(getString(row, 4));

        return division;
    }
    // =========================
    // Helpers seguros
    // =========================
    private String getString(Object[] row, int index) {
        return row[index] != null
                ? row[index].toString()
                : null;
    }

    private Integer getInteger(Object[] row, int index) {
        if (row[index] == null) {
            return null;
        }
        if (row[index] instanceof Integer value) {
            return value;
        }
        if (row[index] instanceof Number number) {
            return number.intValue();
        }
        return Integer.parseInt(row[index].toString());
    }

    private Short getShort(Object[] row, int index) {
        if (row[index] == null) {
            return null;
        }
        if (row[index] instanceof Short value) {
            return value;
        }
        if (row[index] instanceof Number number) {
            return number.shortValue();
        }
        return Short.parseShort(row[index].toString());
    }

}

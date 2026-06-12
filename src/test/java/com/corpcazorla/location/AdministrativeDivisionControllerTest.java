package com.corpcazorla.location;

import com.corpcazorla.location.application.model.DataPage;
import com.corpcazorla.location.application.service.AdministrativeDivisionService;
import com.corpcazorla.location.domain.model.AdministrativeDivision;

import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;

import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@QuarkusTest
class AdministrativeDivisionControllerTest {

	@InjectMock
	AdministrativeDivisionService service;

	@Test
	void testListAdministrativeDivisionsSuccess() {
		// =========================
		// Arrange
		// =========================

		AdministrativeDivision division = new AdministrativeDivision();

		division.setDivisionId(1);
		division.setDivisionName("Perú");
		division.setLevelDepth((short) 1);
		division.setChildLabel("Departamentos");
		division.setIsoCode("PE");

		DataPage<AdministrativeDivision> mockPage = new DataPage<>(List.of(division), 1);

		when(service.listAdministrativeDivision(any())).thenReturn(mockPage);

		// =========================
		// Act + Assert
		// =========================

		given().contentType("application/json").queryParam("parentId", 1)

				.when().get("/api/locations/administrative-divisions")

				.then().statusCode(200)

				.body("data[0].divisionId", is(1)).body("data[0].divisionName", is("Perú"))
				.body("data[0].levelDepth", is(1)).body("data[0].childLabel", is("Departamentos"))
				.body("data[0].isoCode", is("PE"));
	}
}

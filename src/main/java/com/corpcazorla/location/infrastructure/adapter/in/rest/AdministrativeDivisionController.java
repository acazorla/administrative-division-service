package com.corpcazorla.location.infrastructure.adapter.in.rest;

import com.corpcazorla.location.application.service.AdministrativeDivisionService;
import com.corpcazorla.location.infrastructure.adapter.in.dto.*;
import com.corpcazorla.location.infrastructure.adapter.in.mapper.AdministrativeDivisionResponseMapper;
import com.corpcazorla.location.infrastructure.adapter.in.util.MetaBuilder;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/api/locations/administrative-divisions")
@Tag(name = "administrative divisions", description = "List of administrative divisions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AdministrativeDivisionController {
	@Context
	ContainerRequestContext requestContext;
	
    private final AdministrativeDivisionService service;
    private final AdministrativeDivisionResponseMapper responseMapper;
    private final String apiVersion;
 // Inyección por constructor: Limpio, seguro y sin errores de Sonar
    public AdministrativeDivisionController(AdministrativeDivisionService service, AdministrativeDivisionResponseMapper responseMapper,@ConfigProperty(name = "proyecto.api.version") String apiVersion) {
        this.service = service;
        this.responseMapper = responseMapper;
        this.apiVersion=apiVersion;
    }

    @GET
    @APIResponse(responseCode = "200", description = "Lista obtenida con éxito")
    @APIResponse(responseCode = "400", description = "Invalid request")
    @APIResponse(responseCode = "500", description = "Error interno del servidor")
    public Response listAdministrativeDivision(@QueryParam("parentId") Integer parentId) {
    	
    	var result = service.listAdministrativeDivision(parentId);
        List<AdministrativeDivisionResponse> data = responseMapper.toResponseList(result.getData());
        Pagination pagination = Pagination.of(result.getTotalElements());
        Meta meta = MetaBuilder.build(requestContext, apiVersion, pagination);
        return Response.ok(new ApiResponse<>(data, meta)).build();
    }
}

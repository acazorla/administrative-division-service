package com.corpcazorla.location.infrastructure.adapter.out.persistence;

import com.corpcazorla.location.application.model.DataPage;
import com.corpcazorla.location.domain.model.AdministrativeDivision;
import com.corpcazorla.location.domain.ports.out.AdministrativeDivisionRepository;
import com.corpcazorla.location.infrastructure.adapter.out.persistence.mapper.AdministrativeDivisionPersistenceMapper;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Default;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
@Default // Asegura que este sea el principal
@jakarta.annotation.Priority(10) // Un número alto le da más importancia que al Mock
public class AdministrativeDivisionJpaAdapter implements AdministrativeDivisionRepository {

    private final EntityManager entityManager;
    private final AdministrativeDivisionPersistenceMapper mapper;

    public AdministrativeDivisionJpaAdapter(EntityManager entityManager, AdministrativeDivisionPersistenceMapper mapper) {
        this.entityManager = entityManager;
        this.mapper = mapper;
    }

    @Override
    @Transactional // Asegura la gestión de la transacción
    public DataPage<AdministrativeDivision> listAdministrativeDivision(Integer parentId) {
    	try {
    		// 1. Definición de la consulta nativa
            Query query = entityManager.createNativeQuery("EXEC ref.usp_get_division_children :parentId");
            // 2. Seteo de parámetros

            query.setParameter("parentId", parentId); //@parentId = 1

            // 3. Obtención y mapeo de resultados
            @SuppressWarnings("unchecked")
            List<Object[]> rows = query.getResultList();
         // Estándar DataPage: Si es un registro exitoso, el total es el tamaño de la lista (normalmente 1)
            
            if (rows == null || rows.isEmpty()) {
            	return new DataPage<>(java.util.Collections.emptyList(), 0);
            }
            
            return new DataPage<>(mapper.fromRows(rows), rows.size());
    } catch (PersistenceException e) {
            // Captura errores de SQL Server (RAISERROR / THROW)
            String rootMsg = e.getCause() != null ? e.getCause().getMessage() : e.getMessage();
            throw new PersistenceAdapterException("Error en base de datos: " + rootMsg, e, 409);

    } catch (Exception e) {
        // Pasamos 'e' como tercer argumento para mantener la causa raíz
        throw new PersistenceAdapterException("El servicio no está disponible actualmente.", e, 500);
    }
    	
    }
}
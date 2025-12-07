package com.mx.ApiRestComedor.Dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mx.ApiRestComedor.model.Meseros;

public interface MeserosDao extends JpaRepository<Meseros, Integer>{
	// Verifica si existe un mesero con nombre completo (case-insensitive)
    @Query("SELECT CASE WHEN COUNT(m) > 0 THEN true ELSE false END " +
           "FROM Meseros m " +
           "WHERE UPPER(TRIM(m.nombre)) = UPPER(TRIM(:nombre)) " +
           "AND UPPER(TRIM(m.app)) = UPPER(TRIM(:app)) " +
           "AND UPPER(TRIM(m.apm)) = UPPER(TRIM(:apm))")
    boolean existsNombreCompletoCI(@Param("nombre") String nombre,
                                   @Param("app") String app,
                                   @Param("apm") String apm);

    Optional<Meseros> findByNombre(String nombre);

    // Verifica duplicados exactos
    @Query("SELECT CASE WHEN COUNT(m) > 0 THEN true ELSE false END " +
           "FROM Meseros m " +
           "WHERE m.nombre = :nombre AND m.app = :app AND m.apm = :apm")
    boolean existsByNombreAndAppAndApm(@Param("nombre") String nombre,
                                       @Param("app") String app,
                                       @Param("apm") String apm);

    // Verifica duplicados excluyendo un id específico
    @Query("SELECT CASE WHEN COUNT(m) > 0 THEN true ELSE false END " +
           "FROM Meseros m " +
           "WHERE m.nombre = :nombre AND m.app = :app AND m.apm = :apm AND m.id <> :id")
    boolean existsByNombreAndAppAndApmAndIdNot(@Param("nombre") String nombre,
                                               @Param("app") String app,
                                               @Param("apm") String apm,
                                               @Param("id") Integer id);
}
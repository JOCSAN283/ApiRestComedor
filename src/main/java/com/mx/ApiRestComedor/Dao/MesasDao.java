package com.mx.ApiRestComedor.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mx.ApiRestComedor.model.Mesas;

public interface MesasDao extends JpaRepository<Mesas, Integer>{
	
	boolean existsByNumMesa(Integer numMesa);
    boolean existsByNumMesaAndIdNot(Integer numMesa, Integer id);
    
    // para ver que exista la mesa
    @Query(" SELECT COUNT(m) > 0 FROM Mesas m WHERE m.numMesa = :numMesa")
    boolean existsNumMesa(@Param("numMesa") Integer numMesa);

    // para ver si el numero de mesa existe en otra
    @Query(" SELECT COUNT(m) > 0 FROM Mesas m WHERE m.numMesa = :numMesa AND m.id <> :id")
    boolean existsNumMesaExcluyendoId(@Param("numMesa") Integer numMesa,
                                      @Param("id") Integer id);

}

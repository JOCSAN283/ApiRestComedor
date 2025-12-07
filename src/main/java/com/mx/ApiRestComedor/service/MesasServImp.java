package com.mx.ApiRestComedor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.Dao.MesasDao;
import com.mx.ApiRestComedor.model.Mesas;
import com.mx.ApiRestComedor.model.Meseros;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

	
	@Service
	public class MesasServImp {

	    @Autowired
	    private MesasDao mesasDao;

	    @PersistenceContext
	    private EntityManager em;

	    // Mostrar todas las mesas
	    @Transactional(readOnly = true)
	    public List<Mesas> mostrar() {
	        return mesasDao.findAll();
	    }

	    // Buscar por id
	    public Mesas buscarXid(Integer id) {
	        return mesasDao.findById(id).orElse(null);
	    }

	    // Guardar nueva mesa con validaciones
	    @Transactional
	    public String guardar(Mesas mesa) {
	        if (mesa.getId() == null || mesa.getNumMesa() == null || mesa.getMesero() == null) {
	            return "Datos incompletos para guardar mesa";
	        }

	        if (mesasDao.existsById(mesa.getId())) {
	            return "El ID_MESA ya existe";
	        }

	        if (mesasDao.existsNumMesa(mesa.getNumMesa())) {
	            return "El NUM_MESA ya existe";
	        }

	        Meseros mesero = em.find(Meseros.class, mesa.getMesero().getId());
	        if (mesero == null) {
	            return "El ID_MESERO no existe";
	        }

	        mesa.setMesero(mesero);
	        mesasDao.save(mesa);
	        return "OK";
	    }

	    // Editar mesa existente con validaciones
	    @Transactional
	    public String editar(Mesas mesa) {
	        Mesas existente = buscarXid(mesa.getId());
	        if (existente == null) {
	            return "No existe la mesa con id: " + mesa.getId();
	        }

	        if (mesasDao.existsNumMesaExcluyendoId(mesa.getNumMesa(), mesa.getId())) {
	            return "Ya existe otra mesa con el número " + mesa.getNumMesa();
	        }

	        if (mesa.getMesero() == null || em.find(Meseros.class, mesa.getMesero().getId()) == null) {
	            return "El mesero asignado no existe";
	        }

	        mesasDao.save(mesa);
	        return "OK";
	    }

	    // Actualizar mesa con validaciones
	    @Transactional
	    public String actualizar(Mesas mesa) {
	        if (mesa.getId() == null) {
	            return "ID_MESA requerido para actualizar";
	        }

	        Mesas actual = em.find(Mesas.class, mesa.getId());
	        if (actual == null) {
	            return "No existe la mesa con ID: " + mesa.getId();
	        }

	        if (mesa.getNumMesa() == null) {
	            return "NUM_MESA es obligatorio";
	        }

	        if (mesasDao.existsNumMesaExcluyendoId(mesa.getNumMesa(), mesa.getId())) {
	            return "Ya existe otra mesa con ese NUM_MESA";
	        }

	        Meseros mesero = em.find(Meseros.class, mesa.getMesero().getId());
	        if (mesero == null) {
	            return "El ID_MESERO no existe";
	        }

	        actual.setNumMesa(mesa.getNumMesa());
	        actual.setNumSillas(mesa.getNumSillas());
	        actual.setMesero(mesero);

	        mesasDao.save(actual);
	        return "OK";
	    }

	    // Eliminar mesa con validación
	    @Transactional
	    public String eliminar(Integer id) {
	        Mesas existente = buscarXid(id);
	        if (existente == null) {
	            return "No existe la mesa con id: " + id;
	        }
	        mesasDao.deleteById(id);
	        return "OK";
	    }
}
	
	


package com.mx.ApiRestComedor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestComedor.Dao.MeserosDao;
import com.mx.ApiRestComedor.model.Meseros;

@Service
public class MeseroServImp {
	
	
	
	@Autowired
    private MeserosDao meserosDao;

    // Mostrar todos los meseros
    @Transactional(readOnly = true)
    public List<Meseros> mostrar() {
        return meserosDao.findAll();
    }

    // Guardar con validaciones
    @Transactional
    public Meseros guardar(Meseros mesero) {
        if (mesero.getId() == null) {
            System.out.println("El ID es obligatorio");
            return null;
        }
        if (meserosDao.existsById(mesero.getId())) {
            System.out.println("El ID ya existe, elige otro");
            return null;
        }

        // Normaliza nombre y apellidos
        String nombre = normalize(mesero.getNombre());
        String app    = normalize(mesero.getApp());
        String apm    = normalize(mesero.getApm());

        if (meserosDao.existsNombreCompletoCI(nombre, app, apm)) {
            System.out.println("El nombre completo ya existe, elige otro");
            return null;
        }

        mesero.setNombre(nombre);
        mesero.setApp(app);
        mesero.setApm(apm);

        return meserosDao.save(mesero);
    }

    private String normalize(String s) {
        if (s == null) return null;
        return s.trim().replaceAll("\\s+", " ");
    }

    // Buscar por id
    public Meseros buscarXid(Integer id) {
        return meserosDao.findById(id).orElse(null);
    }

    // Editar mesero existente
    @Transactional
    public boolean editar(Meseros mesero) {
        Meseros existente = buscarXid(mesero.getId());
        if (existente != null) {
            // Validar duplicados al editar
            if (meserosDao.existsByNombreAndAppAndApmAndIdNot(
                    mesero.getNombre(), mesero.getApp(), mesero.getApm(), mesero.getId())) {
                System.out.println("Ya existe otro mesero con ese nombre completo");
                return false;
            }

            existente.setNombre(normalize(mesero.getNombre()));
            existente.setApp(normalize(mesero.getApp()));
            existente.setApm(normalize(mesero.getApm()));
            meserosDao.save(existente);
            return true;
        }
        return false;
    }

    // Eliminar mesero
    @Transactional
    public boolean eliminar(Integer id) {
        Meseros existente = buscarXid(id);
        if (existente != null) {
            meserosDao.deleteById(id);
            return true;
        }
        return false;
    }
}


package com.mycompany.proyectospringboot.service;

import com.mycompany.proyectospringboot.model.Ra;
import com.mycompany.proyectospringboot.repository.RaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service 
public class RaService {

    @Autowired
    private RaRepository repositorio; 

    // 1. Listar todas las materias
    public List<Ra> listarTodas() {
        return repositorio.findAll();
    }

    // 2. Buscar una materia por ID
    public Optional<Ra> buscarPorId(Integer id) {
        return repositorio.findById(id);
    }

    // 3. Guardar una materia 
    public Ra guardar(Ra ra) {
        return repositorio.save(ra);
    }

    // 4. Eliminar una materia
    public void eliminar(Integer id) {
        repositorio.deleteById(id);
    }
}
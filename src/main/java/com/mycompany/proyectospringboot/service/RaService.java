package com.mycompany.proyectospringboot.service;

import com.mycompany.proyectospringboot.model.Ra;
import com.mycompany.proyectospringboot.repository.RaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // Importante: Indica a Spring que esto contiene la lógica de negocio
public class RaService {

    @Autowired
    private RaRepository repositorio; // Inyectamos el repositorio para hablar con la BD

    // 1. Listar todas las materias
    public List<Ra> listarTodas() {
        return repositorio.findAll();
    }

    // 2. Buscar una materia por ID
    // Usamos Optional porque puede que el ID no exista
    public Optional<Ra> buscarPorId(Integer id) {
        return repositorio.findById(id);
    }

    // 3. Guardar una materia (sirve para crear y para actualizar)
    public Ra guardar(Ra ra) {
        return repositorio.save(ra);
    }

    // 4. Eliminar una materia
    public void eliminar(Integer id) {
        repositorio.deleteById(id);
    }
}
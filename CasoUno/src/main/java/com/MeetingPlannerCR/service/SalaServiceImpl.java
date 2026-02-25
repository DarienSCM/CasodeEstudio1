
package com.MeetingPlannerCR.service;

import com.MeetingPlannerCR.model.Sala;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class SalaServiceImpl implements SalaService {
    // Lista que funciona como base de datos en memoria
    private List<Sala> listaSalas = new ArrayList<>();
    private Long proximoId = 1L;

    public SalaServiceImpl() {
        // DATOS QUEMADOS: Inicializamos salas para las pruebas
        guardar(new Sala(null, "Sala Volcán Arenal", 15));
        guardar(new Sala(null, "Cabina de Enfoque Irazú", 2));
        guardar(new Sala(null, "Centro de Innovación", 40));
    }

    @Override
    public List<Sala> listarTodas() {
        return listaSalas;
    }

    @Override
    public void guardar(Sala sala) {
        if (sala.getId() == null) {
            sala.setId(proximoId++);
        }
        listaSalas.add(sala);
    }

    @Override
    public Sala buscarPorId(Long id) {
        return listaSalas.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}

package com.MeetingPlannerCR.service;

import com.MeetingPlannerCR.model.Reunion;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReunionServiceImpl implements ReunionService {
   
    private List<Reunion> listaReuniones = new ArrayList<>();
    private Long proximoId = 1L;

    @Override
    public List<Reunion> listarTodas() {
        return listaReuniones; 
    }

    @Override
    public void guardar(Reunion reunion) {
        if (reunion.getId() == null) {
            reunion.setId(proximoId++); 
        }
        listaReuniones.add(reunion); 
    }
}
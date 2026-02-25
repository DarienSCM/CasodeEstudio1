
package com.MeetingPlannerCR.service;

import com.MeetingPlannerCR.model.Sala;
import java.util.List;

public interface SalaService {
    public List<Sala> listarTodas();
    public void guardar(Sala sala);
    public Sala buscarPorId(Long id);
}

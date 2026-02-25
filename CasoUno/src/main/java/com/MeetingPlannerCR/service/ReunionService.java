
package com.MeetingPlannerCR.service;

import com.MeetingPlannerCR.model.Reunion;
import java.util.List;

public interface ReunionService {
    public List<Reunion> listarTodas(); 
    public void guardar(Reunion reunion); 
}


package com.MeetingPlannerCR.model;


import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reunion {
    private Long id;
    private String titulo; 
    private LocalDate fecha; 
    private String hora; 
    private Long salaId; 
}

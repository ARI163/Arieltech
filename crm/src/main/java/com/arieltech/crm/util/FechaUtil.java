package com.arieltech.crm.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FechaUtil {

    // Obtener la fecha actual 
    public static String obtenerFechaActual() {
        LocalDate fechaActual = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fechaActual.format(formatter);
    }
    
// Formatear la fecha a un formato específico
    public static String formatearFecha(LocalDate fecha, String formato) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(formato);
        return fecha.format(formatter);
    }
}

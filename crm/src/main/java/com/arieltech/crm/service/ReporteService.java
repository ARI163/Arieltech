
package com.arieltech.crm.service;

import java.util.List;
import com.arieltech.crm.model.Cliente;
import com.arieltech.crm.model.Proyecto;

public class ReporteService {

    public void generarReporteProyectos(List<Cliente> clientes) {
        System.out.println("=== REPORTE DE PROYECTOS ===");

        for (Cliente c : clientes) {
            System.out.println("Cliente: " + c.getNombre());

            for (Proyecto p : c.getProyectos()) {
                System.out.println(" - " + p.getNombreProyecto() + " $" + p.getPrecio());
            }
        }
    }

    public void generarReporteClientes(List<Cliente> clientes) {
        System.out.println("=== REPORTE DE CLIENTES ===");

        for (Cliente c : clientes) {
            System.out.println("Cliente: " + c.getNombre());
        }
    }
}


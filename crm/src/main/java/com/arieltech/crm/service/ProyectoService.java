
package com.arieltech.crm.service;

import com.arieltech.crm.model.Cliente;
import com.arieltech.crm.model.Proyecto;

public class ProyectoService {

    public void agregarProyecto(Cliente cliente, Proyecto proyecto) {
        cliente.agregarProyecto(proyecto);
    }
}
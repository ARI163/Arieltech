
package com.arieltech.crm.service;

import java.util.ArrayList;
import java.util.List;
import com.arieltech.crm.model.Cliente;

public class ClienteService {

    private List<Cliente> clientes = new ArrayList<>();

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public List<Cliente> obtenerClientes() {
        return clientes;
    }
}
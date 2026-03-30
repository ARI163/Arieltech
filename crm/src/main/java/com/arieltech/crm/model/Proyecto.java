
package com.arieltech.crm.model;

import jakarta.persistence.*;

@Entity
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombreProyecto;
    private double precio;

    @ManyToOne
    private Cliente cliente;

    // getters y setters
}
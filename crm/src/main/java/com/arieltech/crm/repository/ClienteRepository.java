
package com.arieltech.crm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.arieltech.crm.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
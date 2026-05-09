package com.micros.clients.clientes;

import java.util.List;

public interface clienteService {
    List<cliente> findAll();

    cliente findById(Long id);

    cliente save(cliente cliente);

}
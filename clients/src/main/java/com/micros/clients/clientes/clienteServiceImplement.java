package com.micros.clients.clientes;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
class clienteServiceImplement implements clienteService {
    private final clienteRepository Clienterepository;

    public List<cliente> findAll() {
        return Clienterepository.findAll();
    }

    public cliente findById(Long id) {
        return Clienterepository.findById(id).orElse(null);
    }

    public cliente save(cliente categoria) {
        return Clienterepository.save(categoria);
    }

}
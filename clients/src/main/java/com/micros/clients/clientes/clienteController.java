package com.micros.clients.clientes;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin("*")
@RequiredArgsConstructor
public class clienteController {

    private final clienteService ClientS;

    @GetMapping()
    public List<cliente> findAll(){
        return ClientS.findAll();
    }

    @GetMapping("/{id}")
    public cliente findById(@PathVariable Long id) {
        return ClientS.findById(id);
    }

    @PostMapping
    public cliente save(@RequestBody cliente cliente) {
        return ClientS.save(cliente);
    }
}
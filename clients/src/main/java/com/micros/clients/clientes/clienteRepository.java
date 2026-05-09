package com.micros.clients.clientes;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import io.micrometer.common.lang.NonNull;

public interface clienteRepository

        extends JpaRepository<cliente, Long> {
    @NonNull
    List<cliente> findAll();

    @NonNull
    java.util.Optional<cliente> findById(@NonNull Long id);

    @NonNull
    <S extends cliente> S save(@NonNull S entity);

}
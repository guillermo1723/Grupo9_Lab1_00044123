package com.example.umbrelalabo1ncapas.service;

import com.example.umbrelalabo1ncapas.model.Bow;
import com.example.umbrelalabo1ncapas.repository.BowRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BowService {

    private final BowRepository repository;

    // DI por constructor (Spring + Lombok compatible)
    public BowService(BowRepository repository) {
        this.repository = repository;
    }

    public List<Bow> filtrarPorVirus(String virus) {
        return repository.findAll().stream()
                .filter(b -> b.getVirusBase().equalsIgnoreCase(virus))
                .collect(Collectors.toList());
    }

    public List<Bow> filtrarPorEstado(String estado) {
        return repository.findAll().stream()
                .filter(b -> b.getEstado().equalsIgnoreCase(estado))
                .collect(Collectors.toList());
    }

    public List<String> virusActivosSinRepetir() {
        return repository.findAll().stream()
                .filter(b -> b.getEstado().equalsIgnoreCase("En libertad"))
                .map(Bow::getVirusBase)
                .distinct()
                .collect(Collectors.toList());
    }
}

package org.formation.service;

import jakarta.annotation.PostConstruct;
import org.formation.entity.Coffee;
import org.formation.repository.CoffeeRepository;

import java.util.List;
import java.util.Optional;

public class CoffeeServiceImpl implements CoffeeService {
    private CoffeeRepository repository;

    public CoffeeServiceImpl(CoffeeRepository repository){
        this.repository = repository;
    }

    @PostConstruct
    void initDb(){
        repository.saveAll(List.of(
                new Coffee("Espresso",44),
                new Coffee("Latte",49),
                new Coffee("Robusta",43)
        ));

    }

    @Override
    public List<Coffee> allCoffees() {
        return repository.findAll();
    }

    @Override
    public Optional<Coffee> getCoffee(long id) {
        return Optional.empty();
    }
}

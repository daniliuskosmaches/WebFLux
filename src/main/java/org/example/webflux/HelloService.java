package org.example.webflux;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Service
public class HelloService {
    private final Repository repository;
    public HelloService(Repository repository) {
        this.repository = repository;
    }

@Transactional
    public Mono<Entity> hello(int id) {
        return repository.findById(id);

    }


}

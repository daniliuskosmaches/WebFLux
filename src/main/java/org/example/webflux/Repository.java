package org.example.webflux;
@org.springframework.stereotype.Repository
interface Repository extends org.springframework.data.repository.reactive.ReactiveCrudRepository<Entity, Integer>{

}

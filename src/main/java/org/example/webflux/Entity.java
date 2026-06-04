package org.example.webflux;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.*;
@Table("id")
public class Entity {
    @Id
    private int id;
}

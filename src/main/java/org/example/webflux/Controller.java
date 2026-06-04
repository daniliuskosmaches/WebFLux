package org.example.webflux;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class Controller {
    private final UserDto userDto;
    private final HelloService service;
    @Autowired
    public Controller(UserDto userDto, HelloService service) {
        this.service = service;
        this.userDto = userDto;
    }

    @GetMapping("/user")
    public Mono<UserDto> getUser(UserDto userdto) {
        return service.hello(userdto.getId()).map(entity -> userDto);

    }


}

package ru.netology.bootauthorization;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ru.netology.bootauthorization.controller.AuthorizationController;
import ru.netology.bootauthorization.repository.UserRepository;
import ru.netology.bootauthorization.service.AuthorizationService;

@SpringBootApplication
public class BootauthorizationApplication {

    public static void main(String[] args) {
        SpringApplication.run(BootauthorizationApplication.class, args);
    }

    @Bean
    public UserRepository userRepository(){
        return new UserRepository();
    }

    @Bean
    public AuthorizationService authorizationService(UserRepository userRepository){
        return new AuthorizationService(userRepository);
    }

    @Bean
    public AuthorizationController authorizationController(AuthorizationService authorizationService){
        return new AuthorizationController(authorizationService);
    }

}

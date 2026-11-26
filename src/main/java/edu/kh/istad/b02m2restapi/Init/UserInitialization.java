package edu.kh.istad.b02m2restapi.Init;


import edu.kh.istad.b02m2restapi.model.User;
import edu.kh.istad.b02m2restapi.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
@Slf4j
public class UserInitialization {

    private final UserRepository userRepository;

    public UserInitialization(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostConstruct
    void init() {
        log.info("Initializing User Data.....");
        User user1 = new User();
        user1.setUsername("admin");
        user1.setName("John Doe");
        user1.setPassword("Heyyyyy!!");
        user1.setIsActive(true);
        if (userRepository.count() == 0) {
            userRepository.save(user1);
        }
    }
}

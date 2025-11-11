package com.webclient.webclientcontroller;

import com.example.demo.user.controller.CreateUserDTO;
import com.example.demo.user.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Collections;

@RestController
@RequestMapping("user-client")
public class UserClient {
    public static final Logger LOGGER = LoggerFactory.getLogger(UserClient.class);
    private final String USER_PATH = "http://localhost:8080/user/";
    WebClient webClient = WebClient.builder()
            .baseUrl("http://localhost:8080")
            .defaultCookie("cookieKey", "cookieValue")
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .defaultUriVariables(Collections.singletonMap("url", "http://localhost:8080"))
            .build();
    @Autowired
    private WebClient.Builder webClientBuilder;

    public ResponseEntity<User> getUserById(String id) {
        ClientResponse clientResponse = webClientBuilder.build()
                .get()
                .uri(USER_PATH + id)
                .exchange()
                .block();
        return clientResponse.toEntity(User.class).block();
    }

    public ResponseEntity<String> postUser(CreateUserDTO userDTO) {
        ClientResponse clientResponse = webClientBuilder.build()
                .post()
                .uri(USER_PATH)
                .body(BodyInserters.fromPublisher(Mono.just(userDTO), CreateUserDTO.class))
                .exchange()
                .block();
        return clientResponse.toEntity(String.class).block();
    }
}

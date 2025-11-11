package com.example.demo.integration;

import com.example.demo.DemoApplication;
import com.example.demo.user.controller.UserController;
import com.example.demo.user.model.User;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClient.RequestBodySpec;
import org.springframework.web.reactive.function.client.WebClient.RequestHeadersSpec;
import org.springframework.web.reactive.function.client.WebClient.ResponseSpec;
import org.springframework.web.reactive.function.client.WebClient.UriSpec;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

import java.nio.charset.StandardCharsets;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

//@SpringBootTest(classes = DemoApplication.class, webEnvironment = WebEnvironment.RANDOM_PORT)
@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = WebEnvironment.MOCK, classes = DemoApplication.class)
@AutoConfigureMockMvc
public class UserWebClientTest {
    private final String USER_PATH = "http://localhost:8080/user/";
//    @Autowired
//    private WebClient webClient;
    @Autowired
    private UserController userController;

    private final WebTestClient webClient = WebTestClient.bindToController(userController).build();

    private WebClient.Builder builder = WebClient.builder();

//    private static ReactorClientHttpConnector httpConnector() {
//        HttpClient httpClient = HttpClient
//                .create()
//                .wiretap(true);
//        return new ReactorClientHttpConnector(httpClient);
//    }

    @Test
    private void getUserByExistentId(){
//        ResponseEntity<?> response = builder.build()
//                .get()
//                .uri(USER_PATH + "6")
//                .retrieve()
//                .bodyToMono(ResponseEntity.class)
//                .block();
        WebTestClient.ResponseSpec response = webClient.get()
                        .uri(USER_PATH + "6")
                        .exchange()
                .expectStatus()
                .isAccepted();
        assertNotNull(response);
    }

//    @Test
//    private void getUserByExistentId() {
//        webClient = WebClient.builder()
//                .baseUrl(USER_PATH)
//                .clientConnector(httpConnector())
//                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .build();
////        ResponseEntity<?> response = webClient.get()
////                .retrieve()
////                .bodyToMono(ResponseEntity.class)
////                .block();
////        assertTrue()
//        UriSpec<RequestBodySpec> uriSpec = webClient.method(HttpMethod.GET);
//        RequestBodySpec bodySpec = uriSpec.uri("{id}", 6);
//        //RequestHeadersSpec
//        ResponseSpec responseSpec = bodySpec.header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//                .accept(MediaType.APPLICATION_JSON)
//                .acceptCharset(StandardCharsets.UTF_8)
//                .ifNoneMatch("*")
//                .retrieve();
//        Mono<String> response = bodySpec.header()
//
//    }
}

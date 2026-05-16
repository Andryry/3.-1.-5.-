package com.example.demo;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class RestTemplateApp {

    private static final String URL = "http://94.198.50.185:7081/api/users";

    public static void main(String[] args) {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        ResponseEntity<String> getResponse = restTemplate.exchange(URL, HttpMethod.GET, null, String.class);
        String sessionId = getResponse.getHeaders().getFirst(HttpHeaders.SET_COOKIE);
        headers.add(HttpHeaders.COOKIE, sessionId);


        User newUser = new User(3L, "James", "Brown", (byte) 25);
        HttpEntity<User> postEntity = new HttpEntity<>(newUser, headers);

        ResponseEntity<String> postResponse = restTemplate.exchange(URL, HttpMethod.POST, postEntity, String.class);
        String part1 = postResponse.getBody();

        newUser.setName("Thomas");
        newUser.setLastName("Shelby");
        HttpEntity<User> putEntity = new HttpEntity<>(newUser, headers);

        ResponseEntity<String> putResponse = restTemplate.exchange(URL, HttpMethod.PUT, putEntity, String.class);
        String part2 = putResponse.getBody();

        HttpEntity<Void> deleteEntity = new HttpEntity<>(headers);

        ResponseEntity<String> deleteResponse = restTemplate.exchange(URL + "/3", HttpMethod.DELETE, deleteEntity, String.class);
        String part3 = deleteResponse.getBody();

        String finalCode = part1 + part2 + part3;
        System.out.println("Итоговый код (" + finalCode.length() + " символов): " + finalCode);
    }
}
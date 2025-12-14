package com.urlShortner.controller;


import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/url-shortner")
public class UrlController {

    @GetMapping
    public ResponseEntity<String> shortURL(@RequestParam String url){

    }
}

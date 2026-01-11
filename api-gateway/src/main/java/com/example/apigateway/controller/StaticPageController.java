package com.example.apigateway.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@RestController
public class StaticPageController {

    @Autowired
    private ResourceLoader resourceLoader;

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> getIndex() {
        return Mono.fromCallable(() -> getFileContent("classpath:static/index.html"));
    }

    @GetMapping(value = "/index.html", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> getIndexHtml() {
        return Mono.fromCallable(() -> getFileContent("classpath:static/index.html"));
    }

    @GetMapping(value = "/exchange.html", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> getExchange() {
        return Mono.fromCallable(() -> getFileContent("classpath:static/exchange.html"));
    }

    @GetMapping(value = "/conversion.html", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> getConversion() {
        return Mono.fromCallable(() -> getFileContent("classpath:static/conversion.html"));
    }

    private String getFileContent(String resourcePath) throws IOException {
        return new String(Files.readAllBytes(
                Paths.get(resourceLoader.getResource(resourcePath).getURI())
        ));
    }
}


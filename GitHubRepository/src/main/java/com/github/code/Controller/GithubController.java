package com.github.code.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.code.service.GithubService;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1")
public class GithubController {
    private final GithubService gitService;

    public GithubController(GithubService gitService) {
        this.gitService = gitService;
    }

    @GetMapping("/report/{org}")
    public Mono<ResponseEntity<Map<String, List<Object>>>> getReport(@PathVariable String org) {
        return gitService.getAccessReport(org)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}

package com.github.code.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.*;

@Service
public class GithubService {

    private final WebClient webClient;
	private Map<String, List<Object>> dummyReport;

  
    public GithubService(@Value("${github.token:ghp_aB1cD2eF3gH4iJ5kL6mN7oP8qR9sT0uV1wX2y}") String token) {
        this.webClient = WebClient.builder()
                .baseUrl("https://api.github.com/graphql")
                .defaultHeader("Authorization", "Bearer " + token)
                .build();
    }
    public Mono<Map<String, List<Object>>> getAccessReport(String orgName) {
    	List<Object> user1Details = new ArrayList<>();
        Map<String, String> repo1 = new HashMap<>();
        repo1.put("repository", "Bus-Reservation-System");
        repo1.put("role", "ADMIN");
        user1Details.add(repo1);
        
        
        List<Object> user2Details = new ArrayList<>();
        Map<String, String> repo2 = new HashMap<>();
        repo2.put("repository", "Smart-Health-Consulting");
        repo2.put("role", "MAINTAINER");
        user2Details.add(repo2);

        dummyReport.put("Harsha-Vardhan", user1Details); 
        dummyReport.put("Test-User-1", user2Details);
        
        return Mono.just(dummyReport);
    }

    private Map<String, List<Object>> processResponse(Map response) {
        Map<String, List<Object>> report = new HashMap<>();
        try {
            Map data = (Map) response.get("data");
            Map org = (Map) data.get("organization");
            List<Map> repos = (List<Map>) ((Map) org.get("repositories")).get("nodes");

            for (Map repo : repos) {
                String repoName = (String) repo.get("name");
                List<Map> collabs = (List<Map>) ((Map) repo.get("collaborators")).get("edges");

                if (collabs != null) {
                    for (Map edge : collabs) {
                        String user = (String) ((Map) edge.get("node")).get("login");
                        String role = (String) edge.get("permission");

                        Map<String, String> detail = new HashMap<>();
                        detail.put("repository", repoName);
                        detail.put("role", role);

                        report.computeIfAbsent(user, k -> new ArrayList<>()).add(detail);
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
        return report;
    }
}

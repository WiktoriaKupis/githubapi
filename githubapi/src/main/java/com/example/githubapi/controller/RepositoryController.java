package com.example.githubapi.controller;

import com.example.githubapi.model.RepositoryResponse;
import com.example.githubapi.service.GithubService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/repositories")
public class RepositoryController {

    private final GithubService githubService;

    public RepositoryController(GithubService githubService) {
        this.githubService = githubService;
    }

    @GetMapping("/{username}")
    public List<RepositoryResponse> getRepositories(@PathVariable String username) {
        return githubService.getRepositories(username);
    }
}
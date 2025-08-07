package com.example.githubapi.service;

import com.example.githubapi.client.GithubClient;
import com.example.githubapi.model.RepositoryResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GithubService {

    private final GithubClient githubClient;

    public GithubService(GithubClient githubClient) {
        this.githubClient = githubClient;
    }

    public List<RepositoryResponse> getRepositories(String username) {
        return githubClient.fetchRepositories(username);
    }
}
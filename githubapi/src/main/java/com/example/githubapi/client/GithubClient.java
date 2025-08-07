package com.example.githubapi.client;

import com.example.githubapi.exception.UserNotFoundException;
import com.example.githubapi.model.BranchResponse;
import com.example.githubapi.model.RepositoryResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GithubClient {

    private final WebClient webClient;

    public GithubClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://api.github.com").build();
    }

    public List<RepositoryResponse> fetchRepositories(String username) {
        try {
            var repos = webClient.get()
                    .uri("/users/{username}/repos", username)
                    .retrieve()
                    .bodyToFlux(GithubRepo.class)
                    .collectList()
                    .block();

            assert repos != null;
            return repos.stream()
                    .filter(repo -> !repo.isFork())
                    .map(repo -> new RepositoryResponse(
                            repo.getName(),
                            repo.getOwner().getLogin(),
                            fetchBranches(repo.getOwner().getLogin(), repo.getName())))
                    .collect(Collectors.toList());

        } catch (WebClientResponseException.NotFound e) {
            throw new UserNotFoundException("User not found");
        }
    }

    private List<BranchResponse> fetchBranches(String owner, String repo) {
        var branches = webClient.get()
                .uri("/repos/{owner}/{repo}/branches", owner, repo)
                .retrieve()
                .bodyToFlux(GithubBranch.class)
                .collectList()
                .block();

        assert branches != null;
        return branches.stream()
                .map(b -> new BranchResponse(b.getName(), b.getCommit().getSha()))
                .collect(Collectors.toList());
    }

    // DTO klasy wewnętrzne (do deserializacji odpowiedzi z GitHuba)
    private static class GithubRepo {
        private String name;
        private boolean fork;
        private Owner owner;

        public String getName() { return name; }
        public boolean isFork() { return fork; }
        public Owner getOwner() { return owner; }

        private static class Owner {
            private String login;

            public String getLogin() { return login; }
        }
    }

    private static class GithubBranch {
        private String name;
        private Commit commit;

        public String getName() { return name; }
        public Commit getCommit() { return commit; }

        private static class Commit {
            private String sha;

            public String getSha() { return sha; }
        }
    }
}
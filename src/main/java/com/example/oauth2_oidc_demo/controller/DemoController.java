package com.example.oauth2_oidc_demo.controller;

import org.springframework.core.io.Resource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class DemoController {

    @GetMapping("/")
    public Map<String, Object> userInfo(
            @AuthenticationPrincipal OidcUser oidcUser,
            @RegisteredOAuth2AuthorizedClient("keycloak") OAuth2AuthorizedClient authorizedClient) {

        return Map.of(
                "username", oidcUser.getPreferredUsername(),
                "email", oidcUser.getEmail(),
                "oidc_id_token", oidcUser.getIdToken().getTokenValue(),
                "oauth2_access_token", authorizedClient.getAccessToken().getTokenValue()
        );
    }

    @GetMapping(value = "/login", produces = MediaType.TEXT_HTML_VALUE)
    public Resource loginPage(@Value("classpath:static/login.html") Resource loginHtml) {
        return loginHtml;
    }


    @GetMapping("/profile")
    public Map<String, Object> profile(
            @AuthenticationPrincipal OidcUser oidcUser,
            @RegisteredOAuth2AuthorizedClient("keycloak") OAuth2AuthorizedClient client) {

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("name", oidcUser.getFullName());
        response.put("username", oidcUser.getPreferredUsername());
        response.put("email", oidcUser.getEmail());
        response.put("provider", client.getClientRegistration().getRegistrationId());
        response.put("providerSubject", oidcUser.getSubject());
        response.put("scopesGranted", client.getAccessToken().getScopes());
        response.put("idTokenClaims", oidcUser.getClaims()); // Shows decoded ID token fields!

        return response;
    }
}
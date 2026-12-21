package com.example.oauth2_oidc_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class Oauth2OidcDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(Oauth2OidcDemoApplication.class, args);
	}

}
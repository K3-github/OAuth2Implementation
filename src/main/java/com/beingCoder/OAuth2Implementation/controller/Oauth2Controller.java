package com.beingCoder.OAuth2Implementation.controller;

import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Oauth2Controller {

    @GetMapping("/public")
    public String publicApi(){
        return "This is a public API";
    }
    @GetMapping("/private")
    public String privateApi(OAuth2AuthenticationToken token){
        return "Congratulations! You have been Authenticated as "+ token.getPrincipal().getAttribute("email");
    }
}

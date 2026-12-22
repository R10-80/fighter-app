package org.home.controller;

import io.kubernetes.client.openapi.ApiException;
import org.home.service.FighterService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/fighter-app")
public class FighterController {

    private FighterService fighterService;

    public FighterController(FighterService fighterService) {
        this.fighterService = fighterService;
    }

    @GetMapping("resolve")
    @ResponseStatus(HttpStatus.OK)
    public String getNarutoResolve() {
        return "Naruto is the best!";
    }

    @GetMapping("k8")
    @ResponseStatus(HttpStatus.OK)
    public String getK8PodDetails() throws IOException, ApiException {
        return fighterService.getK8PodDetails();
    }

}

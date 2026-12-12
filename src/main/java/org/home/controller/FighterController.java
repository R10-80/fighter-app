package org.home.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fighter-app")
public class FighterController {

    @GetMapping("resolve")
    @ResponseStatus(HttpStatus.OK)
    public String getNarutoResolve() {
        return "Naruto is the best!";
    }

}

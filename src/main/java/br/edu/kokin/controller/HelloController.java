package br.edu.kokin.controller;

import br.edu.kokin.dto.CustomerDTO;
import br.edu.kokin.dto.ResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping("/{name}")
    public String hello(@PathVariable() String name) {
        return "Seja bem vindo" + name;
    }

}
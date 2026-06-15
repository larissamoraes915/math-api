package com.example.math_api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/math")
public class MathController {

    @RequestMapping(value = "/add", method = {RequestMethod.GET, RequestMethod.POST})
    public double add(@RequestParam double a, @RequestParam double b) {
        return a + b;
    }

    @RequestMapping(value = "/subtract", method = {RequestMethod.GET, RequestMethod.POST})
    public double subtract(@RequestParam double a, @RequestParam double b) {
        return a - b;
    }

    @RequestMapping(value = "/multiply", method = {RequestMethod.GET, RequestMethod.POST})
    public double multiply(@RequestParam double a, @RequestParam double b) {
        return a * b;
    }

    @RequestMapping(value = "/divide", method = {RequestMethod.GET, RequestMethod.POST})
    public double divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Divisão por zero não é permitida.");
        }
        return a / b;
    }

    @RequestMapping(value = "/exponentiate", method = {RequestMethod.GET, RequestMethod.POST})
    public double exponentiate(@RequestParam double base, @RequestParam double exponent) {
        return Math.pow(base, exponent);
    }
}
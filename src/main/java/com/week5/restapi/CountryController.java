package com.week5.restapi;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/country")
public class CountryController {

    private final CountryService service;

    public CountryController(CountryService service) {
        this.service = service;
    }

    @GetMapping("/{code}")
    public Countries getCountry(@PathVariable String code) {
        return service.getCountryByCode(code);
    }
}

package com.week5.restapi;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CountryService {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://topups.reloadly.com/countries/";

    public Countries getCountryByCode(String code) {
        String url = BASE_URL + code.toUpperCase();
        return restTemplate.getForObject(url, Countries.class);
    }
}

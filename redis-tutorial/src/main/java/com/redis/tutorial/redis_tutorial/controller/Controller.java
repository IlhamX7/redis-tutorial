package com.redis.tutorial.redis_tutorial.controller;

import com.redis.tutorial.redis_tutorial.model.Country;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;

@RestController
public class Controller {

    private HashOperations<String, Integer, Country> objectHashOperations =null;

    public Controller(RedisTemplate<String, Country> rt)
    {
        this.objectHashOperations = rt.opsForHash();
    }

    @PostMapping("/country")
    public String addCountry(@RequestBody Country country)
    {
        objectHashOperations.put("COUNTRIES",country.getNo(), country);
        return "Country added successfully";
    }

    @GetMapping("/countries")
    public Collection<Country> getCountries()
    {
        Map<Integer, Country> countries = objectHashOperations.entries("COUNTRIES");
        Collection<Country> values = countries.values();
        return values;
    }

    @GetMapping("/country/{no}")
    public Country getCountry(@PathVariable("no") Integer no)
    {
        return objectHashOperations.get("COUNTRIES", no);
    }

    @DeleteMapping("/country/{no}")
    public String deleteCountry(@PathVariable("no") Integer no)
    {
        objectHashOperations.delete("COUNTRIES",no);
        return "Country deleted successfully";
    }

    @PutMapping("/country")
    public String updateCountry(@RequestBody Country country) {
        objectHashOperations.put("COUNTRIES", country.getNo(), country);
        return "Country updated successfully";
    }
}

package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("api")
public class demo {
    @GetMapping("cities")
    public String[] getCities()
    {
        return new String[]{"kolkata","chennai"};
    }
    @GetMapping("countries")
    public List<String> getCountries()
    {
        return List.of("India","Japan");

    }
    @GetMapping("exps")
    public Map<String,Integer> getExp()
    {
        Map<String,Integer> mp=new HashMap<>();
        mp.put("Srija",3);
        mp.put("Srijoy",4);
        mp.put("Rupsa",2);
        return  mp;
    }


}

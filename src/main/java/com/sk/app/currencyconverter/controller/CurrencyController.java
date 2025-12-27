package com.sk.app.currencyconverter.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Controller
@RequestMapping("/api")
public class CurrencyController {
    private final RestTemplate restTemplate;
    
    public CurrencyController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    
    @GetMapping("/convert")
    @ResponseBody
    public Object convertCurrency(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam Double amount) {
        
        from = from.toUpperCase();
        to = to.toUpperCase();
        
        String url = "https://api.unirateapi.com/api/convert"
                + "?api_key=s2rFENk49bezLFz4kVSKOW1EdL2GHrX5ppKqVXZ7j4GOZVFx26sAPxU3DN2Nr526"
                + "&from=" + from
                + "&to=" + to
                + "&amount=" + amount;
        
        Map<String, Object> response =
                restTemplate.getForObject(url, Map.class);
        
        if (response == null) {
            return "Currency service unavailable";
        }
        
        Object success = response.get("success");
        if (success == null || !(Boolean) success) {
            return response;
        }
        
        Object result = response.get("result");
        if (result == null) {
            return "Conversion failed";
        }
        
        return result;
    }
}

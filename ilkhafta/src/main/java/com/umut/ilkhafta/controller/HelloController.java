package com.umut.ilkhafta.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Merhaba Umut! Spring Boot çalışıyor 😎🔥";
    }
    @GetMapping("/selam/{isim}")
    public String selam(@PathVariable String isim) {
        return "Selam " + isim + " 👋🔥";
    }
    @GetMapping("/topla")
    public String topla(@RequestParam int a, @RequestParam int b) {
        return "Toplam = " + (a + b);
    }
    @GetMapping("/bilgi")
    public Map<String, Object> bilgi() {
        Map<String, Object> data = new HashMap<>();
        data.put("isim", "Umut");
        data.put("yas", 20);
        data.put("durum", "Spring Boot 1. Hafta ✔");
        return data;
    }

}

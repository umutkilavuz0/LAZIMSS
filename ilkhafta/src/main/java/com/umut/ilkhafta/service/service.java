package com.umut.ilkhafta.service;

import com.umut.ilkhafta.model.Kurye;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class service {

    public List<Kurye> getAll() {
        return Arrays.asList(
                new Kurye(1, "Ahmet", "Dağıtımda"),
                new Kurye(2, "Mehmet", "Hazırlanıyor")
        );
    }

    public Kurye getById(int id) {
        return getAll().stream()
                .filter(k -> k.getId() == id)
                .findFirst()
                .orElse(null);
    }
    
}

package com.umut.ilkhafta.controller;

import com.umut.ilkhafta.model.Kurye;
import com.umut.ilkhafta.service.service;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/kurye")
public class KuryeController {
	List<Kurye> kuryeler = new ArrayList<>(List.of(
            new Kurye(1, "Ahmet", "Dağıtımda"),
            new Kurye(2, "Mehmet", "Hazırlanıyor")));
			
    private final service kuryeService;

    public KuryeController(service kuryeService) {
        this.kuryeService = kuryeService;
    }


    


    @GetMapping("/liste")
    public List<Kurye> getKuryeler() {
        return kuryeService.getAll();
    }

    @GetMapping("/{id}")
    public Kurye getKurye(@PathVariable int id) {
        return kuryeService.getById(id);
    }
    @PostMapping("/ekle")
    public Kurye ekle(@RequestBody Kurye yeniKurye) {

        kuryeler.add(yeniKurye);
        return yeniKurye; // Eklenen veriyi geri döndürür
    }

}

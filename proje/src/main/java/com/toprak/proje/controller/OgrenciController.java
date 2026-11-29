package com.toprak.proje.controller;

import com.toprak.proje.model.Ogrenci;
import com.toprak.proje.service.OgrenciService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ogrenciler")
public class OgrenciController {

    private final OgrenciService service;

    public OgrenciController(OgrenciService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ogrenci> listele() {
        return service.hepsiniGetir();
    }

    @PostMapping
    public Ogrenci ekle(@RequestBody Ogrenci ogrenci) {
        return service.kaydet(ogrenci);
    }
}
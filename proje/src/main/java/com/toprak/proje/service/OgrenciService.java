package com.toprak.proje.service;

import com.toprak.proje.model.Ogrenci;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class OgrenciService {

    private final File dosya = new File("ogrenciler.json");
    private final JsonMapper jsonMapper;

    public OgrenciService(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public List<Ogrenci> hepsiniGetir() {
        if (!dosya.exists()) {
            return new ArrayList<>();
        }
        return jsonMapper.readValue(dosya, new TypeReference<List<Ogrenci>>() {});
    }

    public Ogrenci kaydet(Ogrenci ogrenci) {
        List<Ogrenci> liste = hepsiniGetir();
        liste.add(ogrenci);
        jsonMapper.writeValue(dosya, liste);
        return ogrenci;
    }
}
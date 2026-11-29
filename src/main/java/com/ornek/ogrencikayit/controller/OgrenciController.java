package com.ornek.ogrencikayit.controller;

import com.ornek.ogrencikayit.model.Ogrenci;
import com.ornek.ogrencikayit.service.OgrenciService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Controller katmanı: HTTP isteklerini karşılar, Service'i çağırır,
 * sonucu JSON olarak döndürür. İş kuralı içermez.
 *
 * Uç noktalar (endpoints):
 *   GET    /api/ogrenciler            -> tüm öğrenciler (?ara=ali ile arama)
 *   GET    /api/ogrenciler/{id}       -> tek öğrenci
 *   POST   /api/ogrenciler            -> yeni öğrenci ekle
 *   PUT    /api/ogrenciler/{id}       -> öğrenci güncelle
 *   DELETE /api/ogrenciler/{id}       -> öğrenci sil
 *   POST   /api/ogrenciler/disa-aktar -> kayıtları CSV dosyasına yaz
 */
@RestController
@RequestMapping("/api/ogrenciler")
public class OgrenciController {

    private final OgrenciService service;

    public OgrenciController(OgrenciService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ogrenci> listele(@RequestParam(required = false) String ara) {
        if (ara != null && !ara.isBlank()) {
            return service.ara(ara.trim());
        }
        return service.tumunuGetir();
    }

    @GetMapping("/{id}")
    public Ogrenci getir(@PathVariable Long id) {
        return service.getir(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201 Created
    public Ogrenci ekle(@Valid @RequestBody Ogrenci ogrenci) {
        return service.ekle(ogrenci);
    }

    @PutMapping("/{id}")
    public Ogrenci guncelle(@PathVariable Long id, @Valid @RequestBody Ogrenci ogrenci) {
        return service.guncelle(id, ogrenci);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> sil(@PathVariable Long id) {
        service.sil(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    @PostMapping("/disa-aktar")
    public Map<String, String> disaAktar() {
        Path dosya = service.csvOlarakDisaAktar();
        return Map.of("mesaj", "Kayıtlar CSV dosyasına yazıldı", "dosya", dosya.toString());
    }
}

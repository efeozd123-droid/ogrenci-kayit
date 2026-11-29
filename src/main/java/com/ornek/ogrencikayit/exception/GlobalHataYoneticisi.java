package com.ornek.ogrencikayit.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tüm controller'larda oluşan hataları tek bir yerde yakalar ve
 * istemciye anlaşılır bir JSON hata mesajı döndürür.
 */
@RestControllerAdvice
public class GlobalHataYoneticisi {

    @ExceptionHandler(KayitBulunamadiException.class)
    public ResponseEntity<Map<String, Object>> bulunamadi(KayitBulunamadiException e) {
        return hata(HttpStatus.NOT_FOUND, e.getMessage(), null);
    }

    @ExceptionHandler(NumaraZatenVarException.class)
    public ResponseEntity<Map<String, Object>> cakisma(NumaraZatenVarException e) {
        return hata(HttpStatus.CONFLICT, e.getMessage(), null);
    }

    /** @Valid doğrulaması başarısız olduğunda (ör. ad boş) çalışır. */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> dogrulama(MethodArgumentNotValidException e) {
        Map<String, String> alanlar = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(h -> alanlar.put(h.getField(), h.getDefaultMessage()));
        return hata(HttpStatus.BAD_REQUEST, "Geçersiz veri", alanlar);
    }

    private ResponseEntity<Map<String, Object>> hata(HttpStatus durum, String mesaj, Object detay) {
        Map<String, Object> govde = new LinkedHashMap<>();
        govde.put("zaman", LocalDateTime.now().toString());
        govde.put("durum", durum.value());
        govde.put("mesaj", mesaj);
        if (detay != null) {
            govde.put("alanlar", detay);
        }
        return ResponseEntity.status(durum).body(govde);
    }
}

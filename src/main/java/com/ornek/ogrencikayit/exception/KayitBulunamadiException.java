package com.ornek.ogrencikayit.exception;

/** İstenen id'ye sahip öğrenci yoksa fırlatılır; HTTP 404'e çevrilir. */
public class KayitBulunamadiException extends RuntimeException {
    public KayitBulunamadiException(Long id) {
        super("Öğrenci bulunamadı: id=" + id);
    }
}

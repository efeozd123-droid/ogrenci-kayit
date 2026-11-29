package com.ornek.ogrencikayit.service;

import com.ornek.ogrencikayit.exception.KayitBulunamadiException;
import com.ornek.ogrencikayit.exception.NumaraZatenVarException;
import com.ornek.ogrencikayit.model.Ogrenci;
import com.ornek.ogrencikayit.repository.OgrenciRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Service katmanı: iş kuralları burada bulunur.
 * Controller doğrudan Repository'ye gitmez; araya Service girer. Böylece
 * "aynı numara ile iki öğrenci olamaz" gibi kurallar tek bir yerde tutulur.
 */
@Service
public class OgrenciService {

    private final OgrenciRepository repository;
    private final Path disaAktarmaKlasoru;

    // Constructor injection: Spring, OgrenciRepository nesnesini otomatik verir
    public OgrenciService(OgrenciRepository repository,
                          @Value("${uygulama.disa-aktarma-klasoru}") String disaAktarmaKlasoru) {
        this.repository = repository;
        this.disaAktarmaKlasoru = Path.of(disaAktarmaKlasoru);
    }

    public List<Ogrenci> tumunuGetir() {
        return repository.findAll();
    }

    public List<Ogrenci> ara(String kelime) {
        return repository.findByAdContainingIgnoreCaseOrSoyadContainingIgnoreCase(kelime, kelime);
    }

    public Ogrenci getir(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new KayitBulunamadiException(id));
    }

    @Transactional
    public Ogrenci ekle(Ogrenci ogrenci) {
        if (repository.existsByNumara(ogrenci.getNumara())) {
            throw new NumaraZatenVarException(ogrenci.getNumara());
        }
        ogrenci.setId(null); // istemci id gönderse bile yeni kayıt oluşsun
        return repository.save(ogrenci);
    }

    @Transactional
    public Ogrenci guncelle(Long id, Ogrenci yeni) {
        Ogrenci mevcut = getir(id);
        boolean numaraDegisti = !mevcut.getNumara().equals(yeni.getNumara());
        if (numaraDegisti && repository.existsByNumara(yeni.getNumara())) {
            throw new NumaraZatenVarException(yeni.getNumara());
        }
        mevcut.setNumara(yeni.getNumara());
        mevcut.setAd(yeni.getAd());
        mevcut.setSoyad(yeni.getSoyad());
        mevcut.setBolum(yeni.getBolum());
        mevcut.setOrtalama(yeni.getOrtalama());
        return repository.save(mevcut);
    }

    @Transactional
    public void sil(Long id) {
        if (!repository.existsById(id)) {
            throw new KayitBulunamadiException(id);
        }
        repository.deleteById(id);
    }

    /**
     * Tüm kayıtları dosya sistemine CSV olarak yazar (./veri/ogrenciler.csv).
     * Böylece uygulama hem veritabanına hem de dosya sistemine veri kaydedebilir.
     */
    public Path csvOlarakDisaAktar() {
        List<String> satirlar = new ArrayList<>();
        satirlar.add("id;numara;ad;soyad;bolum;ortalama;kayitTarihi");
        for (Ogrenci o : repository.findAll()) {
            satirlar.add(String.join(";",
                    String.valueOf(o.getId()),
                    temizle(o.getNumara()),
                    temizle(o.getAd()),
                    temizle(o.getSoyad()),
                    temizle(o.getBolum()),
                    o.getOrtalama() == null ? "" : String.valueOf(o.getOrtalama()),
                    o.getKayitTarihi() == null ? "" : o.getKayitTarihi().toString()));
        }
        try {
            Files.createDirectories(disaAktarmaKlasoru);
            Path dosya = disaAktarmaKlasoru.resolve("ogrenciler.csv");
            // Başa BOM ekliyoruz ki Excel Türkçe karakterleri doğru göstersin
            String icerik = "﻿" + String.join(System.lineSeparator(), satirlar);
            Files.writeString(dosya, icerik, StandardCharsets.UTF_8);
            return dosya.toAbsolutePath().normalize();
        } catch (IOException e) {
            throw new UncheckedIOException("CSV dosyası yazılamadı", e);
        }
    }

    private static String temizle(String deger) {
        return deger == null ? "" : deger.replace(";", ",").replace("\n", " ");
    }
}

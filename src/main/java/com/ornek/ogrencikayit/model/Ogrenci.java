package com.ornek.ogrencikayit.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

/**
 * Model katmanı: veritabanındaki OGRENCI tablosunun Java karşılığı.
 * @Entity sayesinde Hibernate bu sınıftan tabloyu otomatik oluşturur.
 */
@Entity
@Table(name = "ogrenci")
public class Ogrenci {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // id otomatik artan
    private Long id;

    @NotBlank(message = "Öğrenci numarası boş olamaz")
    @Size(max = 20, message = "Öğrenci numarası en fazla 20 karakter olabilir")
    @Column(nullable = false, unique = true, length = 20)
    private String numara;

    @NotBlank(message = "Ad boş olamaz")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String ad;

    @NotBlank(message = "Soyad boş olamaz")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String soyad;

    @Size(max = 100)
    private String bolum;

    @DecimalMin(value = "0.0", message = "Ortalama 0'dan küçük olamaz")
    @DecimalMax(value = "4.0", message = "Ortalama 4'ten büyük olamaz")
    private Double ortalama;

    @Column(updatable = false)
    private LocalDateTime kayitTarihi;

    /** Kayıt veritabanına ilk kez yazılmadan hemen önce çalışır. */
    @PrePersist
    void kayitTarihiAta() {
        this.kayitTarihi = LocalDateTime.now();
    }

    public Ogrenci() {
        // JPA için parametresiz yapıcı zorunludur
    }

    public Ogrenci(String numara, String ad, String soyad, String bolum, Double ortalama) {
        this.numara = numara;
        this.ad = ad;
        this.soyad = soyad;
        this.bolum = bolum;
        this.ortalama = ortalama;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumara() { return numara; }
    public void setNumara(String numara) { this.numara = numara; }

    public String getAd() { return ad; }
    public void setAd(String ad) { this.ad = ad; }

    public String getSoyad() { return soyad; }
    public void setSoyad(String soyad) { this.soyad = soyad; }

    public String getBolum() { return bolum; }
    public void setBolum(String bolum) { this.bolum = bolum; }

    public Double getOrtalama() { return ortalama; }
    public void setOrtalama(Double ortalama) { this.ortalama = ortalama; }

    public LocalDateTime getKayitTarihi() { return kayitTarihi; }
    public void setKayitTarihi(LocalDateTime kayitTarihi) { this.kayitTarihi = kayitTarihi; }
}

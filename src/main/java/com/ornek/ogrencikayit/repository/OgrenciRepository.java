package com.ornek.ogrencikayit.repository;

import com.ornek.ogrencikayit.model.Ogrenci;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository katmanı: veritabanı erişimi.
 *
 * JpaRepository'den türettiğimiz için save, findAll, findById, deleteById gibi
 * metotları hiç kod yazmadan hazır olarak kullanırız. Spring Data JPA, aşağıdaki
 * metotların SQL sorgularını metot adından otomatik üretir.
 */
@Repository
public interface OgrenciRepository extends JpaRepository<Ogrenci, Long> {

    boolean existsByNumara(String numara);

    // SELECT * FROM ogrenci WHERE LOWER(ad) LIKE %?% OR LOWER(soyad) LIKE %?%
    List<Ogrenci> findByAdContainingIgnoreCaseOrSoyadContainingIgnoreCase(String ad, String soyad);
}

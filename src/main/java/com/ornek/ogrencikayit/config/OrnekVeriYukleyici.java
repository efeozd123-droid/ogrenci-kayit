package com.ornek.ogrencikayit.config;

import com.ornek.ogrencikayit.model.Ogrenci;
import com.ornek.ogrencikayit.repository.OgrenciRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Uygulama ilk açıldığında veritabanı boşsa birkaç örnek öğrenci ekler.
 * Böylece arayüz açıldığında tablo boş görünmez.
 */
@Configuration
public class OrnekVeriYukleyici {

    @Bean
    CommandLineRunner ornekVerileriYukle(OgrenciRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.saveAll(List.of(
                        new Ogrenci("2024001", "Ayşe", "Yılmaz", "Bilgisayar Mühendisliği", 3.45),
                        new Ogrenci("2024002", "Mehmet", "Kaya", "Yazılım Mühendisliği", 2.90),
                        new Ogrenci("2024003", "Zeynep", "Demir", "Bilgisayar Mühendisliği", 3.80)
                ));
            }
        };
    }
}

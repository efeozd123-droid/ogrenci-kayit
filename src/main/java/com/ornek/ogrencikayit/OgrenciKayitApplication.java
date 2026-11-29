package com.ornek.ogrencikayit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Uygulamanın giriş noktası (ana sınıf).
 *
 * @SpringBootApplication üç anotasyonu birleştirir:
 *  - @Configuration       : Bu sınıf bean tanımları içerebilir.
 *  - @EnableAutoConfiguration : Classpath'teki kütüphanelere göre otomatik yapılandırma
 *                           (ör. H2 bulunduğu için DataSource, web starter için Tomcat).
 *  - @ComponentScan       : Bu paket ve alt paketlerdeki @Controller, @Service,
 *                           @Repository sınıflarını bulup Spring'e kaydeder.
 */
@SpringBootApplication
public class OgrenciKayitApplication {

    public static void main(String[] args) {
        SpringApplication.run(OgrenciKayitApplication.class, args);
    }
}

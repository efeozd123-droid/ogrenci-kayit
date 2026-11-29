package com.ornek.ogrencikayit;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Uygulamayı tamamen ayağa kaldırıp REST uç noktalarını test eder.
 * Çalıştırmak için: mvn test
 */
@SpringBootTest
@AutoConfigureMockMvc
class OgrenciControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void ornekVerilerListelenir() throws Exception {
        mockMvc.perform(get("/api/ogrenciler"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()", greaterThanOrEqualTo(3)));
    }

    @Test
    void yeniOgrenciEklenirVeOkunur() throws Exception {
        String json = """
                {"numara":"2024999","ad":"Test","soyad":"Öğrenci","bolum":"Matematik","ortalama":3.1}
                """;
        mockMvc.perform(post("/api/ogrenciler").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.ad").value("Test"));

        mockMvc.perform(get("/api/ogrenciler").param("ara", "test"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].numara").value("2024999"));
    }

    @Test
    void ayniNumaraIkinciKezEklenemez() throws Exception {
        String json = """
                {"numara":"2024001","ad":"Kopya","soyad":"Kayıt"}
                """;
        mockMvc.perform(post("/api/ogrenciler").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isConflict());
    }

    @Test
    void bosAdDogrulamaHatasiVerir() throws Exception {
        String json = """
                {"numara":"2024500","ad":"","soyad":"Deneme"}
                """;
        mockMvc.perform(post("/api/ogrenciler").contentType(MediaType.APPLICATION_JSON).content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.alanlar.ad").exists());
    }

    @Test
    void olmayanOgrenci404Doner() throws Exception {
        mockMvc.perform(get("/api/ogrenciler/99999"))
                .andExpect(status().isNotFound());
    }
}

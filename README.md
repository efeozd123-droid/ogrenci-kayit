# Öğrenci Kayıt Uygulaması (Spring Boot + H2)

Öğrenci kayıtlarını gömülü **H2 veritabanına** kaydeden, okuyan, güncelleyen ve silen;
ayrıca kayıtları **CSV dosyası** olarak dosya sistemine yazabilen basit bir Spring Boot uygulaması.

## Gereksinimler
- JDK 21 (ör. Eclipse Temurin 21)
- Maven 3.9+ **veya** IntelliJ IDEA Community (içinde Maven gömülü gelir)

## Çalıştırma
IntelliJ IDEA: `pom.xml` dosyasını proje olarak açın → `OgrenciKayitApplication` sınıfında ▶ (Run).

Komut satırı (Maven kuruluysa):

```
mvn spring-boot:run
```

Testler:

```
mvn test
``` 
ha
## Adresler
| Adres | Açıklama |
|---|---|
| http://localhost:8080 | HTML arayüz |
| http://localhost:8080/api/ogrenciler | REST API (JSON) |
| http://localhost:8080/h2-console | H2 konsolu (JDBC URL: `jdbc:h2:file:./veri/ogrencidb`, kullanıcı: `sa`, şifre boş) |

## REST uç noktaları
| Metot | Yol | Açıklama |
|---|---|---|
| GET | `/api/ogrenciler` | Tüm öğrenciler (`?ara=ayşe` ile arama) |
| GET | `/api/ogrenciler/{id}` | Tek öğrenci |
| POST | `/api/ogrenciler` | Yeni öğrenci ekle |
| PUT | `/api/ogrenciler/{id}` | Öğrenci güncelle |
| DELETE | `/api/ogrenciler/{id}` | Öğrenci sil |
| POST | `/api/ogrenciler/disa-aktar` | Kayıtları `veri/ogrenciler.csv` dosyasına yaz |

Örnek POST gövdesi:

```json
{ "numara": "2024010", "ad": "Ali", "soyad": "Veli", "bolum": "Bilgisayar Müh.", "ortalama": 3.25 }
```

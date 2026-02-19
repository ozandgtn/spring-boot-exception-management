#  Spring Boot Global Exception Management

Bu proje, Spring Boot uygulamalarında **Merkezi Hata Yönetiminin (Global Exception Handling)** profesyonel standartlarda nasıl kurgulanması gerektiğini gösteren bir örnek uygulamadır. 

Özelleştirilmiş hata fırlatma mekanizmaları ve standart API yanıtları kullanılarak, hem backend tarafında kod tekrarı önlenmiş hem de frontend (istemci) tarafına anlaşılır, tutarlı JSON yanıtları dönülmesi hedeflenmiştir.

##  Öne Çıkan Özellikler

* **`@ControllerAdvice` ile Merkezi Yönetim:** Tüm hatalar tek bir noktadan yakalanıp işlenir.
* **Standart Yanıt Modeli (`RootEntity`):** Başarılı ve başarısız tüm API istekleri aynı kapsayıcı (wrapper) formatında dönülür.
* **Özel Hata Sınıfları:** Spresifik hatalar için `BaseException` ve Enum tabanlı `MessageType` yapısı.
* **Katmanlı Mimari & DTO Deseni:** Veritabanı modelleri (`Entity`) dışarıya direkt açılmaz, `DTO` sınıfları üzerinden güvenli veri transferi sağlanır.
* **Swagger (OpenAPI) Entegrasyonu:** API uç noktalarını arayüz üzerinden test etme imkanı.

##  Kullanılan Teknolojiler

* Java 17+
* Spring Boot 3.x
* Spring Data JPA
* Lombok
* Swagger / Springdoc OpenAPI

##  Örnek API Yanıtları (JSON)

Projenin temel amacı olan hata yakalama ve standartlaştırma örnekleri:

###  Başarılı İstek (200 OK)
`GET /rest/api/employee/list/1`

```json
{
  "result": true,
  "errorMessage": null,
  "data": {
    "id": 1,
    "name": "Ahmet Yılmaz",
    "department": {
      "id": 10,
      "departmentName": "Yazılım",
      "location": "İstanbul"
    }
  }
}
```
### Hatalı İstek - Kayıt Bulunamadı (400 Bad Request)
`GET /rest/api/employee/list/99`

```json

{
  "status": 400,
  "exception": {
    "hostName": "ozan-pc",
    "path": "uri=/rest/api/employee/list/99",
    "createTime": "Thu Feb 19 08:55:00 TRT 2026",
    "message": "KAYIT BULUNAMADI : 99"
  }
}

```
# InternTrack Backend

InternTrack, staj süreçlerinin dijital ortamda yönetilmesi amacıyla geliştirilen bir web uygulamasıdır.

Bu repository, InternTrack projesinin backend kısmını içermektedir. Backend tarafında kullanıcı, öğrenci, şirket, staj, devam durumu, izin ve günlük rapor işlemleri yönetilmektedir.

## Kullanılan Teknolojiler

- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven

## Proje Yapısı

Backend projesinde temel olarak aşağıdaki katmanlar bulunmaktadır:

- `controller` — API isteklerinin karşılandığı katman
- `service` — İş mantığının bulunduğu katman
- `repository` — Veritabanı işlemlerinin gerçekleştirildiği katman
- `entity` — Veritabanı tablolarını temsil eden sınıflar
- `security` — Uygulamanın güvenlik ve yetkilendirme ayarları

## Veritabanı Ayarları

Veritabanı bağlantı bilgileri doğrudan kaynak kod içerisinde tutulmamaktadır. `application.yaml` içerisinde ortam değişkenleri kullanılmaktadır.

Gerekli değişkenler:

```text
DB_URL
DB_USERNAME
DB_PASSWORD

## Çalıştırma

Projeyi çalıştırmak için Java ve Maven gereklidir.

Gerekli veritabanı ortam değişkenleri tanımlandıktan sonra uygulama çalıştırılabilir.

Windows için Maven Wrapper kullanılarak:

```text
mvnw.cmd spring-boot:run

## Amaç

InternTrack'in amacı staj süreçlerinin daha düzenli, takip edilebilir ve merkezi bir sistem üzerinden yönetilmesini sağlamaktır.

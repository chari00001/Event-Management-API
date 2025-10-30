# Event Management System

Spring Boot ile geliştirilmiş etkinlik ve sanatçı yönetim sistemi. Modern dark mode web arayüzü ile tam CRUD işlemleri destekler.

## Özellikler

- Etkinlik ve sanatçı CRUD işlemleri
- Event-Performer ilişkilendirmesi (Many-to-Many)
- Modern dark mode web arayüzü
- Bean Validation ile veri kontrolü
- Flyway ile veritabanı migration yönetimi

## Teknolojiler

- **Spring Boot**: 3.5.7
- **Java**: 17
- **MySQL**: 8.0
- **Flyway**: Database migration
- **Thymeleaf**: Web template engine
- **Lombok**: Code generation

## Veritabanı Şeması

### events
- `id`, `event_type`, `name`, `summary`, `description`
- `start_date_time`, `end_date_time`
- `created_by_user`, `created_at`, `updated_by_user`, `updated_at`

### performers  
- `id`, `name`, `role`, `biography`

### event_performers (Junction Table)
- `event_id`, `performer_id`

## Event Types
- CONCERT
- THEATER

## Çalıştırma

```bash
# MySQL Docker container başlat
docker run --name event-mysql -e MYSQL_ROOT_PASSWORD=password -p 3307:3306 -d mysql:8.0

# Uygulamayı başlat
mvn spring-boot:run
```

**Web Arayüzü**: http://localhost:8080

## Test

Service katmanı unit testlerini çalıştırmak için:

```bash
# Tüm testleri çalıştır
mvn test

# Sadece service testlerini çalıştır
mvn test -Dtest='*ServiceTest'
```

## Mimari

Package by Layer yapısı:
- `entity` - JPA entities
- `repository` - Data access
- `service` - Business logic  
- `controller` - REST endpoints
- `dto` - Data transfer objects
- `exception` - Error handling


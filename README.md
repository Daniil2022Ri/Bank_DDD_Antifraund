# Bank DDD Antifraud System

Role: Backend Java Developer (Antifraud Service Owner)
Responsibility: Full development of Antifraud microservice
Coverage: 60%+ test coverage
Stack: Java 17, Spring Boot, PostgreSQL, Liquibase, Docker, Kubernetes, Prometheus, Grafana
Мой вклад в проект
Antifraud Service (100% моя зона ответственности)

В рамках командного банковского проекта я полностью отвечал за разработку микросервиса Antifraud — от проектирования архитектуры до написания бизнес-логики, тестов и инфраструктурной конфигурации.

Что было реализовано
Backend-разработка

Спроектировал и реализовал полный цикл работы сервиса:

REST API для работы с подозрительными переводами;
сервисный слой с бизнес-логикой антифрода;
слой доступа к данным (Spring Data JPA);
DTO и Entity модели;
MapStruct-маппинг;
централизованную обработку исключений;
Swagger/OpenAPI документацию.
Работа с подозрительными операциями

Реализовал обработку и сопровождение:

Suspicious Account Transfer;
Suspicious Card Transfer;
Suspicious Phone Transfer.

Для каждого типа перевода были разработаны:

модели данных;
репозитории;
сервисы;
мапперы;
REST endpoints;
тесты.
Аудит и логирование

Реализовал систему аудита на базе Spring AOP:

автоматическое логирование операций;
сохранение истории действий;
сериализацию данных в JSON;
аудит CRUD-операций.
База данных

Разработал:

структуру сущностей;
интеграцию с PostgreSQL;
Liquibase-миграции;
репозитории для работы с данными.
Тестирование

Покрыл ключевой функционал сервиса тестами.

Общее покрытие кода Antifraud Service — более 60%.

Написаны тесты для:

Controller слоя;
Service слоя;
Mapper слоя;
AOP аспектов;
обработки исключений.
Kubernetes и мониторинг

Подготовил инфраструктурную часть сервиса:

Deployment;
Service;
ConfigMap;
Secret;
Ingress;
Service Monitor;
интеграцию с Prometheus;
визуализацию метрик в Grafana.
Результат

В результате был создан полностью работоспособный микросервис Antifraud, интегрированный в общую банковскую микросервисную архитектуру.

Полученный практический опыт
Java 17
Spring Boot 3
Spring Data JPA
Hibernate
PostgreSQL
Liquibase
Spring AOP
REST API
Docker
Kubernetes
Prometheus
Grafana
JUnit 5
Mockito
MapStruct
Clean Architecture
Microservices Architecture


## О проекте

Микросервисная банковская система, разработанная на Java и Spring Boot с использованием DDD-подхода, REST API и Kubernetes-инфраструктуры.

Проект состоит из нескольких независимых сервисов:

* Authorization Service
* Account Service
* Transfer Service
* Antifraud Service
* History Service
* Profile Service
* Public Info Service

Основная цель проекта — реализация банковской платформы с механизмами управления пользователями, счетами, переводами и выявлением подозрительных операций.

---

## Архитектура

Проект реализован по микросервисной архитектуре.

### Технологический стек

**Backend**

* Java 17
* Spring Boot 3
* Spring Data JPA
* Spring Security
* Hibernate
* Maven
* REST API

**Database**

* PostgreSQL
* Liquibase

**Infrastructure**

* Docker
* Kubernetes
* Prometheus
* Grafana

**Testing**

* JUnit 5
* Mockito
* Spring Test

**Additional**

* MapStruct
* Lombok
* Swagger/OpenAPI
* AOP Audit Logging

---

## Структура проекта

```text
parent
├── account
├── antifraud
├── authorization
├── history
├── profile
├── public-info
└── transfer
```
========Моя зона ответственности=========
```text
Directory structure:
└── antifraud/
    ├── HELP.md
    ├── KAFKA_HELP.md
    ├── pom.xml
    ├── k8s/
    │   ├── configmap.yaml
    │   ├── deployment.yaml
    │   ├── ingress.yaml
    │   ├── postgres-deployment.yaml
    │   ├── secret.yaml
    │   ├── service.yaml
    │   ├── simple-deployment.yaml
    │   ├── test-metrics-app.yaml
    │   └── monitoring/
    │       ├── grafana-deployment.yaml
    │       ├── grafana-service.yaml
    │       ├── namespace.yaml
    │       ├── prometheus-config.yaml
    │       ├── prometheus-deployment.yaml
    │       ├── prometheus-rbac.yaml
    │       └── prometheus-service.yaml
    └── src/
        ├── k8s/
        │   ├── configmap.yaml
        │   ├── deployment.yaml
        │   ├── hpa.yaml
        │   ├── ingress.yaml
        │   ├── namespace.yaml
        │   ├── postgres-configmap.yaml
        │   ├── postgres-deployment.yaml
        │   ├── secret.yaml
        │   ├── service-monitor.yaml
        │   └── service.yaml
        ├── main/
        │   ├── java/
        │   │   ├── AOP/
        │   │   │   ├── AuditAspect.java
        │   │   │   └── TestableAuditAspect.java
        │   │   ├── com/
        │   │   │   └── bank/
        │   │   │       └── antifraud/
        │   │   │           └── AntifraudApplication.java
        │   │   ├── config/
        │   │   │   ├── ApplicationConstant.java
        │   │   │   ├── AuditLogExpectations.java
        │   │   │   ├── SwaggerConfig.java
        │   │   │   └── TestConstants.java
        │   │   ├── controller/
        │   │   │   └── SuspiciousTransferController.java
        │   │   ├── dto/
        │   │   │   ├── AuditDto.java
        │   │   │   ├── SuspiciousAccountTransferDto.java
        │   │   │   ├── SuspiciousCardTransferDto.java
        │   │   │   └── SuspiciousPhoneTransferDto.java
        │   │   ├── exeptionsHanling/
        │   │   │   ├── EntityNotFoundException.java
        │   │   │   ├── GlobalExceptionHandler.java
        │   │   │   └── ValidationExeption.java
        │   │   ├── mappers/
        │   │   │   ├── AuditMapper.java
        │   │   │   ├── SuspiciousAccountTransferMapper.java
        │   │   │   ├── SuspiciousCardTransferMapper.java
        │   │   │   └── SuspiciousPhoneTransferMapper.java
        │   │   ├── model/
        │   │   │   ├── Audit.java
        │   │   │   ├── AuditOperationType.java
        │   │   │   ├── SuspiciousAccountTransfer.java
        │   │   │   ├── SuspiciousCardTransfer.java
        │   │   │   └── SuspiciousPhoneTransfer.java
        │   │   ├── repository/
        │   │   │   ├── AuditRepository.java
        │   │   │   ├── SuspiciousAccountTransferRepository.java
        │   │   │   ├── SuspiciousCardTransferRepository.java
        │   │   │   └── SuspiciousPhoneTransferRepository.java
        │   │   └── service/
        │   │       ├── AuditService.java
        │   │       ├── AuditServiceImpl.java
        │   │       ├── SuspiciousTransferService.java
        │   │       ├── SuspiciousTransferServiceImpl.java
        │   │       └── util/
        │   │           ├── AuditBuilder.java
        │   │           └── JsonSerializer.java
        │   └── resources/
        │       ├── account-dal-jpa.yaml
        │       ├── application-local.yaml
        │       ├── application.yaml
        │       └── db/
        │           └── changelog/
        │               ├── db.changelog-master.yaml
        │               └── release-0.1.0.0/
        │                   └── changelog-001.xml
        └── test/
            └── java/
                └── Unit/
                    ├── AuditAspectTest.java
                    ├── SuspiciousTransferControllerTest.java
                    ├── SuspiciousTransferMapper.java
                    ├── SuspiciousTransferMapperTest.java
                    └── SuspiciousTransferServiceImplTest.java
```

Каждый сервис имеет собственные:

* Controller
* Service
* Repository
* DTO
* Entity
* Mapper
* Exception Handling
* Liquibase migrations
* Unit Tests

---

# Моя зона ответственности — Antifraud Service

В рамках проекта я отвечал за разработку и поддержку микросервиса Antifraud.

### Реализованный функционал

#### Проверка подозрительных переводов

Разработал обработку следующих типов подозрительных операций:

* Suspicious Account Transfer
* Suspicious Card Transfer
* Suspicious Phone Transfer

---

#### REST API

Реализовал REST-контроллеры для:

* получения данных о подозрительных операциях;
* изменения статусов операций;
* работы с различными типами переводов.

---

#### Сервисный слой

Разработал бизнес-логику:

* обработки подозрительных транзакций;
* работы с DTO и Entity;
* взаимодействия с репозиториями;
* централизованной обработки ошибок.

---

#### Аудит действий пользователей

Реализовал механизм аудита через Spring AOP:

* автоматическое логирование действий;
* сохранение аудиторских записей;
* сериализация данных операций в JSON.

---

#### Работа с БД

Разработал:

* JPA Entity;
* Repository слой;
* Liquibase миграции;
* PostgreSQL интеграцию.

---

#### Документирование API

Настроил:

* Swagger/OpenAPI;
* описание эндпоинтов;
* DTO моделей.

---

#### Тестирование

Покрыл функциональность:

* Unit тестами;
* сервисным слоем;
* контроллерами;
* аспектами аудита.

---

#### Kubernetes и мониторинг

Работал с инфраструктурой сервиса:

* Deployment
* Service
* ConfigMap
* Secret
* Ingress
* HPA
* Prometheus monitoring
* Grafana dashboards

---

## Что было интересно

Во время разработки особое внимание уделялось:

* проектированию бизнес-логики антифрода;
* реализации аудита через AOP;
* построению чистой многослойной архитектуры;
* покрытию кода тестами;
* интеграции мониторинга в Kubernetes.

---

## Полученные навыки

В рамках проекта получил практический опыт работы с:

* Java 17
* Spring Boot
* Spring Data JPA
* Spring AOP
* PostgreSQL
* Liquibase
* Docker
* Kubernetes
* Prometheus
* Grafana
* REST API
* Unit Testing
* Clean Architecture
* DDD principles

---

## Автор

**Daniil Rybiakov**

Backend Java Developer

GitHub: https://github.com/daniil2022ri

Portfolio: https://daniil2022ri.github.io/Portfolio_FullStack/

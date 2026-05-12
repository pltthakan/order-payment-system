# Production-Ready Order & Payment System

Java Backend Developer CV için hazırlanmış Kubernetes-first, event-driven microservice projesidir.

## Tamamlanan Kısım

Bu ZIP, roadmap'in 1-7. adımlarını içerir:

1. Kubernetes uyumlu ana proje yapısı ve parent Maven yapı
2. Ortak Dockerfile standardı ve servis image mantığı
3. Docker Compose lokal geliştirme altyapısı
4. Kubernetes temel altyapısı: namespace, configmap, secret, ingress mantığı
5. PostgreSQL, Kafka ve Redis altyapısı
6. Eureka Server geliştirme + Dockerfile + Kubernetes Deployment/Service
7. API Gateway geliştirme + Dockerfile + Kubernetes Deployment/Service/Ingress

## Servisler

| Servis | Port | Durum |
|---|---:|---|
| eureka-server | 8761 | Hazır |
| api-gateway | 8080 | Hazır |
| user-service | 8081 | Placeholder |
| product-service | 8082 | Placeholder |
| order-service | 8083 | Placeholder |
| inventory-service | 8084 | Placeholder |
| payment-service | 8085 | Placeholder |
| notification-service | 8086 | Placeholder |

Placeholder servisler şimdilik `/internal/info` ve actuator health endpointleriyle gelir. 8. adımdan itibaren gerçek business kodları eklenecektir.

## Lokal Maven Build

```bash
mvn clean package -DskipTests
```

## Eureka Server Çalıştırma

```bash
mvn -pl eureka-server spring-boot:run
```

Test:

```bash
curl http://localhost:8761/actuator/health
```

## API Gateway Çalıştırma

Ayrı terminalde:

```bash
mvn -pl api-gateway spring-boot:run
```

Test:

```bash
curl http://localhost:8080/actuator/health
curl http://localhost:8080/internal/routes
```

## Docker Compose ile Çalıştırma

Altyapıyı ve ilk servisleri ayağa kaldırmak için:

```bash
docker compose up -d --build postgres redis zookeeper kafka eureka-server api-gateway
```

Log kontrolü:

```bash
docker compose logs -f eureka-server
docker compose logs -f api-gateway
```

Servisleri durdurma:

```bash
docker compose down
```

## Kubernetes Deploy

Namespace ve temel ayarlar:

```bash
kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/secret.yaml
```

Altyapı:

```bash
kubectl apply -f k8s/postgres/
kubectl apply -f k8s/redis/
kubectl apply -f k8s/kafka/
```

Eureka ve Gateway:

```bash
kubectl apply -f k8s/eureka-server/
kubectl apply -f k8s/api-gateway/
kubectl apply -f k8s/ingress.yaml
```

Kontrol:

```bash
kubectl get pods -n order-payment-system
kubectl get svc -n order-payment-system
kubectl logs -f deployment/eureka-server -n order-payment-system
kubectl logs -f deployment/api-gateway -n order-payment-system
```

## Not

Kubernetes manifestlerinde image adı örnek olarak `order-payment-system/<service>:0.0.1` yazılmıştır. Kendi Docker Hub hesabına veya lokal registry'ne göre değiştirmen gerekir.

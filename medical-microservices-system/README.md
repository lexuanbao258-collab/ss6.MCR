# Medical Microservices System

Bộ bài tập gồm 5 project độc lập:

```text
medical-microservices-system
├── medical-discovery-server   # Eureka Server - 8761
├── patient-service            # Patient Service - 8081
├── doctor-service             # Doctor Service - 8082
├── appointment-service        # Appointment Service - 8083
└── api-gateway                # API Gateway - 8080
```

## Công nghệ

- Java 21
- Spring Boot 3.4.3
- Spring Cloud 2024.0.0
- Gradle
- PostgreSQL

## 1. Tạo database

Mở pgAdmin và chạy file:

```text
scripts/create-databases.sql
```

Mật khẩu PostgreSQL mặc định trong project là `123456`. Nếu máy bạn dùng mật khẩu khác, sửa `spring.datasource.password` trong từng service hoặc đặt biến môi trường `DB_PASSWORD`.

## 2. Mở project

Mỗi thư mục con là một Gradle project độc lập. Trong IntelliJ IDEA, mở từng thư mục có file `build.gradle`, sau đó bấm **Load Gradle Project**.

## 3. Thứ tự chạy

```text
1. medical-discovery-server
2. patient-service
3. doctor-service
4. appointment-service
5. api-gateway
```

Eureka Dashboard:

```text
http://localhost:8761
```

Sau khi chạy đủ, Dashboard phải có:

```text
PATIENT-SERVICE
DOCTOR-SERVICE
APPOINTMENT-SERVICE
API-GATEWAY
```

## 4. API kiểm thử

### Thêm bệnh nhân qua Gateway

```http
POST http://localhost:8080/api/v1/patients
Content-Type: application/json
```

```json
{
  "fullName": "Nguyễn Văn An",
  "dateOfBirth": "2000-05-20",
  "gender": "Nam",
  "phoneNumber": "0987654321",
  "address": "Hà Nội",
  "medicalHistory": "Dị ứng Penicillin"
}
```

### Lấy danh sách bác sĩ qua Gateway

```http
GET http://localhost:8080/api/v1/doctors
```

Doctor Service tự thêm 3 bác sĩ mẫu khi database chưa có dữ liệu.

### Tạo lịch khám qua Gateway

Bảo đảm bệnh nhân và bác sĩ có ID tương ứng trước khi gọi.

```http
POST http://localhost:8080/api/v1/appointments
Content-Type: application/json
```

```json
{
  "patientId": 1,
  "doctorId": 1,
  "appointmentDate": "2030-08-01T09:30:00",
  "reason": "Khám đau đầu kéo dài"
}
```

Kết quả tạo mới có trạng thái mặc định:

```text
PENDING
```

## 5. Kiểm tra bài API Gateway

Mỗi request qua Gateway sẽ ghi log:

```text
Incoming request to: /api/v1/...
```

Response có header:

```text
X-System-Name: Api-Gateway-System
```

Bài thêm header bằng cấu hình được đặt trong profile:

```text
properties-filter
```

Khi dùng profile này, filter Java tự tắt để header không bị thêm hai lần.

Profile định tuyến tĩnh:

```text
static
```

Khi bật profile `static`, route Patient Service dùng địa chỉ cố định `http://localhost:8081` và tắt Eureka Client.

## 6. Postman

Có thể import file:

```text
postman/Medical-Microservices.postman_collection.json
```

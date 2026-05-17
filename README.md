# MediTrack

MediTrack is a microservices-based clinic appointment and patient management system built with Spring Boot.

## Services

| Service | Port | Description |
|---|---:|---|
| user-service | 8081 | Manage users: patients, doctors, admins |
| doctor-service | 8082 | Manage doctors and available schedules |
| appointment-service | 8083 | Book, update, cancel, and list appointments |
| medical-record-service | 8084 | Manage patient visit records and prescriptions |
| notification-service | 8085 | Simulate appointment notifications |

## Run locally

Run each service separately:

```bash
cd user-service
mvn spring-boot:run
```

Or build all services from the root:

```bash
mvn clean package
```

## Docker example

The project includes Docker support for `appointment-service`.

```bash
cd appointment-service
mvn clean package -DskipTests
docker build -t meditrack-appointment-service .
docker run -p 8083:8083 meditrack-appointment-service
```

## Example endpoints

- `GET http://localhost:8081/api/users`
- `POST http://localhost:8082/api/doctors`
- `POST http://localhost:8083/api/appointments`
- `POST http://localhost:8084/api/records`
- `POST http://localhost:8085/api/notifications/send`

# Cabinet Medical Spring Boot Project

## 1. description
This is a simple medical appointment management system built with Spring Boot.  
It allows managing Patients, Medcins, Rendez-vous, and Consultations.

## 2. Architecture
- **Monolithic**
- **Layered:** Controller → Service → Repository → Entity → Database
- No front-end, tested via Postman.

## 3. REST Endpoints

### Patients
- `POST /patients` : Create a patient
- `GET /patients` : List all patients

### Medcins
- `POST /medecins` : Create a medcin
- `GET /medecins` : List all medcins

### Rendez-vous
- `POST /rendezvous` : Create a rendez-vous
- `GET /rendezvous` : List all rendez-vous

### Consultations
- `POST /consultations` : Create a consultation
- `GET /consultations` : List all consultations

## 4. Screenshots
a dedicated folder called screenshots for Postman tests

## 5. Conclusion
The project is ready for a SOA version in TP2.

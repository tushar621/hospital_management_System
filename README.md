# Hospital Management - API summary
Base URL: http://localhost:8080

| Module | Endpoints |
|---|---|
| Patients | POST/GET /api/patients, GET?search=name, GET/PUT/DELETE /api/patients/{id} |
| Doctors | POST/GET /api/doctors, GET?specialization=X&onlyAvailable=true, GET/PUT/DELETE /api/doctors/{id} |
| Appointments | POST/GET /api/appointments, GET?status=SCHEDULED, GET /patient/{id}, GET /doctor/{id}, PUT /{id} (reschedule), PATCH /{id}/cancel, PATCH /{id}/complete, DELETE /{id} |

Sample bodies:
POST /api/patients
{"firstName":"Amit","lastName":"Sharma","gender":"MALE","dateOfBirth":"1995-04-12","phone":"9876543210","email":"amit@example.com","address":"Nagpur","bloodGroup":"O+"}

POST /api/doctors
{"name":"Dr. Neha Joshi","specialization":"Cardiology","phone":"9123456789","email":"neha@hospital.com","consultationFee":800,"available":true}

POST /api/appointments
{"patientId":1,"doctorId":1,"appointmentDateTime":"2026-12-05T10:30:00","reason":"Chest pain checkup"}

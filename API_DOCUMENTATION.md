# School Management API — Documentation

**Base URL:** `http://localhost:8080`

---

## 1. AUTH — Autentifikatsiya

### 1.1 Maktab ro'yxatdan o'tkazish
```
POST /api/auth/register/school
```
**Request:**
```json
{
  "schoolNumber": 1,
  "inn": "123456789",
  "phone": "+998940076678",
  "regionId": 11,
  "districtId": 137,
  "password": "Javohir0905"
}
```
**Response (201):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "login": "123456789",
  "role": "ROLE_SCHOOL",
  "userId": 1
}
```

### 1.2 O'quvchi ro'yxatdan o'tkazish
```
POST /api/auth/register/student
```
**Request:**
```json
{
  "username": "ali123",
  "fullName": "Ali Valiyev",
  "schoolId": 1,
  "regionId": 11,
  "districtId": 137,
  "password": "Ali0905",
  "classId": 5
}
```
`classId` — optional.
**Response (201):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "login": "ali123",
  "role": "ROLE_STUDENT",
  "userId": 10
}
```

### 1.3 Login
```
POST /api/auth/login
```
**Request (maktab):**
```json
{
  "inn": "123456789",
  "password": "Javohir0905"
}
```
**Request (o'quvchi):**
```json
{
  "inn": "ali123",
  "password": "Ali0905"
}
```
**Response (200):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "login": "123456789",
  "role": "ROLE_SCHOOL",
  "userId": 1
}
```

---

## 2. LOCATIONS — Hududlar va Maktablar

### 2.1 Barcha viloyatlar
```
GET /api/locations/regions
```
**Response (200):**
```json
[
  { "id": 2, "name": "Andijon viloyati" },
  { "id": 11, "name": "Toshkent shahri" },
  { "id": 12, "name": "Toshkent viloyati" }
]
```

### 2.2 Barcha tumanlar
```
GET /api/locations/districts
```

### 2.3 Viloyat tumanlari
```
GET /api/locations/regions/{regionId}/districts
```
**Response (200):**
```json
[
  { "id": 137, "name": "Uchtepa tumani", "region": { "id": 11, "name": "Toshkent shahri" } },
  { "id": 138, "name": "Bektemir tumani", "region": { "id": 11, "name": "Toshkent shahri" } }
]
```

### 2.4 Viloyat maktablari
```
GET /api/locations/regions/{regionId}/schools
```
**Response (200):**
```json
[
  { "id": 1, "schoolNumber": 1, "inn": "123456789", "phone": "+998940076678", "regionId": 11, "districtId": 137, "role": "ROLE_SCHOOL" }
]
```

### 2.5 Tuman maktablari
```
GET /api/locations/districts/{districtId}/schools
```

---

## 3. CLASSES — Sinflar (Faqat ROLE_SCHOOL)

### 3.1 Yangi sinf yaratish
```
POST /api/classes
Authorization: Bearer <token>
```
**Request:**
```json
{ "name": "5-A" }
```

### 3.2 O'z maktabi sinflari
```
GET /api/classes/my-school
Authorization: Bearer <token>
```

---

## 4. SUBJECTS — Fanlar

### 4.1 Fanni sinfga biriktirish (ROLE_SCHOOL)
```
POST /api/subjects
Authorization: Bearer <token>
```
**Request:**
```json
{ "name": "Matematika", "classId": 1 }
```

### 4.2 Sinf fanlari (ROLE_SCHOOL / ROLE_STUDENT)
```
GET /api/subjects/by-class/{classId}
```
O'quvchi faqat o'z sinfi fanlarini ko'radi.

---

## 5. LESSONS — Darslar

### 5.1 Darsni fanga qo'shish (ROLE_SCHOOL)
```
POST /api/lessons
Authorization: Bearer <token>
```
**Request:**
```json
{ "title": "Kasrlar", "videoUrl": "https://youtube.com/watch?v=abc", "subjectId": 1 }
```

### 5.2 Fan darslari (ROLE_SCHOOL / ROLE_STUDENT)
```
GET /api/lessons/by-subject/{subjectId}
```
O'quvchi faqat o'z sinfi fanlari darslarini ko'radi.

---

## Xavfsizlik

| Endpoint | Kirish |
|----------|--------|
| `/api/auth/**` | Public |
| `/api/locations/**` | Public |
| `/api/classes/**` | ROLE_SCHOOL |
| `/api/subjects` (POST) | ROLE_SCHOOL |
| `/api/subjects/by-class/**` | ROLE_SCHOOL, ROLE_STUDENT |
| `/api/lessons` (POST) | ROLE_SCHOOL |
| `/api/lessons/by-subject/**` | ROLE_SCHOOL, ROLE_STUDENT |

**Auth header:** `Authorization: Bearer <token>`

---

## Xatoliklar

| Status | Tavsif |
|--------|--------|
| 400 | Validation xatosi / mavjud ma'lumot |
| 401 | Token yo'q yoki noto'g'ri |
| 403 | Ruxsat yo'q |
| 500 | Server xatosi |

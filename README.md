# Website Portofolio Pribadi – Spring Boot

## Deskripsi
Website portofolio pribadi yang dibuat menggunakan framework Spring Boot. Website ini menampilkan informasi profil, keterampilan (skills), proyek (projects), dan formulir kontak.

Website dirancang dengan tampilan pastel pink dan sage green agar terlihat sederhana, menarik, dan responsif.

## Teknologi yang Digunakan
- Java 21
- Spring Boot
- Maven
- HTML
- CSS
- Thymeleaf
- REST API

## Fitur Website
1. Menampilkan profil pribadi.
2. Menampilkan daftar keterampilan.
3. Menampilkan daftar proyek.
4. Menyediakan formulir kontak.
5. Menyediakan REST API untuk mengakses data profil, keterampilan, dan proyek.

## Struktur Proyek
```text
portofolio/
├── src/
│   └── main/
│       ├── java/com/portofolio/portofolio/
│       │   ├── controller/
│       │   ├── model/
│       │   └── service/
│       └── resources/
│           ├── static/
│           └── templates/
├── .mvn/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Cara Menjalankan Aplikasi

### Persyaratan
- Java Development Kit (JDK) 21
- Maven Wrapper

### Langkah Menjalankan
1. Clone repository:
   ```bash
   git clone https://github.com/miftasalsabilah2-cmd/portofolio-springboot..git
   ```
2. Masuk ke folder proyek:
   ```bash
   cd portofolio-springboot.
   ```
3. Jalankan aplikasi pada Windows:
   ```bash
   mvnw.cmd spring-boot:run
   ```
4. Buka browser dan akses:
   ```text
   http://localhost:8080/
   ```

## REST API
Aplikasi menyediakan endpoint REST API untuk mengakses data yang tersedia pada aplikasi.

## Kesimpulan
Website portofolio ini dibuat sebagai penerapan pembelajaran pemrograman berbasis Java menggunakan Spring Boot, dengan menggabungkan tampilan website dan layanan REST API.

## Repository
https://github.com/miftasalsabilah2-cmd/portofolio-springboot.

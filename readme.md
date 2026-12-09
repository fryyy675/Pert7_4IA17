# LA7 - Repository Activity Pertemuan 3 sampai 6

**Nama  :** (Faisal Juliansyah Zahari)
**Kelas :** 4IA17
**NPM   :** (50423434)

Repository ini berisi file activity (act) dari pertemuan 3 sampai 6 pada mata kuliah pemrograman Java. Seluruh aplikasi mengelola data **mahasiswa** dan menggunakan **MySQL** sebagai database. Dari pertemuan ke pertemuan, cara mengakses database dan struktur aplikasinya berkembang.

## Struktur Repository

```
.
├── pert3_4IA17_4IA18/      # Pertemuan 3 - JDBC + MVC (console)
├── pert4_4IA17/            # Pertemuan 4 - Hibernate + GUI Swing
├── pert5_4ia17_4ia18/      # Pertemuan 5 - Spring Boot + Spring Data JPA (console)
├── AplikasiMahasiswa/      # Pertemuan 6 - Hibernate + Spring AOP + GUI Swing
└── readme.md
```

## Pertemuan 3 - JDBC dengan Pola MVC (`pert3_4IA17_4IA18`)

Aplikasi berbasis **console** yang terhubung ke database MySQL `pert3_4ia17` memakai **JDBC** langsung, dengan pola **Model-View-Controller (MVC)**.

- `ModelMahasiswa` : class data (id, npm, nama, semester, ipk).
- `MahasiswaDAO` : akses database dengan `PreparedStatement`. Berisi operasi tambah, tampil, ubah, hapus, dan cek koneksi.
- `MahasiswaController` : menghubungkan View dengan DAO dan menampilkan hasilnya.
- `MahasiswaView` : menu console (tampil, tambah, update, hapus, cek koneksi, keluar).

**Konsep:** koneksi JDBC, operasi CRUD dengan SQL manual, pemisahan lapisan MVC.

## Pertemuan 4 - Hibernate dan GUI Swing (`pert4_4IA17`)

Aplikasi **GUI Swing** dengan **Hibernate** sebagai ORM. Data NPM, Nama, dan Kelas disimpan ke database `rpl2_4ia17_baru`.

- `model` : entity `ModelMahasiswa`.
- `config` : `HibernateUtil` untuk membuat `SessionFactory` dari `hibernate.cfg.xml`.
- `dao` : operasi simpan, ambil semua, update, dan hapus lewat Hibernate.
- `service` : lapisan logika yang memanggil DAO.
- `view` : form Swing (field NPM, Nama, Kelas; tombol Simpan, Ubah, Hapus; tabel data).
- `MahasiswaController` : menangani event tombol pada View.

**Konsep:** ORM (tanpa menulis SQL manual), `hbm2ddl.auto=update`, arsitektur berlapis (View - Controller - Service - DAO).

## Pertemuan 5 - Spring Boot dan Spring Data JPA (`pert5_4ia17_4ia18`)

Aplikasi **console** memakai **Spring Boot** dan **Spring Data JPA**.

- `Pert5SpringBootApplication` : titik masuk aplikasi (`@SpringBootApplication`).
- `ModelMahasiswa` : entity JPA dengan anotasi `@Entity`, `@Table`, `@Id`, dan `@Column`.
- `MahasiswaRepository` : interface turunan `JpaRepository`, sehingga `findAll()` dan `save()` tersedia tanpa implementasi manual.
- `MahasiswaController` : menu console (tampil semua, tambah, cek koneksi, keluar) dengan **dependency injection** `@Autowired`.
- `application.properties` : konfigurasi koneksi database.

**Konsep:** Dependency Injection, Spring Data JPA, konfigurasi otomatis Spring Boot.

## Pertemuan 6 - Hibernate, Spring AOP, dan GUI (`AplikasiMahasiswa`)

Pengembangan aplikasi GUI Swing (dibuat dengan NetBeans GUI Builder) yang memakai **Hibernate** dan menambahkan **Spring AOP**.

- `Main` : membuat View lalu menghubungkannya ke Controller.
- `view/MahasiswaView` : form GUI dengan tabel mahasiswa.
- `controller/MahasiswaController` : logika tombol dan CRUD.
- `service` dan `dao` : lapisan bisnis dan akses data (Hibernate).
- `aspect/LoggingAspect` : mencatat log setiap kali method service dipanggil (nama method dan nama class target).
- `applicationContext.xml` : konfigurasi bean Spring (DAO, Service, aspect, dan `ProxyFactoryBean`).

**Konsep:** Aspect-Oriented Programming (AOP), logging otomatis tanpa mengubah kode Service, konfigurasi bean lewat XML.

## Cara Menjalankan

1. Pastikan **JDK**, **Maven**, dan **MySQL** (XAMPP atau sejenisnya) sudah terpasang.
2. Buat database sesuai konfigurasi masing-masing pertemuan, lalu cek user dan password di file konfigurasinya.
3. Buka project di NetBeans, lalu **Clean and Build** dan **Run**.
   Atau lewat terminal: `mvn clean package`.

## Ringkasan Perkembangan

| Pertemuan | Teknologi | Antarmuka |
|-----------|-----------|-----------|
| 3 | JDBC + MVC | Console |
| 4 | Hibernate (ORM) | GUI Swing |
| 5 | Spring Boot + Spring Data JPA | Console |
| 6 | Hibernate + Spring AOP | GUI Swing |

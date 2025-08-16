# Sistem Pemesanan Tiket Transportasi Sederhana

## Deskripsi
Sistem ini merupakan implementasi konsep Object-Oriented Programming (OOP) untuk pemesanan tiket transportasi sederhana. Terdapat dua jenis transportasi: Bus dan Kereta Api. Bus memiliki kapasitas kursi, sedangkan Kereta Api memiliki jumlah gerbong dan kapasitas per gerbong.

## Output Program
```
Bus Ekonomi ditambahkan ke sistem.
Kereta Cepat ditambahkan ke sistem.
Bus VIP ditambahkan ke sistem.

Daftar Transportasi:
Nama Transportasi: Bus Ekonomi, Kapasitas: 40 penumpang
Nama Transportasi: Kereta Cepat, Kapasitas: 500 penumpang
Nama Transportasi: Bus VIP, Kapasitas: 30 penumpang

Total Kapasitas Semua Transportasi: 570 penumpang
```

## Penjelasan Konsep OOP

### 1. Inheritance (Pewarisan)
Class `Transportation` bertindak sebagai parent class, sedangkan `Bus` dan `Train` adalah child class yang mewarisi atribut dan method dari parent. Hal ini membuat kode lebih terstruktur dan reusable.

### 2. Polymorphism (Polimorfisme)
Polymorphism diterapkan dengan mendeklarasikan objek menggunakan tipe parent (`Transportation`), namun objek tersebut bisa berupa `Bus` atau `Train`. Method seperti `getCapacity()` dan `showInfo()` di-override pada masing-masing child, sehingga pemanggilan method pada objek parent akan menjalankan implementasi sesuai tipe objek aslinya.

### 3. Encapsulation (Enkapsulasi)
Encapsulation diterapkan dengan menjadikan atribut pada class sebagai private, sehingga hanya bisa diakses melalui method getter/setter. Hal ini menjaga keamanan data dan mencegah perubahan langsung dari luar class.

## Class Diagram
![Class Diagram](transportation-classdiagram.png)

## Struktur Kode
- `Transportation.java` : Parent class (abstract)
- `Bus.java` : Child class untuk bus
- `Train.java` : Child class untuk kereta api
- `MainApp.java` : Entry point untuk menjalankan program soal 1
- `Main.java` : Main class untuk menu utama seluruh soal

## Cara Menjalankan
1. Jalankan file `Main.java`.
2. Pada menu yang muncul di terminal, pilih angka `1` untuk menjalankan Soal 1 - Sistem Pemesanan Tiket Transportasi.
3. Output program akan tampil sesuai contoh di atas.

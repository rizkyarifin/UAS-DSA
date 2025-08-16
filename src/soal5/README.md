# Soal 5 - Hash Table (Linear Probing)

## a. Diagram Hash Table langkah demi langkah

Hash table berukuran 7, urutan insert: Motor, Mobil, Bus, Truk, Kereta, Sepeda, Kapal. Collision ditangani dengan Linear Probing.

### Proses Insert:

1. **Motor**
   - Hash: (M+o+t+o+r) % 7 = 77+111+116+111+114 = 529 % 7 = 5
   - Masuk ke index 5
2. **Mobil**
   - Hash: (M+o+b+i+l) % 7 = 77+111+98+105+108 = 499 % 7 = 2
   - Masuk ke index 2
3. **Bus**
   - Hash: (B+u+s) % 7 = 66+117+115 = 298 % 7 = 4
   - Masuk ke index 4
4. **Truk**
   - Hash: (T+r+u+k) % 7 = 84+114+117+107 = 422 % 7 = 2
   - Index 2 sudah terisi (Mobil), Linear Probing ke index 3
   - Masuk ke index 3
5. **Kereta**
   - Hash: (K+e+r+e+t+a) % 7 = 75+101+114+101+116+97 = 604 % 7 = 2
   - Index 2 sudah terisi (Mobil), Linear Probing ke 3 (Truk), 4 (Bus), 5 (Motor), 6
   - Masuk ke index 6
6. **Sepeda**
   - Hash: (S+e+p+e+d+a) % 7 = 83+101+112+101+100+97 = 594 % 7 = 6
   - Index 6 sudah terisi (Kereta), Linear Probing ke 0
   - Masuk ke index 0
7. **Kapal**
   - Hash: (K+a+p+a+l) % 7 = 75+97+112+97+108 = 489 % 7 = 6
   - Index 6 sudah terisi (Kereta), Linear Probing ke 0 (Sepeda), 1
   - Masuk ke index 1

### Hasil akhir tabel:
```
Index | Data
------|-------
0     | Sepeda
1     | Kapal
2     | Mobil
3     | Truk
4     | Bus
5     | Motor
6     | Kereta
```

## Penjelasan
- Setiap data di-hash dan dimasukkan ke tabel.
- Jika index hasil hash sudah terisi, dilakukan Linear Probing (cari slot kosong berikutnya).
- Tabel akhir berisi semua data tanpa collision yang tidak tertangani.

## b. Implementasi program dapat dilihat pada file `HashTable.java` dan `MainApp.java`.


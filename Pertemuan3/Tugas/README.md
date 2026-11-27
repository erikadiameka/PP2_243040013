# Tugas 3 - Input Data dan JTable

## Informasi
- **Nama:** Erik Adia Meka
- **NIM:** 243040013
- **Mata Kuliah:** IF21W0508 - Praktikum Pemrograman II
- **JDK:** Java 21 (LTS)
- **IDE:** Visual Studio Code dengan Extension Pack for Java

## Fitur
- Inventaris awal berisi 10 barang dalam kategori Elektronik, ATK, dan Perabot.
- Tambah, pilih baris untuk memuat form, ubah, hapus dengan konfirmasi, dan bersihkan form.
- Kode kosong/duplikat, jumlah negatif/non-integer, dan harga negatif/non-angka ditolak.
- Nilai persediaan dihitung dari jumlah dikali harga dan langsung mengikuti perubahan data.
- Data disimpan dalam memori dan tidak bertahan setelah aplikasi ditutup.

## Build dan menjalankan aplikasi
Buka terminal dari direktori utama repository, lalu jalankan:

```powershell
javac -d out Pertemuan3\Tugas\Barang.java Pertemuan3\Tugas\InventarisTableModel.java Pertemuan3\Tugas\Tugas3.java
java -cp out Pertemuan3.Tugas.Tugas3
```

Atau buka folder repository di VS Code, lalu jalankan `Tugas3.java` menggunakan tombol **Run Java**.

Jika menjalankan dari arsip ZIP yang diekstrak (folder `Tugas`), gunakan:

```powershell
javac -d out Tugas\Barang.java Tugas\InventarisTableModel.java Tugas\Tugas3.java
java -cp out Pertemuan3.Tugas.Tugas3
```

## Menjalankan pengujian model

```powershell
javac -d out Pertemuan3\Tugas\Barang.java Pertemuan3\Tugas\InventarisTableModel.java Pertemuan3\Tugas\InventarisTableModelTest.java
java -cp out Pertemuan3.Tugas.InventarisTableModelTest
```

## Bukti uji
Hasil pengujian otomatis model dan skenario pengujian manual tercatat di [Laporan Pengujian](Laporan_Pengujian.md). Saat menjalankan aplikasi, ambil tangkapan layar jendela aplikasi beserta hasil pengujian manual untuk dilampirkan dalam berkas pengumpulan.

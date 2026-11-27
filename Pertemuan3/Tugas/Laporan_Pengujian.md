# Laporan Pengujian - Tugas 3

## Identitas
- **Nama:** Erik Adia Meka
- **NIM:** 243040013
- **Aplikasi:** Inventaris Barang (Java Swing)

## Bukti uji otomatis
Jalankan `InventarisTableModelTest` sesuai perintah pada README. Pengujian memeriksa nilai persediaan, deteksi kode duplikat tanpa membedakan kapital, pengecualian kode saat mengubah baris yang sama, tambah, ubah, sinkronisasi koleksi dengan tabel, dan hapus.

**Hasil eksekusi:** `Semua 9 pemeriksaan InventarisTableModel lulus.`

## Hasil uji manual dan tangkapan layar
| No. | Skenario | Hasil yang diharapkan |
|---|---|---|
| 1 | Jalankan aplikasi | Tabel menampilkan 10 barang dari tiga kategori. |
| 2 | Tambah BRG011 (Stapler), jumlah 3, harga 12000 | Baris baru muncul; nilai persediaan Rp36.000. Bukti: [01-tambah.png](bukti-uji/01-tambah.png). |
| 3 | Ubah jumlah BRG011 menjadi 10 | Tabel dan nilai persediaan mengikuti perubahan. Bukti: [02-ubah.png](bukti-uji/02-ubah.png). |
| 4 | Hapus BRG011 | Baris terpilih dihapus setelah konfirmasi; tabel kembali menampilkan 10 barang. Bukti: [03-hapus.png](bukti-uji/03-hapus.png). |
| 5 | Masukkan harga dengan format tidak valid | Data ditolak dan pesan validasi tampil. Bukti: [04-validasi-harga.png](bukti-uji/04-validasi-harga.png). |
| 6 | Klik **Hapus** tanpa memilih baris | Operasi tidak dijalankan dan pesan pemilihan baris tampil. Bukti: [05-tanpa-pilihan.png](bukti-uji/05-tanpa-pilihan.png). |

Skenario kode duplikat, angka negatif/nonangka, **Ubah** tanpa baris terpilih, dan **Bersihkan** tetap dapat diuji mengikuti instruksi tugas; tangkapan layarnya belum disertakan dalam bukti ini.

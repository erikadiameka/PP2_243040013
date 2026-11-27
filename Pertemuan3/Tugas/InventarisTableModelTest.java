package Pertemuan3.Tugas;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class InventarisTableModelTest {
    public static void main(String[] args) {
        Barang awal = new Barang("A01", "Buku", "ATK", 3, new BigDecimal("2500"));
        InventarisTableModel model = new InventarisTableModel(new ArrayList<>(List.of(awal)));

        periksa(model.getRowCount() == 1, "Model memuat barang awal");
        periksa(model.getValueAt(0, 5).equals(new BigDecimal("7500")),
                "Nilai persediaan dihitung dari jumlah dikali harga");
        periksa(model.kodeSudahDigunakan("a01", -1), "Kode duplikat tidak peka huruf besar/kecil");
        periksa(!model.kodeSudahDigunakan("A01", 0), "Kode baris yang sedang diubah boleh dipakai");

        Barang baru = new Barang("A02", "Pulpen", "ATK", 10, new BigDecimal("1500"));
        model.tambahBarang(baru);
        periksa(model.getRowCount() == 2, "Tambah memperbarui jumlah baris");

        Barang hasilUbah = new Barang("A02", "Pulpen Gel", "ATK", 5, new BigDecimal("2000"));
        model.ubahBarang(1, hasilUbah);
        periksa(model.getValueAt(1, 1).equals("Pulpen Gel"), "Ubah memperbarui tampilan tabel");
        periksa(model.getValueAt(1, 5).equals(new BigDecimal("10000")),
                "Nilai persediaan diperbarui setelah data diubah");

        model.hapusBarang(1);
        periksa(model.getRowCount() == 1, "Hapus memperbarui jumlah baris");
        periksa(model.getBarangList().size() == 1, "Koleksi model tersinkron dengan tabel");
        System.out.println("Semua 9 pemeriksaan InventarisTableModel lulus.");
    }

    private static void periksa(boolean kondisi, String keterangan) {
        if (!kondisi) {
            throw new AssertionError(keterangan);
        }
    }
}

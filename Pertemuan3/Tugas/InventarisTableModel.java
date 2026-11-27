package Pertemuan3.Tugas;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class InventarisTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {
        "Kode", "Nama", "Kategori", "Jumlah", "Harga", "Nilai Persediaan"
    };

    private final List<Barang> barangList = new ArrayList<>();

    public InventarisTableModel(List<Barang> barangAwal) {
        barangList.addAll(barangAwal);
    }

    public Barang getBarangAt(int baris) {
        return barangList.get(baris);
    }

    public List<Barang> getBarangList() {
        return List.copyOf(barangList);
    }

    public boolean kodeSudahDigunakan(String kode, int kecualiBaris) {
        for (int i = 0; i < barangList.size(); i++) {
            if (i != kecualiBaris && barangList.get(i).getKode().equalsIgnoreCase(kode)) {
                return true;
            }
        }
        return false;
    }

    public void tambahBarang(Barang barang) {
        barangList.add(barang);
        int barisBaru = barangList.size() - 1;
        fireTableRowsInserted(barisBaru, barisBaru);
    }

    public void ubahBarang(int baris, Barang barang) {
        barangList.set(baris, barang);
        fireTableRowsUpdated(baris, baris);
    }

    public void hapusBarang(int baris) {
        barangList.remove(baris);
        fireTableRowsDeleted(baris, baris);
    }

    @Override
    public int getRowCount() {
        return barangList.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return switch (kolom) {
            case 0, 1, 2 -> String.class;
            case 3 -> Integer.class;
            case 4, 5 -> BigDecimal.class;
            default -> Object.class;
        };
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Barang barang = barangList.get(baris);
        return switch (kolom) {
            case 0 -> barang.getKode();
            case 1 -> barang.getNama();
            case 2 -> barang.getKategori();
            case 3 -> barang.getJumlah();
            case 4 -> barang.getHarga();
            case 5 -> barang.getNilaiPersediaan();
            default -> throw new IndexOutOfBoundsException("Kolom tidak dikenal: " + kolom);
        };
    }

    @Override
    public boolean isCellEditable(int baris, int kolom) {
        return false;
    }
}

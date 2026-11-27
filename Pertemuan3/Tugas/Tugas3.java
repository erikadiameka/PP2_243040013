package Pertemuan3.Tugas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;

public class Tugas3 {
    private final JFrame frame = new JFrame("Tugas 3 - Inventaris Barang");
    private final JTextField kodeField = new JTextField(16);
    private final JTextField namaField = new JTextField(16);
    private final JComboBox<String> kategoriBox = new JComboBox<>(
            new String[] {"Elektronik", "ATK", "Perabot"});
    private final JTextField jumlahField = new JTextField(16);
    private final JTextField hargaField = new JTextField(16);
    private final JLabel pesanLabel = new JLabel(" ");
    private final InventarisTableModel tableModel = new InventarisTableModel(buatDataAwal());
    private final JTable table = new JTable(tableModel);

    public Tugas3() {
        siapkanTampilan();
    }

    private void siapkanTampilan() {
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel formPanel = buatForm();
        JPanel tombolPanel = buatTombol();
        JPanel sisiKiri = new JPanel(new BorderLayout(8, 8));
        sisiKiri.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 0));
        sisiKiri.add(formPanel, BorderLayout.NORTH);
        sisiKiri.add(pesanLabel, BorderLayout.CENTER);
        sisiKiri.add(tombolPanel, BorderLayout.SOUTH);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoCreateRowSorter(true);
        table.setFillsViewportHeight(true);
        aturFormatHarga(4);
        aturFormatHarga(5);

        frame.add(sisiKiri, BorderLayout.WEST);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.setSize(1000, 430);
        frame.setMinimumSize(new java.awt.Dimension(850, 380));
        frame.setLocationRelativeTo(null);

        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                isiFormDariPilihan();
            }
        });
    }

    private JPanel buatForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Data Barang"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        tambahBarisForm(panel, c, 0, "Kode:", kodeField);
        tambahBarisForm(panel, c, 1, "Nama:", namaField);
        tambahBarisForm(panel, c, 2, "Kategori:", kategoriBox);
        tambahBarisForm(panel, c, 3, "Jumlah:", jumlahField);
        tambahBarisForm(panel, c, 4, "Harga:", hargaField);
        return panel;
    }

    private void tambahBarisForm(JPanel panel, GridBagConstraints c, int baris,
                                  String label, java.awt.Component input) {
        c.gridx = 0;
        c.gridy = baris;
        c.weightx = 0;
        panel.add(new JLabel(label), c);
        c.gridx = 1;
        c.weightx = 1;
        panel.add(input, c);
    }

    private JPanel buatTombol() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        JButton tambahButton = new JButton("Tambah");
        JButton ubahButton = new JButton("Ubah");
        JButton hapusButton = new JButton("Hapus");
        JButton bersihkanButton = new JButton("Bersihkan");

        tambahButton.addActionListener(event -> tambahBarang());
        ubahButton.addActionListener(event -> ubahBarang());
        hapusButton.addActionListener(event -> hapusBarang());
        bersihkanButton.addActionListener(event -> bersihkanForm());
        panel.add(tambahButton);
        panel.add(ubahButton);
        panel.add(hapusButton);
        panel.add(bersihkanButton);
        return panel;
    }

    private void aturFormatHarga(int kolom) {
        NumberFormat format = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
            @Override
            protected void setValue(Object value) {
                setText(value instanceof BigDecimal ? format.format(value) : "");
            }
        };
        renderer.setHorizontalAlignment(JLabel.RIGHT);
        table.getColumnModel().getColumn(kolom).setCellRenderer(renderer);
    }

    private void tambahBarang() {
        Barang barang = bacaForm(-1);
        if (barang == null) {
            return;
        }
        tableModel.tambahBarang(barang);
        bersihkanForm();
        tampilkanPesan("Barang berhasil ditambahkan.", false);
    }

    private void ubahBarang() {
        int baris = getBarisModelTerpilih();
        if (baris < 0) {
            tampilkanPesan("Pilih baris barang yang akan diubah.", true);
            return;
        }
        Barang barang = bacaForm(baris);
        if (barang == null) {
            return;
        }
        tableModel.ubahBarang(baris, barang);
        bersihkanForm();
        tampilkanPesan("Barang berhasil diubah.", false);
    }

    private void hapusBarang() {
        int baris = getBarisModelTerpilih();
        if (baris < 0) {
            tampilkanPesan("Pilih baris barang yang akan dihapus.", true);
            return;
        }

        Barang barang = tableModel.getBarangAt(baris);
        int pilihan = JOptionPane.showConfirmDialog(
                frame,
                "Hapus barang \"" + barang.getNama() + "\" (" + barang.getKode() + ")?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (pilihan == JOptionPane.YES_OPTION) {
            tableModel.hapusBarang(baris);
            bersihkanForm();
            tampilkanPesan("Barang berhasil dihapus.", false);
        }
    }

    private Barang bacaForm(int barisYangDiubah) {
        String kode = kodeField.getText().trim();
        String nama = namaField.getText().trim();
        String kategori = (String) kategoriBox.getSelectedItem();
        String jumlahText = jumlahField.getText().trim();
        String hargaText = hargaField.getText().trim();

        if (kode.isEmpty()) {
            return gagalValidasi("Kode wajib diisi.", kodeField);
        }
        if (nama.isEmpty()) {
            return gagalValidasi("Nama wajib diisi.", namaField);
        }
        if (tableModel.kodeSudahDigunakan(kode, barisYangDiubah)) {
            return gagalValidasi("Kode barang sudah digunakan.", kodeField);
        }

        int jumlah;
        try {
            jumlah = Integer.parseInt(jumlahText);
            if (jumlah < 0) {
                return gagalValidasi("Jumlah harus berupa bilangan bulat >= 0.", jumlahField);
            }
        } catch (NumberFormatException exception) {
            return gagalValidasi("Jumlah harus berupa bilangan bulat yang valid.", jumlahField);
        }

        BigDecimal harga;
        try {
            harga = new BigDecimal(hargaText);
            if (harga.signum() < 0) {
                return gagalValidasi("Harga tidak boleh negatif.", hargaField);
            }
        } catch (NumberFormatException exception) {
            return gagalValidasi("Harga harus berupa angka yang valid.", hargaField);
        }

        return new Barang(kode, nama, kategori, jumlah, harga);
    }

    private Barang gagalValidasi(String pesan, JTextField field) {
        tampilkanPesan(pesan, true);
        field.requestFocusInWindow();
        return null;
    }

    private int getBarisModelTerpilih() {
        int barisTampilan = table.getSelectedRow();
        return barisTampilan < 0 ? -1 : table.convertRowIndexToModel(barisTampilan);
    }

    private void isiFormDariPilihan() {
        int baris = getBarisModelTerpilih();
        if (baris < 0) {
            return;
        }
        Barang barang = tableModel.getBarangAt(baris);
        kodeField.setText(barang.getKode());
        namaField.setText(barang.getNama());
        kategoriBox.setSelectedItem(barang.getKategori());
        jumlahField.setText(Integer.toString(barang.getJumlah()));
        hargaField.setText(barang.getHarga().toPlainString());
        tampilkanPesan("Baris terpilih dimuat ke form.", false);
    }

    private void bersihkanForm() {
        table.clearSelection();
        kodeField.setText("");
        namaField.setText("");
        kategoriBox.setSelectedIndex(0);
        jumlahField.setText("");
        hargaField.setText("");
        tampilkanPesan(" ", false);
        kodeField.requestFocusInWindow();
    }

    private void tampilkanPesan(String pesan, boolean error) {
        pesanLabel.setText(pesan);
        pesanLabel.setForeground(error ? Color.RED : new Color(0, 110, 50));
    }

    private static List<Barang> buatDataAwal() {
        return List.of(
                new Barang("BRG001", "Keyboard", "Elektronik", 12, new BigDecimal("175000")),
                new Barang("BRG002", "Mouse", "Elektronik", 20, new BigDecimal("85000")),
                new Barang("BRG003", "Monitor", "Elektronik", 5, new BigDecimal("1850000")),
                new Barang("BRG004", "Flashdisk 32GB", "Elektronik", 18, new BigDecimal("65000")),
                new Barang("BRG005", "Buku Tulis", "ATK", 40, new BigDecimal("5000")),
                new Barang("BRG006", "Pulpen", "ATK", 60, new BigDecimal("3000")),
                new Barang("BRG007", "Map Plastik", "ATK", 25, new BigDecimal("4000")),
                new Barang("BRG008", "Kertas A4", "ATK", 15, new BigDecimal("55000")),
                new Barang("BRG009", "Kursi Lipat", "Perabot", 8, new BigDecimal("225000")),
                new Barang("BRG010", "Meja Kerja", "Perabot", 4, new BigDecimal("750000"))
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Tugas3 aplikasi = new Tugas3();
            aplikasi.frame.setVisible(true);
        });
    }
}

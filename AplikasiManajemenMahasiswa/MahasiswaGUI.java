import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class MahasiswaGUI extends JFrame {
    private MahasiswaManager manager;

    private JTextField txtNim;
    private JTextField txtNama;
    private JTextField txtJurusan;

    private JButton btnTambah;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnSimpanCSV;

    private JTable tableMahasiswa;
    private DefaultTableModel tableModel;

    public MahasiswaGUI(MahasiswaManager manager) {
        this.manager = manager;

        setTitle("Aplikasi Manajemen Data Mahasiswa");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        initKomponen();
        initEvent();
        muatUlangTabel();
    }

    private void initKomponen() {
        // Panel input (3 baris x 2 kolom)
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 8, 8));
        panelInput.setBorder(BorderFactory.createTitledBorder("Form Data Mahasiswa"));

        txtNim = new JTextField();
        txtNama = new JTextField();
        txtJurusan = new JTextField();

        panelInput.add(new JLabel("NIM:"));
        panelInput.add(txtNim);
        panelInput.add(new JLabel("Nama:"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Jurusan:"));
        panelInput.add(txtJurusan);

        // Panel tombol aksi
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        btnTambah = new JButton("Tambah");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnSimpanCSV = new JButton("Simpan CSV");

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnSimpanCSV);

        // Gabungkan panel input dan tombol di bagian atas
        JPanel panelAtas = new JPanel(new BorderLayout(5, 5));
        panelAtas.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        // Tabel data mahasiswa
        String[] kolom = {"NIM", "Nama", "Jurusan"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableMahasiswa = new JTable(tableModel);
        tableMahasiswa.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(tableMahasiswa);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Mahasiswa"));

        JPanel panelTengah = new JPanel(new BorderLayout());
        panelTengah.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        panelTengah.add(scrollPane, BorderLayout.CENTER);

        add(panelAtas, BorderLayout.NORTH);
        add(panelTengah, BorderLayout.CENTER);
    }

    private void initEvent() {
        // Saat baris tabel dipilih, tampilkan datanya ke JTextField
        tableMahasiswa.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = tableMahasiswa.getSelectedRow();
                if (selectedRow >= 0) {
                    txtNim.setText(tableModel.getValueAt(selectedRow, 0).toString());
                    txtNama.setText(tableModel.getValueAt(selectedRow, 1).toString());
                    txtJurusan.setText(tableModel.getValueAt(selectedRow, 2).toString());
                }
            }
        });

        // Tombol Tambah (Create)
        btnTambah.addActionListener(e -> tambahData());

        // Tombol Ubah (Update)
        btnUbah.addActionListener(e -> ubahData());

        // Tombol Hapus (Delete)
        btnHapus.addActionListener(e -> hapusData());

        // Tombol Simpan CSV
        btnSimpanCSV.addActionListener(e -> simpanCSV());
    }

    private void tambahData() {
        String nim = txtNim.getText().trim();
        String nama = txtNama.getText().trim();
        String jurusan = txtJurusan.getText().trim();

        if (!validasiInput(nim, nama, jurusan)) {
            return;
        }

        Mahasiswa m = new Mahasiswa(nim, nama, jurusan);
        manager.tambahMahasiswa(m);
        muatUlangTabel();
        bersihkanForm();

        JOptionPane.showMessageDialog(this, "Data mahasiswa berhasil ditambahkan.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void ubahData() {
        int selectedRow = tableMahasiswa.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Silakan pilih baris data mahasiswa terlebih dahulu.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String nim = txtNim.getText().trim();
        String nama = txtNama.getText().trim();
        String jurusan = txtJurusan.getText().trim();

        if (!validasiInput(nim, nama, jurusan)) {
            return;
        }

        Mahasiswa m = new Mahasiswa(nim, nama, jurusan);
        manager.ubahMahasiswa(selectedRow, m);
        muatUlangTabel();
        bersihkanForm();

        JOptionPane.showMessageDialog(this, "Data mahasiswa berhasil diubah.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    private void hapusData() {
        int selectedRow = tableMahasiswa.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Silakan pilih baris data mahasiswa terlebih dahulu.", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus data mahasiswa yang dipilih?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            manager.hapusMahasiswa(selectedRow);
            muatUlangTabel();
            bersihkanForm();

            JOptionPane.showMessageDialog(this, "Data mahasiswa berhasil dihapus.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void simpanCSV() {
        try {
            manager.simpanKeCSV("data_mahasiswa.csv");
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke data_mahasiswa.csv.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat menyimpan CSV:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean validasiInput(String nim, String nama, String jurusan) {
        if (nim.isEmpty() || nama.isEmpty() || jurusan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "NIM, Nama, dan Jurusan tidak boleh kosong.", "Validasi Input", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void muatUlangTabel() {
        tableModel.setRowCount(0);
        for (Mahasiswa m : manager.getDaftarMahasiswa()) {
            Object[] baris = {m.getNim(), m.getNama(), m.getJurusan()};
            tableModel.addRow(baris);
        }
    }

    private void bersihkanForm() {
        txtNim.setText("");
        txtNama.setText("");
        txtJurusan.setText("");
        tableMahasiswa.clearSelection();
        txtNim.requestFocus();
    }
}
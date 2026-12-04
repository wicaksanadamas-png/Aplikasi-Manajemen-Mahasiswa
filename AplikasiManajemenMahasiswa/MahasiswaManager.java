import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class MahasiswaManager {
    private ArrayList<Mahasiswa> daftarMahasiswa;

    public MahasiswaManager() {
        daftarMahasiswa = new ArrayList<>();
    }

    public ArrayList<Mahasiswa> getDaftarMahasiswa() {
        return daftarMahasiswa;
    }

    // Create: menambah data ke ArrayList
    public void tambahMahasiswa(Mahasiswa m) {
        daftarMahasiswa.add(m);
    }

    // Update: mengubah data pada index tertentu di ArrayList
    public void ubahMahasiswa(int index, Mahasiswa m) {
        if (index >= 0 && index < daftarMahasiswa.size()) {
            daftarMahasiswa.set(index, m);
        }
    }

    // Delete: menghapus data pada index tertentu dari ArrayList
    public void hapusMahasiswa(int index) {
        if (index >= 0 && index < daftarMahasiswa.size()) {
            daftarMahasiswa.remove(index);
        }
    }

    // Save CSV: menyimpan seluruh isi ArrayList ke file CSV
    public void simpanKeCSV(String namaFile) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            // Menulis header kolom CSV
            writer.write("NIM,Nama,Jurusan");
            writer.newLine();

            // Menulis seluruh data mahasiswa dari ArrayList
            for (Mahasiswa m : daftarMahasiswa) {
                writer.write(escapeCSV(m.getNim()) + ","
                        + escapeCSV(m.getNama()) + ","
                        + escapeCSV(m.getJurusan()));
                writer.newLine();
            }
        } catch (IOException e) {
            throw new IOException("Gagal menyimpan file CSV: " + e.getMessage(), e);
        }
    }

    // Membantu mengamankan teks jika mengandung koma atau tanda kutip
    private String escapeCSV(String nilai) {
        if (nilai == null) {
            return "";
        }
        if (nilai.contains(",") || nilai.contains("\"")) {
            return "\"" + nilai.replace("\"", "\"\"") + "\"";
        }
        return nilai;
    }
}
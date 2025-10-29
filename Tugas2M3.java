import java.util.ArrayList;

/**
 * Class Note merepresentasikan satu catatan atau tugas yang bisa memiliki deadline.
 */
class Note {
    private String judul;
    private String keterangan;
    private Deadline deadline;

    /**
     * Konstruktor untuk membuat objek Note baru.
     * @param judul, judul catatan
     * @param keterangan, keterangan atau deskripsi catatan
     */
    public Note(String judul, String keterangan) {
        this.setJudul(judul);
        this.setKeterangan(keterangan);
    }

    /**
     * Menambahkan deadline ke catatan.
     * @param deadline objek Deadline yang ingin ditambahkan
     */
    public void addDeadline(Deadline deadline) {
        this.setDeadline(deadline);
    }

    /**
     * Menampilkan isi catatan beserta deadline (jika ada).
     * @param today tanggal hari ini yang digunakan untuk menghitung sisa waktu
     */
    public void showTodoList(Deadline today) {
        System.out.println("Judul: " + getJudul());
        System.out.println("Keterangan: " + getKeterangan());

        if (getDeadline() != null) {
            System.out.print("Deadline: ");
            getDeadline().showDeadline();
            getDeadline().daysLeft(today);
        } else {
            System.out.println("(Belum ada deadline)");
        }
    }

    /**
     * Mengambil judul catatan.
     * @return judul catatan
     */
    public String getJudul() {
        return judul;
    }

    /**
     * Mengatur judul catatan.
     * @param judul judul baru yang akan diset
     */
    public void setJudul(String judul) {
        this.judul = judul;
    }

    /**
     * Mengambil keterangan catatan.
     * @return keterangan catatan
     */
    public String getKeterangan() {
        return keterangan;
    }

    /**
     * Mengatur keterangan catatan.
     * @param keterangan deskripsi baru catatan
     */
    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    /**
     * Mengambil objek deadline yang terpasang.
     * @return objek Deadline atau null jika belum ada
     */
    public Deadline getDeadline() {
        return deadline;
    }

    /**
     * Mengatur deadline catatan.
     * @param deadline objek Deadline yang akan diset
     */
    public void setDeadline(Deadline deadline) {
        this.deadline = deadline;
    }
}


/**
 * Class Deadline merepresentasikan tanggal jatuh tempo sebuah catatan.
 */
class Deadline {
    public static final int MAKE_ABSOLUT = -1;
    private String hari;
    private int tanggal;
    private String bulan;
    private int tahun;

    /**
     * Konstruktor untuk membuat objek Deadline.
     * @param hari nama hari
     * @param tanggal tanggal (1–31)
     * @param bulan nama bulan
     * @param tahun tahun (misal 2025)
     */
    public Deadline(String hari, int tanggal, String bulan, int tahun) {
        this.setHari(hari);
        this.setTanggal(tanggal);
        this.setBulan(bulan);
        this.setTahun(tahun);
    }


    /**
     * Menampilkan tanggal deadline dalam format lengkap.
     */
    public void showDeadline() {
        System.out.println(getHari() + ", " + getTanggal() + " " + getBulan() + " " + getTahun());
    }

    /**
     * Menghitung selisih hari antara deadline dan tanggal hari ini,
     * lalu menampilkan sisa waktu atau status keterlambatan.
     * @param today objek Deadline yang merepresentasikan tanggal hari ini
     */
    public void daysLeft(Deadline today) {
        int selisih = getTanggal() - today.getTanggal();

        if (selisih > 0) {
            System.out.println("Sisa waktu: " + selisih + " hari lagi.");
        } else if (selisih == 0) {
            System.out.println("Deadline hari ini!");
        } else {
            System.out.println("Deadline sudah lewat " + lewatBatas(selisih) + " hari lalu.");
        }
    }

    /**
     * Mengubah nilai selisih negatif menjadi positif.
     * @param selisih selisih tanggal (bisa negatif)
     * @return nilai absolut dari selisih
     */
    private static int lewatBatas(int selisih) {
        return selisih * MAKE_ABSOLUT;
    }

    /**
     * @return nama hari deadline
     */
    public String getHari() {
        return hari;
    }

    /**
     * @param hari nama hari yang akan diset
     */
    public void setHari(String hari) {
        this.hari = hari;
    }

    /**
     * @return tanggal deadline
     */
    public int getTanggal() {
        return tanggal;
    }

    /**
     * @param tanggal tanggal baru yang akan diset
     */
    public void setTanggal(int tanggal) {
        this.tanggal = tanggal;
    }

    /**
     * @return nama bulan deadline
     */
    public String getBulan() {
        return bulan;
    }

    /**
     * @param bulan nama bulan baru yang akan diset
     */
    public void setBulan(String bulan) {
        this.bulan = bulan;
    }

    /**
     * @return tahun deadline
     */
    public int getTahun() {
        return tahun;
    }

    /**
     * @param tahun tahun baru yang akan diset
     */
    public void setTahun(int tahun) {
        this.tahun = tahun;
    }
}

/**
 * Class TodoManager bertugas mengatur daftar catatan (Note)
 * dan menampilkan seluruh daftar yang dimiliki.
 */
class TodoManager {
    private ArrayList<Note> notes;
    private Deadline today;


    /**
     * Konstruktor untuk inisialisasi TodoManager dengan tanggal hari ini.
     */
    public TodoManager() {
        notes = new ArrayList<>();
        today = new Deadline("Minggu", 12, "Oktober", 2025);
    }


    /**
     * Menambahkan catatan baru ke dalam daftar.
     * @param note objek Note yang ingin ditambahkan
     */
    public void tambahCatatan(Note note) {
        notes.add(note);
    }

    /**
     * Menampilkan semua catatan dan status deadlinenya.
     */
    public void tampilkanSemuaCatatan() {
        System.out.println("Tanggal Hari Ini: " + today.getTanggal() + " " + today.getBulan() + " " + today.getTahun());
        System.out.println();
        System.out.println("=== Daftar Catatan ===");

        for (int i = 0; i < notes.size(); i++) {
            System.out.print((i + 1) + ". ");
            notes.get(i).showTodoList(today);
            System.out.println("----------------------");
        }
    }
}

class Tugas3M2Bef {
}

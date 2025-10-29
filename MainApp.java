
/**
 * Kelas utama MainApp untuk menjalankan program to-do list.
 */
public class MainApp {
    public static void main(String[] args) {
        TodoManager manager = new TodoManager();

        Note note1 = new Note("Nugas", "Demo Pemlan");
        Note note2 = new Note("Rapat", "Raval Mingguan");
        Note note3 = new Note("Double Date", "Di alun-alun");
        Note note4 = new Note("Nonton", "Film Komang");

        note1.addDeadline(new Deadline("Minggu", 14, "Oktober", 2025));
        note2.addDeadline(new Deadline("Rabu", 10, "Oktober", 2025));
        note4.addDeadline(new Deadline("Kamis", 11, "Oktober", 2025));

        manager.tambahCatatan(note1);
        manager.tambahCatatan(note2);
        manager.tambahCatatan(note3);

        manager.tampilkanSemuaCatatan();
    }
}
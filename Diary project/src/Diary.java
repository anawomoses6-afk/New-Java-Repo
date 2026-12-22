import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Diary {

    private String ownerName;
    private String password;
    private boolean isLocked;
    private List<Entry> entries;
    private int idCounter;

    public Diary(String ownerName, String password) {
        this.ownerName = ownerName;
        this.password = password;
        this.isLocked = true;
        this.entries = new ArrayList<>();
        this.idCounter = 1;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void unlockDiary(String password) {
        this.isLocked = !this.password.equals(password);
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public void lockDiary() {
        isLocked = true;
    }

    public Entry createEntry(String title, String body) {
        Optional.of(isLocked)
                .filter(locked -> locked)
                .ifPresent(locked -> {
                    throw new IllegalStateException("Diary is locked");
                });

        Entry entry = new Entry(idCounter, title, body);

        entries.add(entry);

        idCounter++;

        return entry;
    }

    public Entry findEntryById(int id) {
        Optional.of(isLocked)
                .filter(locked -> locked)
                .ifPresent(locked -> {
                    throw new IllegalStateException("Diary is locked");
                });

        return entries.stream()
                .filter(entry -> entry.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void updateEntry(int id, String newTitle, String newBody) {
        Entry entry = findEntryById(id);

        Optional.ofNullable(entry)
                .orElseThrow(() -> new IllegalArgumentException("Entry not found"));

        entry.updateEntry(newTitle, newBody);
    }

    public void deleteEntry(int id) {
        Entry entry = findEntryById(id);

        Optional.ofNullable(entry)
                .orElseThrow(() -> new IllegalArgumentException("Entry not found"));

        entries.remove(entry);
    }
}
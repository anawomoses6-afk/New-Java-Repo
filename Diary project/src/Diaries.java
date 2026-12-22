import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private List<Diary> diaries;

    public Diaries() {
        diaries = new ArrayList<>();
    }

    public void add(String username, String password) {
        Diary diary = new Diary(username, password);
        diaries.add(diary);
    }

    public Diary findByUsername(String username) {
        return diaries.stream()
                .filter(diary -> diary.getOwnerName().equals(username))
                .findFirst()
                .orElse(null);
    }

    public void delete(String username, String password) {
        Diary diary = findByUsername(username);

        java.util.Optional.ofNullable(diary)
                .filter(d -> d.checkPassword(password))
                .ifPresent(diaries::remove);
    }
}
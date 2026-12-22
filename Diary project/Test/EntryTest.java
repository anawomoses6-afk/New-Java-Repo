import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class EntryTest {

    @Test
    void testThatEntryCanBeCreated() {
        Entry entry = new Entry(1, "My First Day", "Today was a good day.");

        assertNotNull(entry);
    }

    @Test
    void testThatEntryHasCorrectId() {
        Entry entry = new Entry(1, "My First Day", "Today was a good day.");

        assertEquals(1, entry.getId());
    }

    @Test
    void testThatEntryHasCorrectTitle() {
        Entry entry = new Entry(1, "My First Day", "Today was a good day.");

        assertEquals("My First Day", entry.getTitle());
    }

    @Test
    void testThatEntryHasCorrectBody() {
        Entry entry = new Entry(1, "My First Day", "Today was a good day.");

        assertEquals("Today was a good day.", entry.getBody());
    }

    @Test
    void testThatEntryRecordsDateCreated() {
        Entry entry = new Entry(1, "My First Day", "Today was a good day.");

        assertNotNull(entry.getDateCreated());
        assertTrue(entry.getDateCreated().isBefore(LocalDateTime.now())
                        || entry.getDateCreated().isEqual(LocalDateTime.now())
        );
    }
}
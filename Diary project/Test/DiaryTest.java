import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {

    private Diary diary;

    @BeforeEach
    void setUp() {
        diary = new Diary("Moses", "1234");
    }

    @Test
    void testThatDiaryCanBeCreated() {
        assertNotNull(diary);
    }

    @Test
    void testThatDiaryHasCorrectOwnerName() {
        assertEquals("Moses", diary.getOwnerName());
    }

    @Test
    void testThatDiaryIsLockedWhenCreated() {
        assertTrue(diary.isLocked());
    }

    @Test
    void testThatDiaryCanBeUnlockedWithCorrectPassword() {
        diary.unlockDiary("1234");

        assertFalse(diary.isLocked());
    }

    @Test
    void testThatDiaryCannotBeUnlockedWithWrongPassword() {
        diary.unlockDiary("0000");

        assertTrue(diary.isLocked());
    }

    @Test
    void testThatDiaryCanBeLocked() {
        diary.unlockDiary("1234");

        diary.lockDiary();

        assertTrue(diary.isLocked());
    }

    @Test
    void testThatEntryCanBeCreated() {
        diary.unlockDiary("1234");

        Entry entry = diary.createEntry(
                "My First Day",
                "Today was a good day."
        );

        assertNotNull(entry);
        assertEquals("My First Day", entry.getTitle());
        assertEquals("Today was a good day.", entry.getBody());
    }

    @Test
    void testThatEntryCanBeFoundById() {
        diary.unlockDiary("1234");

        Entry createdEntry = diary.createEntry(
                "My First Day",
                "Today was a good day."
        );

        Entry foundEntry = diary.findEntryById(createdEntry.getId());

        assertNotNull(foundEntry);
        assertEquals(createdEntry.getId(), foundEntry.getId());
    }

    @Test
    void testThatEntryCannotBeUpdatedWhenDiaryIsLocked() {
        diary.unlockDiary("1234");

        Entry entry = diary.createEntry("Title", "Body");

        diary.lockDiary();

        assertThrows(IllegalStateException.class, () ->
                diary.updateEntry(entry.getId(), "New Title", "New Body")
        );
    }

    @Test
    void testThatEntryCanBeDeleted() {
        diary.unlockDiary("1234");

        Entry entry = diary.createEntry(
                "My First Day",
                "Today was a good day."
        );

        diary.deleteEntry(entry.getId());

        Entry deletedEntry = diary.findEntryById(entry.getId());

        assertNull(deletedEntry);
    }
}
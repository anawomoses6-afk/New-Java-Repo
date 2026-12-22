import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {

    private Diaries diaries;

    @BeforeEach
    public void setUp() {
        diaries = new Diaries();
    }

    @Test
    public void testThatDiaryCanBeAdded() {
        diaries.add("Moses", "1234");

        Diary diary = diaries.findByUsername("Moses");

        assertNotNull(diary);
        assertEquals("Moses", diary.getOwnerName());
    }

    @Test
    public void testThatDiaryCanBeFoundByUsername() {
        diaries.add("Moses", "1234");

        Diary diary = diaries.findByUsername("Moses");

        assertNotNull(diary);
        assertEquals("Moses", diary.getOwnerName());
    }

    @Test
    public void testThatNonExistingDiaryReturnsNull() {
        Diary diary = diaries.findByUsername("John");

        assertNull(diary);
    }

    @Test
    public void testThatDiaryCanBeDeletedWithCorrectPassword() {
        diaries.add("Moses", "1234");

        diaries.delete("Moses", "1234");

        assertNull(diaries.findByUsername("Moses"));
    }

    @Test
    public void testThatDiaryCannotBeDeletedWithIncorrectPassword() {
        diaries.add("Moses", "1234");

        diaries.delete("Moses", "wrongPassword");

        assertNotNull(diaries.findByUsername("Moses"));
    }

    @Test
    public void testThatDeletingNonExistingDiaryDoesNothing() {
        diaries.delete("John", "1234");

        assertNull(diaries.findByUsername("John"));
    }
}
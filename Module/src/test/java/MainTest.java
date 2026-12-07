import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testEmptyTable() {
        HashTable<Integer, String> table = HashTable.emptyTable();

        assertEquals(0, table.size());
        assertNull(table.entries());
    }

    @Test
    void testGetItem() {
        HashTable<Integer, String> table = HashTable.emptyTable();
        table.setItem(1, "one");
        table.setItem(11, "eleven");

        assertEquals("one", table.getItem(1));
        assertEquals("eleven", table.getItem(11));
        assertThrows(IllegalArgumentException.class, () -> table.getItem(21));
    }

    @Test
    void testSetItem() {
        HashTable<Integer, String> table = HashTable.emptyTable();

        for (int key = 0; key < 10; key++) {
            table.setItem(key, "value " + key);
        }

        table.setItem(0, "updated");
        assertEquals("updated", table.getItem(0));
        assertEquals(10, table.size());

        table.setItem(10, "value 10");
        assertEquals(11, table.size());
        assertEquals("updated", table.getItem(0));

        for (int key = 1; key <= 10; key++) {
            assertEquals("value " + key, table.getItem(key));
        }
    }

    @Test
    void testRemoveItem() {
        HashTable<Integer, String> table = HashTable.emptyTable();
        table.setItem(1, "one");
        table.setItem(11, "eleven");

        assertEquals("one", table.removeItem(1));
        assertFalse(table.contains(1));
        assertEquals("eleven", table.getItem(11));
        assertEquals(1, table.size());

        assertThrows(IllegalArgumentException.class, () -> table.removeItem(1));
        assertEquals(1, table.size());
    }

    @Test
    void testContains() {
        HashTable<Integer, String> table = HashTable.emptyTable();
        table.setItem(-1, "negative one");

        assertTrue(table.contains(-1));
        assertFalse(table.contains(9));
    }

    @Test
    void testSize() {
        HashTable<Integer, String> table = HashTable.emptyTable();
        assertEquals(0, table.size());

        table.setItem(1, "one");
        table.setItem(2, "two");
        assertEquals(2, table.size());

        table.setItem(1, "updated");
        assertEquals(2, table.size());

        table.removeItem(2);
        assertEquals(1, table.size());
    }

    @Test
    void testEntries() {
        HashTable<Integer, String> table = HashTable.emptyTable();
        table.setItem(1, "one");
        table.setItem(11, "eleven");
        table.setItem(2, "two");

        Map<Integer, String> actual = new HashMap<>();
        HashNode<Integer, String> current = table.entries();

        while (current != null) {
            assertFalse(actual.containsKey(current.key()));
            actual.put(current.key(), current.value());
            current = current.rest();
        }

        assertEquals(Map.of(1, "one", 11, "eleven", 2, "two"), actual);
    }



}

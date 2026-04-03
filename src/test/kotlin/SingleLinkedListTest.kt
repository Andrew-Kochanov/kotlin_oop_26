import org.example.SingleLinkedList
import org.example.SingleLinkedList.Companion.singleLinkedListOf
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class SingleLinkedListTest {

    private lateinit var list: SingleLinkedList
    private lateinit var list2: SingleLinkedList

    @BeforeEach
    fun setUp() {
        list = SingleLinkedList()
    }

    @Test
    fun `add elements`() {
        list.add(1)
        list.add(2)
        list.add(3)

        assertEquals(3, list.size)
        for (i in list.withIndex()) {
            assertEquals(i.index + 1, i.value)
        }
    }

    @Test
    fun `add negative elements`() {
        list.add(-1)
        list.add(-2)
        list.add(-3)

        assertEquals(3, list.size)
        for (i in list.withIndex()) {
            assertEquals(-(i.index + 1), i.value)
        }
    }

    @Test
    fun `addFirst works correctly`() {
        list.add(2)
        list.addFirst(1)

        assertEquals(1, list[0])
        assertEquals(2, list[1])
    }

    @Test
    fun `addFirst negative elements works correctly`() {
        list.add(-2)
        list.addFirst(-11)

        assertEquals(-11, list[0])
        assertEquals(-2, list[1])
    }

    @Test
    fun `remove element`() {
        list.add(1)
        list.add(2)
        list.add(3)

        assertTrue(list.remove(2))
        assertEquals(2, list.size)
        assertEquals(1, list[0])
        assertEquals(3, list[1])
    }

    @Test
    fun `remove element from empty list`() {
        assertEquals(false,(list.remove(2)) )
    }

    @Test
    fun `remove non-existing element`() {
        list.add(1)
        list.add(2)

        val removed = list.remove(3)
        assertFalse(removed)
        assertEquals(2, list.size)
    }

    @Test
    fun `contains works`() {
        list.add(1)
        list.add(2)

        assertTrue(list.contains(1))
        assertFalse(list.contains(3))
    }

    @Test
    fun `get by index`() {
        list.add(10)
        list.add(20)
        list.add(30)

        assertEquals(10, list[0])
        assertEquals(20, list[1])
        assertEquals(30, list[2])
    }

    @Test
    fun `get throws exception on invalid index`() {
        list.add(10)
        list[0]

        assertThrows(IndexOutOfBoundsException::class.java) {
            list[5]
        }
    }

    @Test
    fun `get throws exception in empty list`() {
        assertThrows(IndexOutOfBoundsException::class.java) {
            list[10000]
        }
    }

    @Test
    fun `indexOf works`() {
        list.add(10)
        list.add(20)
        list.add(30)

        assertEquals(1, list.indexOf(20))
    }

    @Test
    fun `indexOf works in empty list`() {
        assertEquals(-1, list.indexOf(69))
    }

    @Test
    fun `set works`() {
        list.add(10)
        list.add(20)
        list.add(30)

        list[2] = 5
        assertEquals(5, list[2])
    }

    @Test
    fun `set works in empty list`() {
        assertThrows(IndexOutOfBoundsException::class.java){
            list[1] = 68
        }
    }

    @Test
    fun `create list with some elements`(){
        list2 = singleLinkedListOf(2, 3)
        assertEquals(2, list2[0])
        assertEquals(3, list2[1])
    }
}

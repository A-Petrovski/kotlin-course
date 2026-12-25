package lessons.lesson30.homework

import org.junit.jupiter.api.*
import petrovsky.lessons.lesson30.homework.InventoryManager
import kotlin.test.Ignore
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class InventoryManagerTest {

    private lateinit var inventoryManager: InventoryManager

    @BeforeEach
    fun setUp() {
        inventoryManager = InventoryManager(10)
    }


    @Test
    fun getItemCountTrue() = with(inventoryManager) {
        addItem("Item1", 5)
        assertEquals(5, getItemCount("Item1"))
    }

    @Test
    fun getItemCountNotExists() = with(inventoryManager) {
        assertEquals(0, getItemCount("Item2"))
    }

    @Test
    fun addItemException(): Unit = with(inventoryManager) {
        assertThrows<IllegalStateException> {
            addItem("Item3", 11)
        }
    }

    @Test
    fun addItemFirstAttempt() = with(inventoryManager) {
        val itemName2 = "Item5"
        val defaultValue = getItemCount(itemName2)
        addItem(itemName2, 5)
        assertEquals(5, getItemCount(itemName2))
    }

    @Test
    fun addItemSecondAttempt() = with(inventoryManager) {
        addItem("Item6", 3)
        addItem("Item6", 4)
        assertEquals(7, getItemCount("Item6"))
    }

    @Nested
    inner class RemoveItemsTests {
        @BeforeEach
        fun addInitialItems() = with(inventoryManager) {
            addItem("Item1", 5)
            addItem("Item2", 1)
            addItem("Item3",3)
        }

        @Test
        fun removeItemPositiveNotFull(): Unit = with(inventoryManager) {
            val result = removeItem("Item3", 2)
            assertEquals(1, getItemCount("Item3"))
            assertTrue(result)
        }
        @Test
        fun removeItemPositiveFull(): Unit = with(inventoryManager) {
            val result = removeItem("Item1",5)
            assertEquals(0, getItemCount("Item1"))
            assertTrue(result)
        }
        @Test
        fun removeItemNoName(): Unit = with(inventoryManager) {
            val result = removeItem("Item4", 2)
            assertFalse(result)
        }
        @Test
        fun removeItemNoCapacity(): Unit = with(inventoryManager) {
            val result = removeItem("Item1",7)
            assertFalse(result)
        }
        @Test
        fun checkCapacityTrow(): Unit = with(inventoryManager) {
            val exception = assertThrows<IllegalStateException> {
                checkCapacity(10)
            }
            assertEquals("Количество инвентаря не должно превышать 10 единиц", exception.message)
        }
        @Test
        fun checkCapacityPositive(): Unit = with(inventoryManager) {
            assertDoesNotThrow {
                checkCapacity(1)
            }
        }
    }


}
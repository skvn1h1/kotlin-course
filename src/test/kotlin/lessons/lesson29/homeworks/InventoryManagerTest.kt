package lessons.lesson29.homeworks

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class InventoryManagerTest {

    private lateinit var inventory: InventoryManager

    @BeforeEach
    fun setUp() {
        inventory = InventoryManager(CAPACITY)
    }

    // getItemCount

    @Test
    fun shouldReturnZeroWhenItemDoesNotExist() {
        assertEquals(0, inventory.getItemCount("Яблоки"))
    }

    @Test
    fun shouldReturnItemCountAfterAdding() {
        inventory.addItem("Яблоки", 4)
        assertEquals(4, inventory.getItemCount("Яблоки"))
    }

    @Test
    fun shouldReturnRemainingCountAfterPartialRemoval() {
        inventory.addItem("Яблоки", 5)
        inventory.removeItem("Яблоки", 2)
        assertEquals(3, inventory.getItemCount("Яблоки"))
    }

    @Test
    fun shouldReturnZeroAfterAllItemsRemoved() {
        inventory.addItem("Яблоки", 5)
        inventory.removeItem("Яблоки", 5)
        assertEquals(0, inventory.getItemCount("Яблоки"))
    }

    // addItem

    @Test
    fun shouldAddNewItem() {
        inventory.addItem("Молоко", 3)
        assertEquals(3, inventory.getItemCount("Молоко"))
    }

    @Test
    fun shouldAccumulateQuantityWhenAddingExistingItem() {
        inventory.addItem("Молоко", 3)
        inventory.addItem("Молоко", 2)
        assertEquals(5, inventory.getItemCount("Молоко"))
    }

    @Test
    fun shouldKeepDifferentItemsSeparately() {
        inventory.addItem("Молоко", 3)
        inventory.addItem("Хлеб", 2)
        assertEquals(3, inventory.getItemCount("Молоко"))
        assertEquals(2, inventory.getItemCount("Хлеб"))
    }

    @Test
    fun shouldThrowWhenAddingExceedsCapacity() {
        val exception = assertThrows(IllegalStateException::class.java) {
            inventory.addItem("Сахар", CAPACITY + 1)
        }
        assertEquals("Количество инвентаря не должно превышать $CAPACITY единиц", exception.message)
    }

    @Test
    fun shouldAllowFillingInventoryToExactCapacity() {
        inventory.addItem("Сахар", CAPACITY)
        assertEquals(CAPACITY, inventory.getItemCount("Сахар"))
    }

    @Test
    fun shouldNotChangeInventoryWhenAddingExceedsCapacity() {
        inventory.addItem("Молоко", 7)
        assertThrows(IllegalStateException::class.java) {
            inventory.addItem("Молоко", 4)
        }
        assertEquals(7, inventory.getItemCount("Молоко"))
    }

    @Test
    fun shouldThrowWhenAddingNonPositiveQuantity() {
        assertThrows(IllegalArgumentException::class.java) {
            inventory.addItem("Молоко", 0)
        }
        assertThrows(IllegalArgumentException::class.java) {
            inventory.addItem("Молоко", -2)
        }
    }

    // removeItem

    @Test
    fun shouldReturnFalseWhenRemovingMissingItem() {
        assertFalse(inventory.removeItem("Яблоки", 1))
        assertEquals(0, inventory.getItemCount("Яблоки"))
    }

    @Test
    fun shouldReturnFalseWhenRemovingMoreThanAvailable() {
        inventory.addItem("Яблоки", 3)
        assertFalse(inventory.removeItem("Яблоки", 5))
        assertEquals(3, inventory.getItemCount("Яблоки"))
    }

    @Test
    fun shouldReturnTrueAndDecreaseCountWhenRemovingPartOfItem() {
        inventory.addItem("Яблоки", 5)
        assertTrue(inventory.removeItem("Яблоки", 2))
        assertEquals(3, inventory.getItemCount("Яблоки"))
    }

    @Test
    fun shouldReturnTrueAndRemoveItemWhenRemovingExactQuantity() {
        inventory.addItem("Яблоки", 5)
        assertTrue(inventory.removeItem("Яблоки", 5))
        assertEquals(0, inventory.getItemCount("Яблоки"))
    }

    @Test
    fun shouldReturnFalseWhenRemovingZeroOrNegativeQuantity() {
        inventory.addItem("Яблоки", 5)
        assertFalse(inventory.removeItem("Яблоки", 0))
        assertFalse(inventory.removeItem("Яблоки", -1))
        assertEquals(5, inventory.getItemCount("Яблоки"))
    }

    // checkCapacity через addItem

    @Test
    fun shouldThrowWhenTotalOfSeveralItemsExceedsCapacity() {
        inventory.addItem("Молоко", 6)
        inventory.addItem("Хлеб", 4)
        assertThrows(IllegalStateException::class.java) {
            inventory.addItem("Сахар", 1)
        }
        assertEquals(6, inventory.getItemCount("Молоко"))
        assertEquals(4, inventory.getItemCount("Хлеб"))
        assertEquals(0, inventory.getItemCount("Сахар"))
    }

    @Test
    fun shouldUseRemainingCapacityAfterAddingSeveralItems() {
        inventory.addItem("Молоко", 6)
        inventory.addItem("Хлеб", 3)
        inventory.addItem("Сахар", 1)
        assertEquals(10, inventory.getItemCount("Молоко") + inventory.getItemCount("Хлеб") + inventory.getItemCount("Сахар"))
    }

    @Test
    fun shouldAllowAddingAfterRemovalWithinCapacity() {
        inventory.addItem("Молоко", 8)
        inventory.removeItem("Молоко", 5)
        inventory.addItem("Хлеб", 7)
        assertEquals(3, inventory.getItemCount("Молоко"))
        assertEquals(7, inventory.getItemCount("Хлеб"))
    }

    companion object {
        private const val CAPACITY = 10
    }
}

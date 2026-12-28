package lessons.lesson30.homeworks

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.MethodSource
import org.junit.jupiter.params.provider.ValueSource

class PhoneNumberFormatterTest {

    private lateinit var formatter: PhoneNumberFormatter

    @BeforeEach
    fun setUp() {
        formatter = PhoneNumberFormatter()
    }

    @ParameterizedTest
    @CsvSource(
        "'8 (922) 941-11-11', '+7 (922) 941-11-11'",
        "'79229411111', '+7 (922) 941-11-11'",
        "'+7 922 941 11 11', '+7 (922) 941-11-11'",
        "'9229411111', '+7 (922) 941-11-11'",
        "'abc +7 922 941 11 11', '+7 (922) 941-11-11'",
        "'8-495-123-45-67', '+7 (495) 123-45-67'",
        "'74951234567', '+7 (495) 123-45-67'",
        "'4951234567', '+7 (495) 123-45-67'"
    )
    fun `should format valid phone numbers`(input: String, expected: String) {
        assertEquals(expected, formatter.formatPhoneNumber(input))
    }

    @ParameterizedTest
    @ValueSource(
        strings = [
            "8(922)941-11-11",
            "8 922 941 11 11",
            "8-922-941-11-11",
            "8.922.941.11.11",
            "8/922/941/11/11",
            "abc 8 922 941 11 11"
        ]
    )
    fun `should ignore extra symbols in valid phone numbers`(input: String) {
        assertEquals("+7 (922) 941-11-11", formatter.formatPhoneNumber(input))
    }

    @ParameterizedTest
    @MethodSource("provideInvalidPhoneNumbers")
    fun `should throw exception for invalid phone numbers`(invalidNumber: String) {
        assertThrows(IllegalArgumentException::class.java) {
            formatter.formatPhoneNumber(invalidNumber)
        }
    }

    companion object {
        @JvmStatic
        fun provideInvalidPhoneNumbers(): List<String> = listOf(
            "12345",
            "922941111",
            "",
            "abc",
            "+1 (922) 941-11-11",
            "99229411111",
            "922294111111",
            "8 (922) 941-11-11 доб. 123"
        )
    }
}

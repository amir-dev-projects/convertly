
package app.convertly.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.math.BigDecimal

class ConversionEngineTest {

    private fun assertConversion(
        expected: String,
        actual: BigDecimal
    ) {
        assertEquals(
            0,
            BigDecimal(expected).compareTo(actual)
        )
    }

    @Test
    fun convertsMilesToKilometers() {
        val result = ConversionEngine.convert(
            BigDecimal("1"),
            ConversionUnit.MILES,
            ConversionUnit.KILOMETERS
        )

        assertConversion("1.609344", result)
    }

    @Test
    fun convertsUsGallonsToLiters() {
        val result = ConversionEngine.convert(
            BigDecimal("1"),
            ConversionUnit.US_GALLONS,
            ConversionUnit.LITERS
        )

        assertConversion("3.785411784", result)
    }

    @Test
    fun convertsUkGallonsToLiters() {
        val result = ConversionEngine.convert(
            BigDecimal("1"),
            ConversionUnit.UK_GALLONS,
            ConversionUnit.LITERS
        )

        assertConversion("4.54609", result)
    }

    @Test
    fun convertsPoundsToKilograms() {
        val result = ConversionEngine.convert(
            BigDecimal("1"),
            ConversionUnit.POUNDS,
            ConversionUnit.KILOGRAMS
        )

        assertConversion("0.45359237", result)
    }

    @Test
    fun convertsCelsiusToFahrenheit() {
        val result = ConversionEngine.convert(
            BigDecimal("100"),
            ConversionUnit.CELSIUS,
            ConversionUnit.FAHRENHEIT
        )

        assertConversion("212", result)
    }

    @Test
    fun convertsCelsiusToKelvin() {
        val result = ConversionEngine.convert(
            BigDecimal("0"),
            ConversionUnit.CELSIUS,
            ConversionUnit.KELVIN
        )

        assertConversion("273.15", result)
    }

    @Test
    fun convertsKelvinToCelsius() {
        val result = ConversionEngine.convert(
            BigDecimal("0"),
            ConversionUnit.KELVIN,
            ConversionUnit.CELSIUS
        )

        assertConversion("-273.15", result)
    }

    @Test
    fun rejectsConversionsBetweenDifferentCategories() {
        assertThrows(IllegalArgumentException::class.java) {
            ConversionEngine.convert(
                BigDecimal("1"),
                ConversionUnit.METERS,
                ConversionUnit.KILOGRAMS
            )
        }
    }

    @Test
    fun rejectsTemperatureBelowAbsoluteZero() {
        assertThrows(IllegalArgumentException::class.java) {
            ConversionEngine.convert(
                BigDecimal("-274"),
                ConversionUnit.CELSIUS,
                ConversionUnit.KELVIN
            )
        }
    }

    @Test
    fun contains64UnitsAcross10Categories() {
        assertEquals(64, ConversionUnit.entries.size)
        assertEquals(10, UnitCategory.entries.size)
    }

    @Test
    fun rejectsTemperatureBelowAbsoluteZeroWhenUnitsAreIdentical() {
        assertThrows(IllegalArgumentException::class.java) {
            ConversionEngine.convert(
                BigDecimal("-274"),
                ConversionUnit.CELSIUS,
                ConversionUnit.CELSIUS
            )
        }
    }

}

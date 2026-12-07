
package app.convertly.domain

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

object ConversionEngine {

    private val mathContext = MathContext(30, RoundingMode.HALF_UP)

    fun convert(
        value: BigDecimal,
        from: ConversionUnit,
        to: ConversionUnit
    ): BigDecimal {

        require(from.category == to.category) {
            "Cannot convert between different categories."
        }

        return if (from.category == UnitCategory.TEMPERATURE) {
            convertTemperature(value, from, to)
        } else if (from == to) {
            value
        } else {
            convertStandard(value, from, to)
        }
    }

    private fun convertStandard(
        value: BigDecimal,
        from: ConversionUnit,
        to: ConversionUnit
    ): BigDecimal {

        val fromFactor = BigDecimal(from.baseFactor)
        val toFactor = BigDecimal(to.baseFactor)

        val baseValue = value.multiply(fromFactor, mathContext)

        return baseValue.divide(toFactor, mathContext)
    }

    private fun convertTemperature(
        value: BigDecimal,
        from: ConversionUnit,
        to: ConversionUnit
    ): BigDecimal {

        val kelvin = when (from) {
            ConversionUnit.CELSIUS ->
                value.add(BigDecimal("273.15"), mathContext)

            ConversionUnit.FAHRENHEIT ->
                value.subtract(BigDecimal("32"), mathContext)
                    .multiply(BigDecimal("5"), mathContext)
                    .divide(BigDecimal("9"), mathContext)
                    .add(BigDecimal("273.15"), mathContext)

            ConversionUnit.KELVIN -> value

            else -> error("Unsupported temperature unit.")
        }

        require(kelvin >= BigDecimal.ZERO) {
            "Temperature cannot be below absolute zero."
        }

        return when (to) {
            ConversionUnit.CELSIUS ->
                kelvin.subtract(BigDecimal("273.15"), mathContext)

            ConversionUnit.FAHRENHEIT ->
                kelvin.subtract(BigDecimal("273.15"), mathContext)
                    .multiply(BigDecimal("9"), mathContext)
                    .divide(BigDecimal("5"), mathContext)
                    .add(BigDecimal("32"), mathContext)

            ConversionUnit.KELVIN -> kelvin

            else -> error("Unsupported temperature unit.")
        }
    }

    fun format(value: BigDecimal): String {
        val normalized = value
            .setScale(10, RoundingMode.HALF_UP)
            .stripTrailingZeros()

        return if (normalized.compareTo(BigDecimal.ZERO) == 0) {
            "0"
        } else {
            normalized.toPlainString()
        }
    }
}

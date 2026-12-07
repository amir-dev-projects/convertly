
package app.convertly.domain

enum class UnitCategory(
    val displayName: String
) {
    AREA("Area"),
    LENGTH("Length"),
    TEMPERATURE("Temperature"),
    VOLUME("Volume"),
    MASS("Mass"),
    SPEED("Speed"),
    TIME("Time"),
    ENERGY("Energy"),
    POWER("Power"),
    PRESSURE("Pressure")
}


package app.convertly.domain

enum class ConversionUnit(
    val category: UnitCategory,
    val displayName: String,
    val symbol: String,
    val baseFactor: String
) {
    // AREA — 7 units
    ARES(UnitCategory.AREA, "Ares", "a", "100"),
    HECTARES(UnitCategory.AREA, "Hectares", "ha", "10000"),
    SQUARE_CENTIMETERS(UnitCategory.AREA, "Square centimeters", "cm²", "0.0001"),
    SQUARE_FEET(UnitCategory.AREA, "Square feet", "ft²", "0.09290304"),
    SQUARE_INCHES(UnitCategory.AREA, "Square inches", "in²", "0.00064516"),
    SQUARE_METERS(UnitCategory.AREA, "Square meters", "m²", "1"),
    SQUARE_KILOMETERS(UnitCategory.AREA, "Square kilometers", "km²", "1000000"),

    // LENGTH — 8 units
    MILLIMETERS(UnitCategory.LENGTH, "Millimeters", "mm", "0.001"),
    CENTIMETERS(UnitCategory.LENGTH, "Centimeters", "cm", "0.01"),
    METERS(UnitCategory.LENGTH, "Meters", "m", "1"),
    KILOMETERS(UnitCategory.LENGTH, "Kilometers", "km", "1000"),
    INCHES(UnitCategory.LENGTH, "Inches", "in", "0.0254"),
    FEET(UnitCategory.LENGTH, "Feet", "ft", "0.3048"),
    YARDS(UnitCategory.LENGTH, "Yards", "yd", "0.9144"),
    MILES(UnitCategory.LENGTH, "Miles", "mi", "1609.344"),

    // TEMPERATURE — 3 units
    CELSIUS(UnitCategory.TEMPERATURE, "Celsius", "°C", "1"),
    FAHRENHEIT(UnitCategory.TEMPERATURE, "Fahrenheit", "°F", "1"),
    KELVIN(UnitCategory.TEMPERATURE, "Kelvin", "K", "1"),

    // VOLUME — 8 units
    UK_GALLONS(UnitCategory.VOLUME, "UK gallons", "UK gal", "4.54609"),
    US_GALLONS(UnitCategory.VOLUME, "US gallons", "US gal", "3.785411784"),
    LITERS(UnitCategory.VOLUME, "Liters", "L", "1"),
    MILLILITERS(UnitCategory.VOLUME, "Milliliters", "mL", "0.001"),
    CUBIC_CENTIMETERS(UnitCategory.VOLUME, "Cubic centimeters", "cm³", "0.001"),
    CUBIC_METERS(UnitCategory.VOLUME, "Cubic meters", "m³", "1000"),
    CUBIC_INCHES(UnitCategory.VOLUME, "Cubic inches", "in³", "0.016387064"),
    CUBIC_FEET(UnitCategory.VOLUME, "Cubic feet", "ft³", "28.316846592"),

    // MASS — 7 units
    METRIC_TONNES(UnitCategory.MASS, "Metric tonnes", "t", "1000"),
    UK_TONS(UnitCategory.MASS, "UK long tons", "long ton", "1016.0469088"),
    US_TONS(UnitCategory.MASS, "US short tons", "short ton", "907.18474"),
    POUNDS(UnitCategory.MASS, "Pounds", "lb", "0.45359237"),
    OUNCES(UnitCategory.MASS, "Ounces", "oz", "0.028349523125"),
    KILOGRAMS(UnitCategory.MASS, "Kilograms", "kg", "1"),
    GRAMS(UnitCategory.MASS, "Grams", "g", "0.001"),

    // SPEED — 11 units
    METERS_PER_SECOND(UnitCategory.SPEED, "Meters per second", "m/s", "1"),
    METERS_PER_HOUR(UnitCategory.SPEED, "Meters per hour", "m/h", "0.0002777777777777778"),
    KILOMETERS_PER_SECOND(UnitCategory.SPEED, "Kilometers per second", "km/s", "1000"),
    KILOMETERS_PER_HOUR(UnitCategory.SPEED, "Kilometers per hour", "km/h", "0.2777777777777778"),
    INCHES_PER_SECOND(UnitCategory.SPEED, "Inches per second", "in/s", "0.0254"),
    INCHES_PER_HOUR(UnitCategory.SPEED, "Inches per hour", "in/h", "0.000007055555555555556"),
    FEET_PER_SECOND(UnitCategory.SPEED, "Feet per second", "ft/s", "0.3048"),
    FEET_PER_HOUR(UnitCategory.SPEED, "Feet per hour", "ft/h", "0.00008466666666666667"),
    MILES_PER_SECOND(UnitCategory.SPEED, "Miles per second", "mi/s", "1609.344"),
    MILES_PER_HOUR(UnitCategory.SPEED, "Miles per hour", "mi/h", "0.44704"),
    KNOTS(UnitCategory.SPEED, "Knots", "kn", "0.5144444444444444"),

    // TIME — 6 units
    MILLISECONDS(UnitCategory.TIME, "Milliseconds", "ms", "0.001"),
    SECONDS(UnitCategory.TIME, "Seconds", "s", "1"),
    MINUTES(UnitCategory.TIME, "Minutes", "min", "60"),
    HOURS(UnitCategory.TIME, "Hours", "h", "3600"),
    DAYS(UnitCategory.TIME, "Days", "d", "86400"),
    WEEKS(UnitCategory.TIME, "Weeks", "wk", "604800"),

    // ENERGY — 5 units
    JOULES(UnitCategory.ENERGY, "Joules", "J", "1"),
    CALORIES(UnitCategory.ENERGY, "Calories", "cal", "4.1868"),
    KILOCALORIES(UnitCategory.ENERGY, "Kilocalories", "kcal", "4186.8"),
    KILOWATT_HOURS(UnitCategory.ENERGY, "Kilowatt-hours", "kWh", "3600000"),
    BTU(UnitCategory.ENERGY, "British thermal units", "BTU", "1055.05585262"),

    // POWER — 4 units
    WATTS(UnitCategory.POWER, "Watts", "W", "1"),
    KILOWATTS(UnitCategory.POWER, "Kilowatts", "kW", "1000"),
    HORSEPOWER(UnitCategory.POWER, "Horsepower", "hp", "745.6998715822702"),
    BTU_PER_HOUR(UnitCategory.POWER, "BTU per hour", "BTU/h", "0.2930710701722222"),

    // PRESSURE — 5 units
    PASCALS(UnitCategory.PRESSURE, "Pascals", "Pa", "1"),
    KILOPASCALS(UnitCategory.PRESSURE, "Kilopascals", "kPa", "1000"),
    BARS(UnitCategory.PRESSURE, "Bars", "bar", "100000"),
    PSI(UnitCategory.PRESSURE, "Pounds per square inch", "psi", "6894.757293168"),
    ATMOSPHERES(UnitCategory.PRESSURE, "Atmospheres", "atm", "101325")
}


package app.convertly.presentation.calculator

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.text.input.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.convertly.domain.ConversionEngine
import app.convertly.domain.ConversionUnit
import app.convertly.domain.UnitCategory
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.SwapVert
//import androidx.compose.material3.Icon
//import androidx.compose.ui.Modifier
import androidx.compose.foundation.Canvas
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import app.convertly.R
import androidx.compose.foundation.layout.width


@Composable
fun CalculatorScreen() {
    var selectedCategory by remember {
        mutableStateOf(UnitCategory.LENGTH)
    }

    var categoryMenuExpanded by remember {
        mutableStateOf(false)
    }

    var menuExpanded by remember {
        mutableStateOf(false)
    }

    var currentPage by remember {
        mutableStateOf("CALCULATOR")
    }

    var selectedFromUnit by remember {
        mutableStateOf(ConversionUnit.METERS)
    }

    var selectedToUnit by remember {
        mutableStateOf(ConversionUnit.FEET)
    }

    var fromValue by remember {
        mutableStateOf("1")
    }

    var toValue by remember {
        mutableStateOf("3.28084")
    }

    var activeField by remember {
        mutableStateOf("FROM")
    }

    val availableUnits = ConversionUnit.entries.filter {
        it.category == selectedCategory
    }

    val focusManager = LocalFocusManager.current

    fun updateConversion(input: String, editingFrom: Boolean) {
        activeField = if (editingFrom) "FROM" else "TO"

        val inputValue = input.toBigDecimalOrNull()

        if (inputValue == null) {
            if (editingFrom) {
                fromValue = input
                toValue = ""
            } else {
                toValue = input
                fromValue = ""
            }
            return
        }

        try {
            val result = if (editingFrom) {
                ConversionEngine.convert(
                    inputValue,
                    selectedFromUnit,
                    selectedToUnit
                )
            } else {
                ConversionEngine.convert(
                    inputValue,
                    selectedToUnit,
                    selectedFromUnit
                )
            }

            if (editingFrom) {
                fromValue = input
                toValue = ConversionEngine.format(result)
            } else {
                toValue = input
                fromValue = ConversionEngine.format(result)
            }
        } catch (exception: IllegalArgumentException) {
            if (editingFrom) {
                fromValue = input
                toValue = ""
            } else {
                toValue = input
                fromValue = ""
            }
        }
    }

    fun enterKey(key: String) {
        val editingFrom = activeField == "FROM"
        val currentValue = if (editingFrom) fromValue else toValue

        val nextValue = when (key) {
            "C" -> ""

            "⌫" -> currentValue.dropLast(1)

            "." -> {
                if (currentValue.contains(".")) {
                    currentValue
                } else if (currentValue.isEmpty() || currentValue == "-") {
                    currentValue + "0."
                } else {
                    currentValue + "."
                }
            }

            "−" -> {
                if (currentValue.startsWith("-")) {
                    currentValue
                } else {
                    "-$currentValue"
                }
            }

            "+" -> currentValue.removePrefix("-")

            else -> {
                if (currentValue == "0") {
                    if (key == "00") "0" else key
                } else {
                    currentValue + key
                }
            }
        }

        updateConversion(nextValue, editingFrom)
    }

    fun swapUnits() {
        val oldFromUnit = selectedFromUnit
        val oldFromValue = fromValue

        selectedFromUnit = selectedToUnit
        selectedToUnit = oldFromUnit

        fromValue = toValue
        toValue = oldFromValue
    }

    if (currentPage != "CALCULATOR") {
        when (currentPage) {
            "ABOUT" -> AboutPage(
                onBack = { currentPage = "CALCULATOR" }
            )

            "SETTINGS" -> PlaceholderPage(
                title = "Settings",
                onBack = { currentPage = "CALCULATOR" }
            )

            "FAVORITES" -> PlaceholderPage(
                title = "Favorites",
                onBack = { currentPage = "CALCULATOR" }
            )

            "SHARE" -> ShareConvertlyPage(
                onBack = { currentPage = "CALCULATOR" }
            )
        }

        return
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.background,
                border = BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Header
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Convertly",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "UNIT CONVERTER",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                letterSpacing = 1.2.sp
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "⌁",
                                color = MaterialTheme.colorScheme.primary,
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Light
                            )

                            Box {
                                TextButton(
                                    onClick = {
                                        menuExpanded = true
                                    }
                                ) {
                                    Text(
                                        text = "☰ Menu",
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }

                                DropdownMenu(
                                    expanded = menuExpanded,
                                    onDismissRequest = {
                                        menuExpanded = false
                                    }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text("About") },
                                        onClick = {
                                            menuExpanded = false
                                            currentPage = "ABOUT"
                                        }
                                    )

                                    DropdownMenuItem(
                                        text = { Text("Settings") },
                                        onClick = {
                                            menuExpanded = false
                                            currentPage = "SETTINGS"
                                        }
                                    )

                                    DropdownMenuItem(
                                        text = { Text("Favorites") },
                                        onClick = {
                                            menuExpanded = false
                                            currentPage = "FAVORITES"
                                        }
                                    )

                                    DropdownMenuItem(
                                        text = { Text("Share Convertly") },
                                        onClick = {
                                            menuExpanded = false
                                            currentPage = "SHARE"
                                        }
                                    )
                                }
                            }
                        }
                    }

                    // Category selector
                    Box {
                        Card(
                            onClick = {
                                categoryMenuExpanded = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "CATEGORY",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )

                                    Text(
                                        text = selectedCategory.displayName,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }

                                Text(
                                    text = "▾",
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = categoryMenuExpanded,
                            onDismissRequest = {
                                categoryMenuExpanded = false
                            }
                        ) {
                            UnitCategory.entries.forEach { category ->
                                DropdownMenuItem(
                                    text = {
                                        Text(category.displayName)
                                    },
                                    onClick = {
                                        selectedCategory = category

                                        val defaults = defaultUnitsFor(category)
                                        selectedFromUnit = defaults.first
                                        selectedToUnit = defaults.second

                                        categoryMenuExpanded = false
                                        updateConversion(fromValue, true)
                                    }
                                )
                            }
                        }
                    }

                    // FROM field
                    ConversionFieldPlaceholder(
                        label = "FROM",
                        value = fromValue,
                        selectedUnit = selectedFromUnit,
                        availableUnits = availableUnits,
                        isActive = activeField == "FROM",
                        onFieldFocused = {
                            activeField = "FROM"
                        },
                        onValueChange = { input -> updateConversion(input, true) },
                        onUnitSelected = { unit ->
                            selectedFromUnit = unit
                            updateConversion(fromValue, true)
                        }
                    )

                    // Swap units button
                    // Swap units button
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        val swapArrowColor = MaterialTheme.colorScheme.onPrimary

                        Button(
                            onClick = {
                                focusManager.clearFocus()
                                swapUnits()
                            },
                            modifier = Modifier.height(38.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = swapArrowColor
                            )
                        ) {
                            Canvas(
                                modifier = Modifier
                                    .padding(horizontal = 4.dp)
                                    .width(32.dp)
                                    .height(24.dp)
                            ) {
                                val strokeWidth = 2.5.dp.toPx()
                                val arrowLength = size.width * 0.75f
                                val centerX = size.width / 2f

                                // Upper arrow points right
                                val topY = size.height * 0.3f

                                drawLine(
                                    color = swapArrowColor,
                                    start = androidx.compose.ui.geometry.Offset(
                                        centerX - arrowLength / 2f, topY
                                    ),
                                    end = androidx.compose.ui.geometry.Offset(
                                        centerX + arrowLength / 2f, topY
                                    ),
                                    strokeWidth = strokeWidth
                                )

                                val topArrow = Path().apply {
                                    moveTo(centerX + arrowLength / 2f - 5.dp.toPx(), topY - 4.dp.toPx())
                                    lineTo(centerX + arrowLength / 2f, topY)
                                    lineTo(centerX + arrowLength / 2f - 5.dp.toPx(), topY + 4.dp.toPx())
                                }

                                drawPath(topArrow, swapArrowColor, style = Stroke(strokeWidth))

                                // Lower arrow points left
                                val bottomY = size.height * 0.7f

                                drawLine(
                                    color = swapArrowColor,
                                    start = androidx.compose.ui.geometry.Offset(
                                        centerX - arrowLength / 2f, bottomY
                                    ),
                                    end = androidx.compose.ui.geometry.Offset(
                                        centerX + arrowLength / 2f, bottomY
                                    ),
                                    strokeWidth = strokeWidth
                                )

                                val bottomArrow = Path().apply {
                                    moveTo(centerX - arrowLength / 2f + 5.dp.toPx(), bottomY - 4.dp.toPx())
                                    lineTo(centerX - arrowLength / 2f, bottomY)
                                    lineTo(centerX - arrowLength / 2f + 5.dp.toPx(), bottomY + 4.dp.toPx())
                                }

                                drawPath(bottomArrow, swapArrowColor, style = Stroke(strokeWidth))
                            }
                        }
                    }

                    // TO field
                    ConversionFieldPlaceholder(
                        label = "TO",
                        value = toValue,
                        selectedUnit = selectedToUnit,
                        availableUnits = availableUnits,
                        isActive = activeField == "TO",
                        onFieldFocused = {
                            activeField = "TO"
                        },
                        onValueChange = { input -> updateConversion(input, false) },
                        onUnitSelected = { unit ->
                            selectedToUnit = unit
                            updateConversion(toValue, false)
                        }
                    )

                    // Keypad: 3 columns of grey number keys,
                    // 1 column of purple function keys.
                    val keypadRows = listOf(
                        listOf("7", "8", "9", "C"),
                        listOf("4", "5", "6", "⌫"),
                        listOf("1", "2", "3", "−"),
                        listOf("00", "0", ".", "+")
                    )

                    keypadRows.forEach { keys ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            keys.forEachIndexed { index, key ->
                                val isFunctionKey = index == 3

                                Button(
                                    onClick = {
                                        focusManager.clearFocus()
                                        enterKey(key)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isFunctionKey) {
                                            MaterialTheme.colorScheme.primary
                                        } else {
                                            MaterialTheme.colorScheme.surfaceVariant
                                        },
                                        contentColor = if (isFunctionKey) {
                                            MaterialTheme.colorScheme.onPrimary
                                        } else {
                                            MaterialTheme.colorScheme.onSurface
                                        }
                                    )
                                ) {
                                    Text(
                                        text = key,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }

                    // Live conversion formula
                    Text(
                        text = if (
                            fromValue.toBigDecimalOrNull() != null &&
                            toValue.toBigDecimalOrNull() != null
                        ) {
                            "${formatNumberForDisplay(fromValue)} ${selectedFromUnit.symbol} = " +
                                    "${formatNumberForDisplay(toValue)} ${selectedToUnit.symbol}"
                        } else {
                            "${selectedFromUnit.symbol} → ${selectedToUnit.symbol}"
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 2.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Footer
            Text(
                text = "Convertly by AMIR FATEMI ©",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp, bottom = 8.dp),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun ConversionFieldPlaceholder(
    label: String,
    value: String,
    selectedUnit: ConversionUnit,
    availableUnits: List<ConversionUnit>,
    isActive: Boolean,
    onFieldFocused: () -> Unit,
    onValueChange: (String) -> Unit,
    onUnitSelected: (ConversionUnit) -> Unit
) {
    var unitMenuExpanded by remember {
        mutableStateOf(false)
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.1.sp
        )

        Box {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                border = BorderStroke(
                    if (isActive) 1.5.dp else 1.dp,
                    if (isActive) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.outlineVariant
                    }
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = value,
                        onValueChange = { input ->
                            val numericInput = input.filterIndexed { index, character ->
                                character.isDigit() ||
                                    (character == '.' && input.take(index).none { it == '.' }) ||
                                    (character == '-' && index == 0)
                            }
                            onValueChange(numericInput)
                        },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier
                            .weight(1f)
                            .onFocusChanged { state ->
                                if (state.isFocused) {
                                    onFieldFocused()
                                }
                            },
                        textStyle = MaterialTheme.typography.titleMedium.copy(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium
                        ),
                        singleLine = true
                    )

                    Text(
                        text = "${selectedUnit.displayName}  ▾",
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .clickable {
                                unitMenuExpanded = true
                            },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            DropdownMenu(
                expanded = unitMenuExpanded,
                onDismissRequest = {
                    unitMenuExpanded = false
                }
            ) {
                availableUnits.forEach { unit ->
                    DropdownMenuItem(
                        text = {
                            Text("${unit.displayName} (${unit.symbol})")
                        },
                        onClick = {
                            onUnitSelected(unit)
                            unitMenuExpanded = false
                        }
                    )
                }
            }
        }
    }
}

private fun formatNumberForDisplay(value: String): String {
    if (value.isEmpty()) return ""

    val isNegative = value.startsWith("-")
    val unsignedValue = value.removePrefix("-")

    val integerPart = unsignedValue.substringBefore(".")
    val decimalPart = if (unsignedValue.contains(".")) {
        unsignedValue.substringAfter(".")
    } else {
        null
    }

    val groupedInteger = integerPart
        .reversed()
        .chunked(3)
        .joinToString(",")
        .reversed()

    return buildString {
        if (isNegative) append("-")
        append(groupedInteger)

        if (decimalPart != null) {
            append(".")
            append(decimalPart)
        }
    }
}

private fun defaultUnitsFor(
    category: UnitCategory
): Pair<ConversionUnit, ConversionUnit> {
    return when (category) {
        UnitCategory.AREA ->
            ConversionUnit.SQUARE_METERS to ConversionUnit.SQUARE_FEET

        UnitCategory.LENGTH ->
            ConversionUnit.METERS to ConversionUnit.FEET

        UnitCategory.TEMPERATURE ->
            ConversionUnit.CELSIUS to ConversionUnit.FAHRENHEIT

        UnitCategory.VOLUME ->
            ConversionUnit.LITERS to ConversionUnit.US_GALLONS

        UnitCategory.MASS ->
            ConversionUnit.KILOGRAMS to ConversionUnit.POUNDS

        UnitCategory.SPEED ->
            ConversionUnit.KILOMETERS_PER_HOUR to ConversionUnit.MILES_PER_HOUR

        UnitCategory.TIME ->
            ConversionUnit.HOURS to ConversionUnit.MINUTES

        UnitCategory.ENERGY ->
            ConversionUnit.JOULES to ConversionUnit.CALORIES

        UnitCategory.POWER ->
            ConversionUnit.WATTS to ConversionUnit.HORSEPOWER

        UnitCategory.PRESSURE ->
            ConversionUnit.KILOPASCALS to ConversionUnit.PSI
    }
}



@Composable
private fun AboutPage(
    onBack: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                border = BorderStroke(
                    1.dp,
                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.65f)
                ),
                color = MaterialTheme.colorScheme.background
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Convertly",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "UNIT CONVERTER",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        letterSpacing = 2.sp
                    )

                    Text(
                        text = "Simple conversions. Made easy.",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Convertly is a simple and practical unit converter designed to make everyday conversions quick and easy.",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    HorizontalDivider()

                    AboutDetail(
                        label = "VERSION",
                        value = "1.0.0"
                    )

                    AboutDetail(
                        label = "DEVELOPED BY",
                        value = "Amir Fatemi"
                    )

                    AboutDetail(
                        label = "COPYRIGHT",
                        value = "© 2026 Amir Fatemi. All rights reserved."
                    )

                    Image(
                        painter = painterResource(id = R.drawable.af_logo),
                        contentDescription = "Amir Fatemi logo",
                        modifier = Modifier
                            .height(48.dp)
                            .width(48.dp),
                        contentScale = ContentScale.Fit
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Thank you for using Convertly!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )
                }
            }

            TextButton(
                onClick = onBack,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("← Back to Calculator")
            }
        }
    }
}

@Composable
private fun AboutDetail(
    label: String,
    value: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            letterSpacing = 1.sp
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center
        )
    }
}


@Composable
private fun PlaceholderPage(
    title: String,
    onBack: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Coming soon!",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            TextButton(onClick = onBack) {
                Text("← Back to Calculator")
            }
        }
    }
}
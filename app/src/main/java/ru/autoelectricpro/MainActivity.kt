package ru.autoelectricpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class Vehicle(val make: String, val model: String, val years: String, val engine: String)
private data class Circuit(val name: String, val detail: String)

private val vehicles = listOf(
    Vehicle("ВАЗ", "2114", "2001–2013", "1.5 / 1.6, инжектор"),
    Vehicle("ВАЗ", "2115", "1997–2012", "1.5 / 1.6, инжектор"),
    Vehicle("ВАЗ", "2110", "1995–2014", "1.5 / 1.6, инжектор"),
    Vehicle("LADA", "Priora", "2007–2018", "1.6"),
    Vehicle("LADA", "Kalina", "2004–2013", "1.4 / 1.6"),
    Vehicle("LADA", "Granta", "2011–н.в.", "1.6")
)
private val circuits = listOf(
    Circuit("АКБ и питание", "Аккумулятор, силовые предохранители, массы"),
    Circuit("Система запуска", "Стартер, втягивающее реле, замок зажигания"),
    Circuit("Система зарядки", "Генератор, регулятор напряжения, контрольная лампа"),
    Circuit("ЭБУ и управление двигателем", "Питание ЭБУ, массы, разъёмы и датчики"),
    Circuit("Топливный насос", "Реле, предохранитель, питание электробензонасоса"),
    Circuit("Зажигание", "Катушки / модуль зажигания, управление"),
    Circuit("Охлаждение", "Вентилятор, реле, датчик температуры"),
    Circuit("Освещение", "Фары, габариты, стоп-сигналы, поворотники"),
    Circuit("Отопитель", "Мотор печки, резистор, переключатель"),
    Circuit("Панель приборов", "Комбинация приборов, датчики, индикация")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AutoElectricApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AutoElectricApp() {
    var selected by remember { mutableStateOf(vehicles.first()) }
    var query by remember { mutableStateOf("") }
    var activeCircuit by remember { mutableStateOf<Circuit?>(null) }
    var tab by remember { mutableIntStateOf(0) }
    val filtered = vehicles.filter { "${it.make} ${it.model} ${it.engine}".contains(query, true) }

    MaterialTheme(colorScheme = darkColorScheme()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Column { Text("AUTO ELECTRIC PRO", fontWeight = FontWeight.Bold); Text("Помощник автоэлектрика", style = MaterialTheme.typography.labelSmall) } },
                    actions = { IconButton(onClick = { tab = 2 }) { Icon(Icons.Default.SmartToy, "ИИ-помощник") } }
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(selected = tab == 0, onClick = { tab = 0; activeCircuit = null }, icon = { Icon(Icons.Default.DirectionsCar, null) }, label = { Text("Автомобиль") })
                    NavigationBarItem(selected = tab == 1, onClick = { tab = 1; activeCircuit = null }, icon = { Icon(Icons.Default.Bolt, null) }, label = { Text("Диагностика") })
                    NavigationBarItem(selected = tab == 2, onClick = { tab = 2; activeCircuit = null }, icon = { Icon(Icons.Default.SmartToy, null) }, label = { Text("GigaChat") })
                }
            }
        ) { padding ->
            when (tab) {
                0 -> VehicleScreen(selected, { selected = it; activeCircuit = null }, query, { query = it }, filtered, activeCircuit, { activeCircuit = it }, Modifier.padding(padding))
                1 -> DiagnosticsScreen(selected, Modifier.padding(padding))
                else -> AiScreen(Modifier.padding(padding))
            }
        }
    }
}

@Composable
private fun VehicleScreen(
    selected: Vehicle, onSelect: (Vehicle) -> Unit, query: String, onQuery: (String) -> Unit,
    filtered: List<Vehicle>, active: Circuit?, onCircuit: (Circuit) -> Unit, modifier: Modifier
) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Выбранный автомобиль", style = MaterialTheme.typography.titleMedium)
        Card {
            Column(Modifier.padding(16.dp)) {
                Text("${selected.make} ${selected.model}", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text("${selected.years} • ${selected.engine}", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        OutlinedTextField(query, onQuery, Modifier.fillMaxWidth(), label = { Text("Найти марку или модель") }, leadingIcon = { Icon(Icons.Default.Search, null) }, singleLine = true)
        Text("Каталог автомобилей", style = MaterialTheme.typography.titleMedium)
        filtered.forEach { vehicle ->
            OutlinedButton(onClick = { onSelect(vehicle) }, modifier = Modifier.fillMaxWidth()) {
                Text("${vehicle.make} ${vehicle.model}  •  ${vehicle.years}", modifier = Modifier.weight(1f))
                if (vehicle == selected) Icon(Icons.Default.Check, null)
            }
        }
        HorizontalDivider()
        Text("Электрические цепи", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text("Схемы будут показываться только после привязки к точной модификации автомобиля.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        circuits.forEach { circuit ->
            Card(onClick = { onCircuit(circuit) }) {
                Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AccountTree, null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) { Text(circuit.name, fontWeight = FontWeight.SemiBold); Text(circuit.detail, style = MaterialTheme.typography.bodySmall) }
                    Icon(Icons.Default.ChevronRight, null)
                }
            }
        }
        if (active != null) {
            AlertDialog(onDismissRequest = { onCircuit(Circuit("", "")) }, confirmButton = { TextButton(onClick = { onCircuit(Circuit("", "")) }) { Text("Понятно") } },
                title = { Text(active.name) },
                text = { Text("Для ${selected.make} ${selected.model} пока нет проверенной схемы в локальной базе. Раздел зарезервирован для точной схемы с годом, двигателем и ЭБУ. Не подключайте провода по неподтверждённым данным.") })
        }
    }
}

@Composable
private fun DiagnosticsScreen(vehicle: Vehicle, modifier: Modifier) {
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Быстрая диагностика", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("${vehicle.make} ${vehicle.model} • ${vehicle.engine}", color = MaterialTheme.colorScheme.onSurfaceVariant)
        listOf("Не запускается двигатель", "Стартер не крутит", "Нет зарядки аккумулятора", "Не работает бензонасос", "Не включается вентилятор", "Не работает освещение").forEach { issue ->
            Card {
                Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Build, null)
                    Spacer(Modifier.width(12.dp))
                    Text(issue, Modifier.weight(1f))
                    Icon(Icons.Default.ChevronRight, null)
                }
            }
        }
        Text("Диагностические алгоритмы будут дополняться проверенными процедурами и значениями измерений.", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun AiScreen(modifier: Modifier) {
    var message by remember { mutableStateOf("") }
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("ИИ автоэлектрик", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("GigaChat подключается через защищённый сервер. Пока сервер и ключ API не настроены, отправка сообщений отключена.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        OutlinedTextField(message, { message = it }, Modifier.fillMaxWidth(), label = { Text("Опиши неисправность") }, minLines = 3)
        Button(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth()) { Icon(Icons.Default.Send, null); Spacer(Modifier.width(8.dp)); Text("Отправить") }
        Text("Пример: ВАЗ-2114, стартер крутит, бензонасос не включается.", style = MaterialTheme.typography.bodySmall)
    }
}

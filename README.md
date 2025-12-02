
* * *

**Ejemplo de Jetpack Compose con Cards, Sliders y Callbacks**
======================================================================

Este ejemplo de Android en **Jetpack Compose** incluye varios elementos UI: `Card`, `Badge`, `DropdownMenu`, `Slider` y formularios con botones y campos de texto. Uno de los aspectos más importantes que se trabaja aquí es **cómo funcionan los callbacks en Compose**, es decir, cómo un componente puede comunicar un evento hacia otro o hacia la actividad principal.

* * *

**1️⃣ Estructura de la MainActivity**
-------------------------------------

```kotlin
setContent {
    CardsSlidersTheme {
        Column{
            Spacer(modifier = Modifier.height(20.dp))
            miCard()
            miBadgeBox()
            miDropDown()
            SliderBasico()
            SliderAvanzado()
            MiFormulario()
            ItemCard { ... }
        }
    }
}
```

*   `setContent` es el punto de entrada para **Jetpack Compose** en una Activity.
*   Todo lo que va dentro se dibuja en la UI.
*   Usamos un `Column` para organizar los elementos verticalmente.
*   `Spacer` se utiliza para dar espacio entre elementos.
*   Cada función como `miCard()`, `miBadgeBox()` o `SliderBasico()` es un **composable**.

> 🔹 **Recordatorio**: Un **composable** es una función que genera UI y puede recibir parámetros y callbacks para interactuar con otros componentes.

* * *

**2️⃣ Card con callback `onClick`**
-----------------------------------

```kotlin
@Composable
fun miCard(){
    Card(
        modifier = Modifier
            .padding(20.dp)
            .fillMaxWidth()
            .height(100.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(3.dp, Color.Green),
        onClick = { Log.e("Fernando","Pulsado el contenido del Card") }
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Text(text = "Texto 1")
            Text(text = "Texto 2")
            Text(text = "Texto 3")
        }
    }
}
```

### Explicación:

*   `Card` es un contenedor con **elevación, borde, color y forma personalizada**.
*   `onClick` es un **callback**, una función que se ejecuta **cuando el usuario pulsa el card**.
*   Dentro del card, tenemos un `Column` con varios `Text`.
*   Este `onClick` se puede usar para **notificar a la actividad** o **actualizar el estado**.

> 🔹 **Concepto clave**: Un **callback** es como un “teléfono” que un componente levanta para decirle a otro: _“Oye, algo pasó”_. Aquí, `onClick` es el callback de la Card.

* * *

**3️⃣ Badge y BadgedBox**
-------------------------

```kotlin
@Composable
fun miBadgeBox(){
    BadgedBox(modifier = Modifier.padding(15.dp),  badge = { Badge() { Text("2") } }) {
        Icon(Icons.Filled.Info, contentDescription = "Info")
    }
}
```

### Explicación:

*   `BadgedBox` permite mostrar un **icono con un pequeño número o indicador**, como notificaciones.
*   `badge` es un **composable que se dibuja sobre el icono**.
*   Aquí simplemente colocamos un `Badge` con un número `"2"` sobre un icono `Info`. Luego puedes poner un valor que se actualice dinámicamente.

* * *

**4️⃣ DropdownMenu y selección de elementos**
---------------------------------------------

```kotlin
@Composable
fun miDropDown(){
    var selectedText by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var usuarios = listOf("Asier", "Mar", "José", "Sergio", "Ángel", "Celia")

    Column(modifier = Modifier.padding(10.dp)) {
        OutlinedTextField(
            value = selectedText,
            onValueChange = { selectedText = it },
            enabled = false,
            readOnly = true,
            modifier = Modifier.clickable { expanded = true }.fillMaxWidth()
        )
        DropdownMenu(expanded = expanded, onDismissRequest = { /* expanded = false */ }) {
            usuarios.forEach {
                DropdownMenuItem(text = { Text(it) }, onClick = {
                    expanded = false
                    selectedText = it
                })
            }
        }
    }
}
```

### Explicación:

*   `DropdownMenu` sirve para **mostrar una lista de opciones**.
*   `expanded` controla si el menú está abierto.
*   `selectedText` almacena el texto seleccionado.
*   Cada `DropdownMenuItem` tiene su propio **callback `onClick`**:
    *   Cierra el menú (`expanded = false`).
    *   Actualiza el valor seleccionado (`selectedText = it`).

> 🔹 **Tip:** Usar `remember` permite que la UI recuerde el estado incluso cuando se reconstruye.

* * *

**5️⃣ Formularios y callbacks**
-------------------------------

### Caja de texto con callback

```kotlin
@Composable
fun MiCajaTexto(onCambiaCaja:(String)->Unit){
    var text by remember { mutableStateOf("") }
    TextField(
        value = text,
        onValueChange = {
            text = it
            onCambiaCaja(text) // 🔹 Notifica al exterior
        },
        label = { Text("Nombre") },
        placeholder = { Text("Escribe tu nombre") },
        modifier = Modifier.fillMaxWidth()
    )
}
```

*   `onValueChange` se llama cada vez que el usuario escribe.
*   `onCambiaCaja` es un **callback que permite que la actividad principal reciba el texto**.

### Botones con callback

```kotlin
@Composable
fun MiBoton(onCambia:(Int)->Unit){
    var contador by remember { mutableStateOf(0) }
    Button(onClick = {
        contador++
        onCambia(contador) // 🔹 Notifica el contador al exterior
    }, modifier = Modifier.fillMaxWidth()) {
        Text("Presióname")
    }
}
```

*   Cada vez que se pulsa el botón:
    1.  Se incrementa `contador`.
    2.  Se llama al **callback `onCambia`** con el valor actualizado.
*   Esto permite **actualizar otros composables o registrar datos en la consola**.

> 🔹 **Idea clave:** Los callbacks son la forma estándar de **comunicar eventos desde un composable hacia otro o hacia la Activity/Fragment**.

* * *

**6️⃣ Cards con varios tipos de clics**
---------------------------------------

```kotlin
@Composable
fun ItemCard(onItemSeleccionado:(Int)->Unit){
    Card(
        border = BorderStroke(2.dp, Color.Blue),
        modifier = Modifier
            .fillMaxWidth()
            .combinedClickable(
                onClick = { onItemSeleccionado(1) },
                onLongClick = { onItemSeleccionado(2) },
                onDoubleClick = { onItemSeleccionado(3) }
            )
            .padding(1.dp)
    ) {
        Button(onClick = { onItemSeleccionado(4) }) {
            Text("Seleccionar")
        }
    }
}
```

### Explicación:

*   `combinedClickable` permite detectar **click, doble click y long click** en el mismo componente.
*   Cada tipo de interacción **notifica al exterior** usando `onItemSeleccionado` con un valor diferente.
*   Dentro del card, un botón independiente también puede notificar (`4`).

> 🔹 **Importante:** `clickable` y `combinedClickable` **no se pueden usar juntos**, porque entran en conflicto.

* * *

**7️⃣ Sliders**
---------------

### Slider básico

```kotlin
@Composable
fun SliderBasico(){
    var sliderPos by remember { mutableStateOf(0f) }
    Column(horizontalAlignment = Alignment.CenterHorizontally){
        Slider(value = sliderPos, onValueChange = { sliderPos = it })
        Text(text = sliderPos.toString())
    }
}
```

*   `onValueChange` es un callback que se llama **mientras el usuario mueve el slider**.
*   Permite actualizar la UI en tiempo real.

### Slider avanzado con steps

```kotlin
@Composable
fun SliderAvanzado(){
    var sliderPos by remember { mutableStateOf(0f) }
    var valorPuntual by remember { mutableStateOf("") }
    Column(horizontalAlignment = Alignment.CenterHorizontally){
        Slider(
            value = sliderPos,
            valueRange = 0f..20f,
            steps = 19,
            onValueChange = { sliderPos = it },
            onValueChangeFinished = { valorPuntual = sliderPos.roundToInt().toString() }
        )
        Text(text = valorPuntual)
    }
}
```

*   `valueRange` define el rango del slider.
*   `steps` define **cuántos pasos intermedios**.
*   `onValueChangeFinished` se dispara **cuando el usuario termina de mover el slider**, útil para **actualizaciones puntuales**.

* * *

**8️⃣ Resumen de callbacks en Jetpack Compose**
-----------------------------------------------

| Composable | Callback | Qué hace |
| --- | --- | --- |
| `Card` | `onClick` | Notifica que se pulsó la Card |
| `Button` | `onClick` | Ejecuta acción cuando se pulsa |
| `TextField` | `onValueChange` | Se llama cada vez que cambia el texto |
| `Slider` | `onValueChange` / `onValueChangeFinished` | Actualiza el valor mientras se mueve / al terminar |
| `DropdownMenuItem` | `onClick` | Selecciona un elemento y notifica al exterior |
| `combinedClickable` | `onClick`, `onLongClick`, `onDoubleClick` | Diferentes tipos de clic en un Card |

> 🔹 **Conclusión:** Los callbacks son la **columna vertebral de la interacción en Compose**. Permiten que un composable **no solo dibuje UI**, sino que también **comunique eventos y datos hacia otros niveles de la app**.

* * *

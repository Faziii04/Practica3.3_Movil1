# Sistema de Gestion de Clientes y Tareas

Aplicacion Android (Kotlin) con flujo de 3 pantallas:

1. Registro de cliente (`MainActivity`)
2. Inicio de sesion (`LoginActivity`)
3. Dashboard de tareas (`DashActivity`)

## Requisitos cubiertos

- `Parcelable`: clase `Cliente` transferida entre pantallas.
- `Gson`: serializacion de lista de `Tarea` en formato JSON (Logcat).
- Eventos obligatorios:
  - `TextWatcher`
  - `OnFocusChangeListener`
  - `OnTouchListener`
  - `onSaveInstanceState`
  - `OnCheckedChangeListener`
  - `OnScrollListener`
  - `OnBackPressed` (via `OnBackPressedDispatcher`)
  - `OnLongClickListener`
  - `OnDragListener`

## Ejecucion

1. Abrir el proyecto en Android Studio.
2. Sincronizar Gradle.
3. Ejecutar la app en un emulador/dispositivo API 27+.

## Prueba rapida del flujo

1. En Registro, completar nombre/usuario/password valida (>5 y con numero).
2. Tocar foto para elegir imagen.
3. Presionar Registrar para pasar a Login.
4. Rotar pantalla en Login y verificar persistencia de campos.
5. Presionar boton atras en Login para ver dialogo de confirmacion.
6. Iniciar sesion con credenciales registradas para abrir Dashboard.
7. Mantener presionada la foto en Dashboard para ver datos del cliente.
8. Marcar tareas para ver cambio visual.
9. Hacer scroll al final para ver mensaje de fin de lista.
10. Mantener presionada una tarea y arrastrarla al basurero para eliminarla.


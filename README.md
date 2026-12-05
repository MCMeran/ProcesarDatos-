# Tarea 4.1 - Interfaz Gráfica de Usuario

## Descripción

Aplicación de escritorio desarrollada en **Java (Swing)** con **NetBeans** que permite
capturar y presentar los datos de un participante: **Matrícula, Nombres, Apellidos y
Cuatrimestre cursado**.

El proyecto aplica dos principios de la programación orientada a objetos:

- **Encapsulamiento:** los datos se guardan en atributos `private` dentro de la clase
  `ProcesarDatos` y solo se acceden mediante sus métodos.
- **Separación de responsabilidades:** la interfaz gráfica solo se encarga de recibir
  y mostrar información, mientras que el almacenamiento y formateo de los datos lo
  realiza una clase dedicada.

## Estructura del proyecto

```
Tarea4.1_GUI/
├── src/
│   └── principal/
│       ├── InterfazParticipante.java
│       └── ProcesarDatos.java
└── README.md
```

## Descripción de las clases

### `ProcesarDatos.java`
Clase encargada del procesamiento de los datos.

| Elemento | Tipo | Función |
|---|---|---|
| `matricula`, `nombres`, `apellidos`, `cuatrimestre` | Atributos privados | Almacenan los datos del participante |
| `capturarDatos(...)` | Método | Recibe los datos desde la GUI y los guarda en los atributos |
| `presentarDatos()` | Método | Devuelve los datos en formato legible (`String`) |
| `hayDatos()` | Método | Verifica si ya se capturaron datos antes de presentarlos |

### `InterfazParticipante.java`
Ventana principal (`JFrame`) que contiene:

- **4 campos de texto (`JTextField`)** para Matrícula, Nombres, Apellidos y Cuatrimestre.
- **Botón "Capturar":** valida que no haya campos vacíos y llama a `capturarDatos()`.
- **Botón "Presentar":** llama a `presentarDatos()` y muestra el resultado en una
  ventana emergente (`JOptionPane.showMessageDialog`).

La clase crea una instancia de `ProcesarDatos` para coordinar la lógica entre la
interfaz y el procesamiento.

## Funcionamiento

1. El usuario escribe los datos en los cuatro campos.
2. Al presionar **Capturar**, los datos se envían a `ProcesarDatos` y se confirma con
   un mensaje de éxito. Si falta algún campo, se muestra una advertencia.
3. Al presionar **Presentar**, se muestra una ventana emergente con los datos
   almacenados. Si aún no se han capturado datos, se avisa al usuario.

## Requisitos

- JDK 8 o superior
- NetBeans IDE (cualquier versión reciente)

## Cómo ejecutar

1. Clonar el repositorio:
   ```
   git clone https://github.com/TU_USUARIO/Tarea4.1_GUI.git
   ```
2. Abrir el proyecto en NetBeans (**File → Open Project**).
3. Ejecutar la clase `InterfazParticipante` (clic derecho → **Run File**, o `Shift + F6`).

## Criterios de evaluación cubiertos

- [x] Clase `ProcesarDatos` con atributos privados y métodos definidos
- [x] Botón "Capturar" almacena los datos correctamente
- [x] Botón "Presentar" muestra los datos sin errores
- [x] Interfaz limpia, con etiquetas descriptivas y alineación adecuada
- [x] Código bien estructurado y comentado

## Autor

- **Nombre:** TU NOMBRE Y APELLIDO
- **Matrícula:** TU MATRÍCULA
- **Asignatura:** NOMBRE DE LA MATERIA
- **Fecha:** Diciembre 2026

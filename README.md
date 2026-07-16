# 🚗 Concesionario Virtual - CRUD de Consola

¡Bienvenido! Este es un proyecto de consola desarrollado en **Java** y **PostgreSQL** enfocado en aprender y dominar la creación de un CRUD (Create, Read, Update, Delete) básico, la conexión a bases de datos relacionales mediante JDBC y la organización de código en una arquitectura limpia por capas.

El sistema simula el funcionamiento de un patio de autos intermediario, permitiendo gestionar el stock de vehículos de manera segura y eficiente.

---

## 🛠️ Arquitectura del Proyecto

El código está estrictamente organizado por paquetes (capas) para mantener una separación de responsabilidades profesional:

* **`model` (Moldes):** Contiene las clases entidad (como `Auto` y `TipoVehiculo`) que representan los datos.
* **`dao` (Data Access Object):** Capa encargada de realizar las consultas SQL directas (`SELECT`, `INSERT`, `UPDATE`, `DELETE`) a la base de datos PostgreSQL utilizando el driver `.jar` de JDBC.
* **`service` (Lógica de Negocio):** Capa intermedia que procesa las reglas del sistema antes de enviar o recibir datos de la base de datos.
* **`menu` (Interfaz de Consola):** El servicio encargado de pintar el menú en pantalla, capturar lo que digita el usuario mediante la librería `Scanner` y controlar el flujo de navegación.
* **`conexion`:** Contiene la clase encargada de abrir y cerrar las conexiones con el servidor de base de datos.

---

## 🚀 Funcionalidades Principales (CRUD)

El sistema actualmente se enfoca en el módulo de gestión de stock utilizando las tablas **`autos`** y **`tipo_vehiculo`**:

1.  **Listar Vehículos (Read):** Muestra los autos en stock conectándolos con su respectivo tipo de vehículo mediante consultas relacionales (`INNER JOIN`).
2.  **Registrar Vehículo (Create):** Permite ingresar un nuevo auto al sistema asociándole un tipo de vehículo existente.
3.  **Actualizar Vehículo (Update):** Modifica los datos de un vehículo existente (como precio, año, modelo, etc.).
4.  **Eliminar Vehículo (Delete):** Remueve un auto del stock de forma definitiva.

---

## 🔒 Robustez y Seguridad en Consola

Para evitar que el programa se caiga de golpe por un mal ingreso del usuario, se implementaron las siguientes medidas:
* **Manejo de Excepciones (`try-catch`):** Todo el flujo de ingreso de datos y conexión a la base de datos está blindado. Si el usuario ingresa texto en un campo numérico (como el precio o el año), el sistema lo detecta, muestra un mensaje amigable y evita que la aplicación colapse.
* **Validación con Scanner:** Control estricto de los flujos de consola y limpieza de buffers.

---

## 🗄️ Modelo de Base de Datos y Futuras Mejoras

El diseño de la base de datos cuenta con tablas ya estructuradas que no se usan activamente en esta versión de consola, pero quedan como base para el crecimiento del sistema:

* **`autos`** (En uso)
* **`tipo_vehiculo`** (En uso)
* **`cliente`** (Pendiente para el futuro sistema de login).
* **`favoritos_cliente`** (Pendiente para el futuro sistema de favoritos).
* **`imagenes_auto`** (Pendiente para cuando se implemente una interfaz gráfica, ya que por consola es imposible renderizar o mostrar imágenes reales de los vehículos).

> 💾 **¡Base de datos incluida!** El archivo de respaldo `.sql` con toda la estructura de tablas lista para importar se encuentra dentro del proyecto en la carpeta `/database`.

---

## 📦 Requisitos para Correr el Proyecto

1.  **Java JDK 17** o superior.
2.  **PostgreSQL** como motor de base de datos.
3.  El archivo conector JDBC de PostgreSQL (`postgresql-XXX.jar`) agregado a las dependencias de tu proyecto.
4.  Importar el script de la base de datos que se encuentra en `/database` en tu pgAdmin y configurar tus credenciales en la clase de conexión en Java.

---

## 🤖 Créditos

* README creado con la ayuda de **Gemini**.
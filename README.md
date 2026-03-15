Proyecto de Gestión de Alquiler de Vehículos (AA2)

Este proyecto es una aplicación de consola en Java diseñada para la gestión de una empresa de alquiler de vehículos (VehiculosRent). Permite administrar flotas, agencias, clientes y contratos de alquiler utilizando conceptos avanzados de Programación Orientada a Objetos.

🚀 Características principales

Gestión de Flotas: Añadir, listar y eliminar vehículos (Coches, Motos y Camiones).

Polimorfismo: Uso de una clase abstracta base y herencia para tipos específicos de vehículos.

Validación de Datos: Sistema robusto de entrada por consola mediante try-catch para evitar errores de formato y control de rangos numéricos.

Persistencia: Gestión de datos en memoria mediante colecciones ArrayList.

🛠️ Estructura del Proyecto

Vehiculo: Clase abstracta base.

Coche, Moto, Camion: Subclases con atributos específicos.

Flota: Clase encargada de almacenar y gestionar los objetos Vehiculo.

Agencia y VehiculosRent: Clases de nivel superior que organizan la estructura empresarial.

ContratoAlquiler: Gestiona la relación entre clientes y vehículos.

💻 Cómo ejecutarlo

Desde el archivo JAR (Recomendado)
Para ejecutar la aplicación directamente desde la terminal, utiliza el siguiente comando:

Bash

java -jar AA2_AlquilerVehiculos.jar

Desde el código fuente

Abre el proyecto en un IDE (como IntelliJ IDEA).

Asegúrate de que la carpeta src esté marcada como Source Root.

Ejecuta la clase AA2_AlquilerVehiculos.

📖 Documentación

El proyecto incluye documentación técnica generada con Javadoc. Para consultarla, abre el archivo index.html dentro de la carpeta javadoc.

# Arrendadora Patito

Sistema de escritorio para la gestión integral de una arrendadora de vehículos, desarrollado en Java bajo el patrón arquitectónico **MVC (Modelo-Vista-Controlador)** y el patrón de persistencia **DAO (Data Access Object)** con base de datos local **SQLite**.

## Características principales

* **Gestión de vehículos:** Registro, modificación, eliminación y consulta de inventario. Soporta tres categorías con cálculo polimórfico de tarifas (`AutoCompacto`, `SUV` y `CamionetaCarga`), además de control de disponibilidad.
* **Gestión de clientes:** Alta de clientes con generación automática de ID, búsqueda por identificador o licencia de conducir, edición y baja con validación de integridad.
* **Gestión de rentas y reservaciones:** Creación, modificación y cancelación de rentas. Calcula el costo total combinando la tarifa base del vehículo por días y la cobertura de seguro seleccionada (`SeguroBasico` o `SeguroAmplio`).
* **Reportes y filtros:** Visualización del historial de rentas con filtros por periodo y búsqueda por vehículo/placa.
* **Persistencia automática:** Base de datos SQLite embebida (`arrendadora.db`) que inicializa sus tablas automáticamente al ejecutar la aplicación, sin necesidad de configurar servidores externos.

## Arquitectura y estructura del proyecto

El código fuente se encuentra organizado en `Arrendadora_Patito/src/` dividido en cinco paquetes:

```text
Arrendadora_Patito/
└── src/
    ├── modelo/
    │   ├── EmpresaRenta.java      # Fachada principal del modelo de negocio
    │   ├── Vehiculo.java          # Clase abstracta base
    │   ├── AutoCompacto.java      # Subclase de Vehiculo
    │   ├── SUV.java               # Subclase de Vehiculo
    │   ├── CamionetaCarga.java    # Subclase de Vehiculo
    │   ├── SeguroVehicular.java   # Interfaz para estrategias de seguro
    │   ├── SeguroBasico.java      # Implementación de SeguroVehicular
    │   ├── SeguroAmplio.java      # Implementación de SeguroVehicular
    │   ├── Cliente.java           # Entidad Cliente
    │   └── Renta.java             # Entidad Renta
    ├── dao/
    │   ├── ConexionDB.java        # Conexión JDBC e inicialización de tablas SQLite
    │   ├── ClienteDAO.java        # Operaciones CRUD de clientes
    │   ├── VehiculoDAO.java       # Operaciones CRUD de vehículos
    │   └── RentaDAO.java          # Operaciones CRUD de rentas
    ├── control/
    │   └── ControladorRenta.java  # Controlador MVC y manejo de eventos Swing
    ├── gui/
    │   └── Interfaz.java          # Interfaz gráfica (javax.swing.JFrame)
    └── test/
        └── TestRenta.java         # Punto de entrada de la aplicación (main)

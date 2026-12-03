# Sistema de Gestión de Taller de Reparación

Aplicación de consola en Java desarrollada bajo el paradigma de Programación Orientada a Objetos (POO) para administrar órdenes de reparación de celulares y laptops.

## 1. Cómo ejecutar
1. Abrir el proyecto **TallerReparacion** en Apache NetBeans (compatible con JDK 17 o superior).
2. Verificar que exista el archivo `data/ordenes.csv` en la carpeta raíz del proyecto.
3. Ejecutar la clase principal `tallerreparacion.Main` (presionar **F6** en NetBeans).
4. Utilizar las opciones numéricas del menú en consola:
   - `1`: Mostrar todas las órdenes registradas.
   - `2`: Registrar una nueva orden (Celular o Laptop).
   - `3`: Buscar una orden por número de folio.
   - `4`: Salir del sistema.

## 2. Decisiones de diseño
- **Herencia y Abstracción:** Se creó la clase abstracta `Equipo` con los atributos comunes (`folio`, `cliente`, `modelo`, `costoBase`) y el método abstracto `calcularTotal()`, del cual heredan `Celular` y `Laptop`.
- **Polimorfismo:** Ambas clases hijas sobrescriben (`@Override`) los métodos `calcularTotal()` e `info()` para aplicar reglas de cobro propias (cargo fijo de $1,200 por cambio de pantalla en celulares y suma del costo de refacción en laptops).
- **Colecciones:** La clase `Taller` administra los registros mediante un `ArrayList<Equipo>`, permitiendo almacenar distintos tipos de dispositivos en una sola estructura dinámica.
- **Manejo de Excepciones:** Se implementó la excepción personalizada `TallerException` para validar reglas de negocio (campos vacíos, costo base mayor a 0, folios duplicados o inexistentes) y bloques `try-with-resources` para lectura/escritura segura de archivos.

## 3. Formato de archivos
La persistencia se realiza en texto plano dentro de `data/ordenes.csv`, usando comas como separador (una orden por línea) con la siguiente estructura:

`TIPO,FOLIO,CLIENTE,MODELO,COSTO_BASE,EXTRA`

- **Celular:** `EXTRA` es un booleano (`true` / `false`) que indica si requiere cambio de pantalla.
- **Laptop:** `EXTRA` es un valor decimal que representa el costo de la pieza.

**Ejemplo (`data/ordenes.csv`):**
```text
CELULAR,1,Ana,iPhone 13,200.0,true
LAPTOP,2,Luis,Lenovo,300.0,500.0
CELULAR,3,Maria,Samsung S23,150.0,false

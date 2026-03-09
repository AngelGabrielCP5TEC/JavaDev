# Sistema de Gestión Estudiantil

## Descripción General

Sistema de gestión educativa desarrollado en Java que permite registrar, administrar y consultar información de estudiantes. Implementa conceptos de programación orientada a objetos como herencia y polimorfismo para clasificar estudiantes en diferentes categorías.

## Estructura del Proyecto

El programa está organizado en una jerarquía de clases que modela una estructura educativa:

```
Persona
  └── Estudiante (abstracta)
        ├── EstudianteBecado
        └── EstudianteRegular
```

---

## Clases Principales

### **Persona**
Clase base que representa a una persona con información fundamental:
- **Atributos:**
  - `nombre`: Nombre de la persona
  - `edad`: Edad de la persona

- **Métodos principales:**
  - `getNombre()` / `setNombre()`
  - `getEdad()` / `setEdad()`

---

### **Estudiante**
Clase abstracta que extiende `Persona` y define características comunes a todos los estudiantes:
- **Atributos:**
  - `nota`: Calificación del estudiante (heredado de Persona: nombre, edad)

- **Métodos principales:**
  - `getNota()`: Obtiene la nota del estudiante
  - `obtenerTipo()`: Método abstracto que cada subclase implementa
  - `obtenerEstado()`: Determina si el estudiante está aprobado (nota ≥ 6) o reprobado
  - `mostrarInfo()`: Muestra nombre y nota en consola

---

### **EstudianteBecado**
Representa un estudiante que recibe beca educativa:
- Implementa `obtenerTipo()` retornando "Becado"
- Hereda todas las funcionalidades de Estudiante

### **EstudianteRegular**
Representa un estudiante sin beca:
- Implementa `obtenerTipo()` retornando "Regular"
- Hereda todas las funcionalidades de Estudiante

---

## Funcionalidades del Sistema

El programa incluye un menú interactivo que permite:

1. **Registrar estudiante**: Agregar nuevos estudiantes (regular o becado) con nombre, edad y nota
2. **Ver calificaciones**: Listar las notas de todos los estudiantes registrados
3. **Ver estadísticas**: Mostrar promedios y análisis general del grupo
4. **Buscar estudiante**: Localizar a un estudiante por nombre
5. **Mostrar tabla de estudiantes**: Visualizar todos los estudiantes en formato tabular
6. **Ordenar estudiantes**: Organizar la lista por nota en orden descendente
7. **Salir**: Cerrar la aplicación

---

## Características Técnicas

- ✓ Validación de entrada de datos
- ✓ Uso de colecciones (`ArrayList`)
- ✓ Ordenamiento automático de datos
- ✓ Herencia y polimorfismo
- ✓ Manejo de excepciones
- ✓ Interface de usuario por consola

---

## Requisitos

- Java 8 o superior
- Terminal/Consola para ejecutar la aplicación

## Compilación y Ejecución

```bash
javac *.java
java Main
```

---

## Notas

- La nota mínima para aprobar es **6.0**
- El sistema mantiene los estudiantes en memoria durante la ejecución
- Los datos se pierden al cerrar la aplicación 

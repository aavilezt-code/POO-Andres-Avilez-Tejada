# Programación Orientada a Objetos 2026-2S

## Universidad
**Universidad:** Universidad Nacional de Colombia

## Docente
**Docente:** Walter Hugo Arboleda Mazo

## Estudiante
**Estudiante:** Andres Felipe Avilez Tejada

## Descripción del curso
Este repositorio contiene las actividades prácticas del curso de **Programación Orientada a Objetos 2026-2S**. Cada actividad aborda conceptos específicos de POO usando **Java** como lenguaje de programación, basándose en el libro **"Ejercicios de programación orientada a objetos con Java y UML"** de Leonardo Bermón Angarita.

## Actividades

### Actividad 1 (10%)
**Conceptos básicos de POO**

- Definición de clases, atributos y métodos
- Constructores y encapsulación
- Getters y setters

### Actividad 2 (20%)
**POO intermedia**

- Definición de atributos con tipos primitivos
- Métodos con y sin valores de retorno
- Métodos con parámetros
- Figuras geométricas y operaciones bancarias

### Actividad 3 (10%)
**Interfaces Gráficas y Modelado UML**

- Desarrollo de Interfaces Gráficas de Usuario (GUI)
- Ejercicio 8.2 y 8.3 (Notas de estudiantes y Figuras geométricas)
- Diseño de diagramas UML (Clases, Objetos y Casos de Uso)

### Actividad 4 (20%)
**Herencia, Polimorfismo y Clases Abstractas**

- Herencia, paquetes y sobrescritura de métodos (`CuentaBancaria` e `Inmuebles`)
- Polimorfismo y jerarquías de clases (`Universidad`)
- Clases y métodos abstractos (`Animales` y `CarreraCiclistica`)

### Actividad 5 (20%)
**Excepciones, Validación de Campos y Lectura de Archivos con Interfaz Gráfica**

- Manejo de excepciones (`try`, `catch`, `finally`), lanzamiento explícito (`throw`) y bloques `catch` múltiples
- Ejercicios 6.4, 6.5, 6.6, 6.7 y 6.8 con interfaz gráfica en Java Swing
- Validación de datos de entrada y lectura de archivos de texto mediante flujos (`java.io`)

### Actividad 6 (20%)
**Interfaz Gráfica y Archivos de Texto (CRUD)**

- Implementación de formulario en Java Swing con operaciones **Create, Read, Update y Delete**
- Persistencia de contactos en archivo de texto (`friendsContact.txt`) mediante `File` y `RandomAccessFile`
- Diseño de diagramas UML (Clases y Casos de Uso)

## Estructura del repositorio

Cada actividad tiene su propia carpeta con su README.md específico y código fuente:

- [**Actividad 1**](src/Activity1)
- [**Actividad 2**](src/Activity2)
- [**Actividad 3**](src/Activity3)
- [**Actividad 4**](src/Activity4)
- [**Actividad 5**](src/Activity5)
- [**Actividad 6**](src/Activity6)

## Requisitos

- **Java Development Kit (JDK):** Versión 17 o superior
- **IDE recomendado:** IntelliJ IDEA, Visual Studio Code (con Extension Pack for Java) o NetBeans
- **Compilación y ejecución desde consola (Actividad 5):**

```bash
javac -d out src/Activity5/*.java src/Activity5/*/*.java
java -cp out Activity5.MainActivity5

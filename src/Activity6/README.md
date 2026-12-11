# Actividad 6 - Interfaz Gráfica y Archivos de Texto (CRUD)

- **Asignatura:** Programación Orientada a Objetos (2026-2S)
- **Universidad:** Universidad Nacional de Colombia
- **Docente:** Walter Hugo Arboleda Mazo
- **Estudiante:** Andres Felipe Avilez Tejada
- **Referencia bibliográfica:** *Ejercicios de programación orientada a objetos con Java y UML* — Leonardo Bermón Angarita (Capítulos 6 y 8)

## Descripción

Esta actividad implementa una aplicación de escritorio en **Java Swing** para la gestión de contactos almacenados en un archivo de texto plano (`friendsContact.txt`), integrando las cuatro operaciones **CRUD** (*Create, Read, Update, Delete*) mediante `File` y `RandomAccessFile`, con validación de campos y manejo de excepciones (`IOException`, `NumberFormatException`).

## Funcionalidades Implementadas

- **Create:** Registra un nuevo contacto (`nombre!numero`) verificando previamente que no exista un contacto con el mismo nombre o número telefónico.
- **Read:** Consulta un contacto específico por nombre (cargando sus datos en el formulario) o lista todos los contactos almacenados si el campo nombre está vacío.
- **Update:** Actualiza el número telefónico de un contacto existente reescribiendo el archivo mediante un archivo temporal (`temp.txt`).
- **Delete:** Elimina un contacto previa confirmación del usuario mediante `JOptionPane`, actualizando el archivo de texto de forma segura.

## Estructura del Código

```text
src/Activity6/
├── Contacto.java
├── GestorContactos.java
├── VentanaPrincipal.java
├── MainActivity6.java
└── README.md

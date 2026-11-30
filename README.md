![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Actividad Formativa Semana 6 – Jerarquías de Clases con Herencia Simple
## 👤 Autor del proyecto
- **Nombre completo:** Catalina García Santana
- **Sección:** PRY220
- **Carrera:** Analista Programador Computacional
- **Sede:** Duoc UC Online

---

## 📘 Descripción general del sistema
Este proyecto corresponde a la Actividad Formativa de la Semana 6 (Experiencia 3) de la asignatura *Desarrollo Orientado a Objetos I*.
Actualización de LLanquihueTouApp.

En esta etapa se amplía la solución desarrollada para la agencia **Llanquihue Tour**, estructurando una **jerarquía de clases basada en herencia simple** para modelar y gestionar diferentes categorías de servicios turísticos de manera modular y extensible:

* **Rutas gastronómicas**
* **Paseos lacustres**
* **Excursiones culturales**

El sistema reutiliza atributos comunes como nombre y duración, e incorpora atributos especializados en cada subclase, permitiendo desplegar la información completa por consola a través de la clase ejecutable.

---

## ⚙️ Conceptos Clave de POO Aplicados

* **Herencia Simple (`extends` / `super`):** Creación de la superclase base `ServicioTuristico` y sus subclases especializadas `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`.
* **Sobrescritura de Métodos (`@Override`):** Uso de `super.toString()` en las subclases para extender la salida de los atributos heredados (`nombre` y `duracionHoras`) incorporando los atributos específicos.
* **Encapsulamiento:** Definición de atributos privados, constructores parametrizados y métodos de acceso *getters* y *setters*.
* **Arquitectura Modular por Responsabilidad:** Organización del código en los paquetes `model`, `data` y `ui` siguiendo buenas prácticas de diseño orientado a objetos.

---

## 🗂️ Estructura general del proyecto

```plaintext
📁 src/
├── model/ # Jerarquía de clases (ServicioTuristico, RutaGastronomica, PaseoLacustre, ExcursionCultural)
├── data/  # Creación e impresión de instancias de prueba (GestorServicios.java)
└── ui/    # Clase principal ejecutable del sistema (Main.java)
```
## 💻 Requisitos y Ejecución
- **Lenguaje:** Java (JDK 17 o superior)
- **IDE Recomendado:** Apache NetBeans / IntelliJ IDEA
- **Gestor de versiones:** Git / GitHub

### Pasos para ejecutar:
1. **Clonar o descargar el repositorio:**
```bash
git clone https://github.com/catagarciag-code/CatalinaGarcia_LlanquihueTourApp_S5
```

![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Actividad Formativa Semana 7 – Polimorfismo y Colecciones Genéricas
## 👤 Autor del proyecto
- **Nombre completo:** Catalina García Santana
- **Sección:** PRY220
- **Carrera:** Analista Programador Computacional
- **Sede:** Duoc UC Online

---

## 📘 Descripción general del sistema
Este proyecto corresponde a la Actividad Formativa de la Semana 7 (Experiencia 3) de la asignatura "Desarrollo Orientado a Objetos I". 
En esta etapa se evoluciona la aplicación Llanquihue Tour, incorporando polimorfismo dinámico y el uso de colecciones genéricas (`List<ServicioTuristico>`) para gestionar el catálogo de servicios turísticos de manera dinámica y centralizada.

El sistema permite almacenar instancias de las distintas subclases en una sola lista genérica y recorrerla ejecutando el comportamiento especializado de cada servicio a través del método sobrescrito `mostrarInformacion()`.

---

## ⚙️ Conceptos Clave de POO Aplicados

* **Polimorfismo y Sobrescritura de Métodos (`@Override`):** Declaración del método `mostrarInformacion()` en la superclase `ServicioTuristico` y su sobrescritura especializada en cada subclase (`RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural`).
* **Colecciones Genéricas (`List<T>` / `ArrayList<T>`):** Implementación de una colección de tipo `List<ServicioTuristico>` en `GestorServicios.java` para agrupar y manipular dinámicamente diferentes tipos de servicios.
* **Recorrido Polimórfico (`for-each`):** Procesamiento del catálogo mediante un bucle `for-each` que invoca `mostrarInformacion()` desde la referencia de la superclase, eliminando la necesidad de verificaciones explícitas de tipo (`instanceof`) o casteos.
* **Herencia Simple (`extends` / `super`):** Reutilización de la jerarquía de clases base construida en la fase previa.
* **Arquitectura Modular por Paquetes:** Mantención de la estructura de tres capas (`model`, `data`, `ui`) para garantizar una separación clara de responsabilidades.

---

## 🗂️ Estructura general del proyecto

```plaintext
📁 src/
├── model/ Jerarquía de clases (ServicioTuristico, RutaGastronomica, PaseoLacustre, ExcursionCultural)
├── data/  Colección polimórfica List<ServicioTuristico> y lógica de gestión (GestorServicios.java)
└── ui/    Clase principal ejecutable del sistema (Main.java)
```

## 💻 Requisitos y Ejecución
- **Lenguaje:** Java (JDK 17 o superior)
- **IDE Recomendado:** Apache NetBeans / IntelliJ IDEA
- **Gestor de versiones:** Git / GitHub

### Pasos para ejecutar:
1. **Clonar o descargar el repositorio:**
```bash
git clone https://github.com/catagarciag-code/CatalinaGarcia_LlanquihueTourApp_S5.git
```

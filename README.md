# ISO2-2026-GrupoC2.05-Testing-P2: Determinación de Tipología de Becas Universitarias

Repositorio correspondiente al **Problema 2** de la asignatura **Ingeniería del Software II** (Curso Académico 2026/2027) — Escuela Superior de Informática de Ciudad Real, Universidad de Castilla-La Mancha (UCLM).

---

## 📋 Descripción del Problema 2

El objetivo es implementar y validar mediante pruebas sistemáticas un algoritmo que, a partir de los datos socioeconómicos y académicos de un estudiante universitario, determine la tipología de beca más adecuada.

### 🎓 Parámetros de Entrada y Reglas de Negocio
- **Variables de entrada:** Nota media, renta familiar, distancia del domicilio al campus universitario, grado de discapacidad acreditado (%) y número de hermanos.
- **Tipologías de beca:**
  - **Beca de Excelencia:** Nota media $\ge 8,5$ y renta familiar $< 30.000$ € (exención total de tasas más dotación de 1.000 €).
  - **Beca de Residencia:** Nota media entre $6,5$ y $8,4$, renta familiar $< 20.000$ € y distancia al campus $> 50$ km (exención total más ayuda de alojamiento).
  - **Beca de Familia Numerosa:** Nota media $\ge 5,0$, renta familiar $< 15.000$ € y 3 o más hermanos (exención total de tasas).
  - **Beca de Inclusión:** Grado de discapacidad $\ge 33\%$ y nota media $\ge 5,0$ (exención total más dotación de apoyo tecnológico).
- **Control de ambigüedad y excepciones:**
  - Se debe garantizar que no existan ambigüedades en la asignación o definir explícitamente las suposiciones y excepciones en caso de solapamiento.
  - Validación de rangos (notas entre 0 y 10, rentas y distancias no negativas, porcentajes de discapacidad entre 0% y 100%).

### 🏛️ Principios de Diseño
- **Principios SOLID:** Código desacoplado, modular y de alta cohesión.
- **Separación de capas:** Separación estricta entre la **lógica de negocio/dominio** y la **interfaz de usuario** (CLI).
- **Entrada/Salida por consola:** Componente independiente para lectura por teclado y renderizado de resultados en terminal.

---

## 👥 Reparto del Flujo de Trabajo por Parejas

| Fase | Tarea | Rama Git | Responsables |
| :--- | :--- | :--- | :--- |
| **Paso 1** | **Implementación del programa** (Maven, lógica de dominio, CLI, desacoplamiento, SOLID) | `develop` | **Sub-equipo 2:** Gabriel Martín García-Aranda y Miguel Ángel León Mata |
| **Paso 2** | **Diseño de casos de prueba teóricos** (Clases de equivalencia, límites, MC/DC, combinatoria, informe LaTeX/PDF) | Documentación (`documents/`) | **Sub-equipo 3:** Pedro Molero Arenas, Rubén León Castellanos y Javier Prieto Jaime |
| **Paso 3** | **Implementación de pruebas en JUnit** (Tests unitarios en `src/test/java`, informes JaCoCo y Surefire, cobertura $\ge 80\%$) | `hotfix` | **Sub-equipo 1:** Óscar Aceña Herrera y Rodrigo Juanes Díaz-Carralero |

---

## 📁 Estructura del Repositorio

```text
ISO2-2026-GrupoC2.05-Testing-P2/
├── .github/
│   └── workflows/
│       └── maven.yml               # Pipeline de CI (Build y test en Java 21)
├── documents/
│   ├── T2_ESP_2026-27v1.1.pdf              # Enunciado oficial de la práctica
│   ├── ISO2-2026-GrupoC2.05-Testing-P2.tex # Memoria técnica en LaTeX (Pasos 2 y 3)
│   ├── ISO2-2026-GrupoC2.05-Testing-P2.pdf # Memoria técnica compilada en PDF
│   ├── casos_p2.csv                        # Casos de prueba diseñados
│   ├── modelo_p2.txt                       # Modelo de entrada para PICT
│   ├── test-coverage.png                   # Captura del informe JaCoCo
│   └── Makefile                            # Compilación automatizada de la memoria en PDF
├── src/
│   ├── main/
│   │   └── java/
│   │       └── es/uclm/esi/iso2/scholarship/
│   │           ├── domain/                 # Algoritmo de asignación, entidades y reglas
│   │           └── exceptions/             # Excepciones de negocio y validación
│   └── test/
│       ├── java/
│       │   └── es/uclm/esi/iso2/scholarship/
│       │       └── domain/
│       │           ├── EstudianteTest.java     # Pruebas unitarias de Estudiante (2 tests)
│       │           └── TipologiaBecaTest.java  # Batería parametrizada (221 tests)
│       └── resources/
│           └── casos_p2.csv                # Casos de prueba parametrizados (@CsvFileSource)
├── pom.xml                         # Configuración Maven (Java 21, JUnit 5, JaCoCo, Surefire)
└── README.md                       # Documentación principal del repositorio
```

---

## ⚙️ Requisitos del Entorno

- **Java Development Kit (JDK):** Versión 21 (LTS)
- **Apache Maven:** Versión 3.9+
- **LaTeX / latexmk:** (Para compilar la documentación en `documents/`)

---

## 🚀 Compilación, Ejecución y Testing

### 1. Compilación del proyecto
```bash
mvn clean compile
```

### 2. Ejecución de las pruebas unitarias
```bash
mvn test
```

### 3. Generación del informe de cobertura (JaCoCo)
```bash
mvn clean verify
```
Los informes generados se encontrarán en:
- **Surefire:** `target/surefire-reports/`
- **JaCoCo:** `target/site/jacoco/index.html`

> 🎯 **Objetivo de cobertura:** Cobertura $\ge 80\%$ en los métodos críticos de negocio.

### 4. Compilación de la memoria técnica en PDF
```bash
cd documents
make
```

---

## 🌿 Política de Ramas

- `main`: Código final validado, con tests completos y documentación consolidada.
- `develop`: Desarrollo de la lógica de dominio y CLI (Paso 1).
- `hotfix`: Implementación de los casos de prueba JUnit y ajustes de cobertura (Paso 3).

---

## 🔗 Enlaces de Interés

- **Repositorio Principal del Grupo:** [ISO26-ISO2-3C2.05](https://github.com/oscaracena-alu/ISO26-ISO2-3C2.05)
- **Hub de la Sección Testing (Wiki Principal):** [Parte Testing](https://github.com/oscaracena-alu/ISO26-ISO2-3C2.05/wiki/Parte-Testing)
- **Wiki de este Proyecto:** [Wiki Testing-P2](https://github.com/oscaracena-alu/ISO2-2026-GrupoC2.05-Testing-P2/wiki)
- **Informe de Pruebas (PDF):** [ISO2-2026-GrupoC2.05-Testing-P2.pdf](documents/ISO2-2026-GrupoC2.05-Testing-P2.pdf)

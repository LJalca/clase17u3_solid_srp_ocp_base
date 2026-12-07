# Guía de Trabajo Autónomo (TA • 1.0 Hora) — Sesión 17 (Unidad 3)

**Asignatura:** Programación Orientada a Objetos (`CDS-0201`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Actividad SGA:** *Identificar responsabilidades múltiples en una clase de ejemplo.*

---

## 1. Objeto de Estudio: `src/FacturaSobrecargada.java`
Descarga o abre el repositorio base oficial (`https://github.com/LJalca/clase17u3_solid_srp_ocp_base`) y revisa detenidamente la clase `FacturaSobrecargada.java`.

## 2. Consigna de Análisis (para integrar en tu Informe PDF)
Completa la siguiente matriz identificando cada responsabilidad mezclada, su razón independiente de cambio y la clase especializada a la que debe trasladarse en Java:

| Bloque / Método en `FacturaSobrecargada` | Responsabilidad detectada | ¿Por qué tendría que cambiar en el mundo real? | Principio violado (`SRP` / `OCP`) | Clase destino en el diseño limpio |
| :--- | :--- | :--- | :--- | :--- |
| Atributos (`numero`, `cliente`, `montoBase`) | Modelo de datos de la factura | Cambia si se agregan campos fiscales | Base de dominio | `Factura` |
| `if/else` de `tipoCliente` | Regla variable de descuento | Cambia cuando marketing lanza promociones | `SRP` y `OCP` | `PoliticaDescuento` + implementaciones |
| Cálculo de subtotal + IVA `1.15` | Regla aritmética / tributaria | Cambia si cambia el porcentaje de IVA | `SRP` | `CalculadoraFactura` |
| `generarResumen()` | Presentación / formato de salida | Cambia si cambia el formato visual o moneda | `SRP` | `FormateadorFactura` |
| `guardarEnRegistro()` | Persistencia en almacenamiento | Cambia si mañana se guarda en archivo o BD | `SRP` | `RepositorioFactura` |

## 3. Pregunta de Reflexión Breve (3–5 líneas)
Explica con tus propias palabras qué riesgo ocurre en mantenimiento cuando una sola clase mezcla lógica financiera, presentación y almacenamiento.

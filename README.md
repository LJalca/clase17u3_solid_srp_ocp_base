# Practica Sesion 17 (Unidad 3) — Principios SOLID: SRP y OCP en Java

**Institucion:** ESPAM MFL • Carrera de Ingenieria en Desarrollo de Software (Modalidad En Linea)  
**Asignatura:** Programacion Orientada a Objetos (`CDS-0201`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de sesion:** Lunes 07/12/2026 (`17:00 - 19:00`)

---

## Objetivo

1. **TA (1.00h):** Analizar `src/FacturaSobrecargada.java` e identificar las responsabilidades mezcladas que violan SRP y la cadena `if/else` que viola OCP.
2. **AP (2.00h):** Completar los **4 bloques `TODO`** del diseno refactorizado separando responsabilidades (**SRP**) y extendiendo descuentos mediante interfaces (**OCP**).

---

## Estructura del Proyecto Base

```text
clase17u3_solid_srp_ocp_base/
├── .gitignore
├── README.md
└── src/
    ├── FacturaSobrecargada.java  # Caso de estudio TA: clase monolitica con 4 responsabilidades
    ├── Factura.java               # Provisto: entidad de datos de factura
    ├── PoliticaDescuento.java     # Provisto: interfaz OCP para descuentos
    ├── DescuentoRegular.java      # Provisto: implementacion base (5%)
    ├── CalculadoraFactura.java    # TODO 1 (SRP): calculo de descuento, IVA (15%) y total
    ├── FormateadorFactura.java    # TODO 2 (SRP): generacion de resumen formateado
    ├── RepositorioFactura.java    # TODO 3 (SRP): almacenamiento en lista y conteo
    ├── DescuentoFrecuente.java    # TODO 4 (OCP): nueva politica de descuento (15%)
    └── Main.java                  # Provisto: ejecucion y pruebas
```

---

## Compilacion y Ejecucion

```bash
javac -d out src/*.java
java -cp out Main
```

En Windows PowerShell:

```powershell
javac -d out (Get-ChildItem src/*.java).FullName
java -cp out Main
```

## Salida Esperada (cuando todos los TODO esten completos)

```text
FAC-001 | Comercial Manabi | Politica: Regular (5%) | Total: $109.25
FAC-002 | Agroindustria Sur | Politica: Frecuente (15%) | Total: $195.50
Facturas guardadas: 2
```

## Verificacion Rapida de los 4 TODO
- [ ] **TODO 1 (`CalculadoraFactura.java`):** Calcula descuento usando `PoliticaDescuento`, aplica IVA 15% y retorna el total.
- [ ] **TODO 2 (`FormateadorFactura.java`):** Usa `Locale.US` y devuelve la linea de resumen exacta.
- [ ] **TODO 3 (`RepositorioFactura.java`):** Almacena facturas no nulas y retorna la cantidad exacta.
- [ ] **TODO 4 (`DescuentoFrecuente.java`):** Extiende el sistema al 15% sin modificar `CalculadoraFactura`.

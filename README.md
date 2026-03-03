# Examen de Recuperación — Unidad 2 (Java, sin arreglos)

## Objetivo

Evaluar estructuras de control (if/else, while), validación de entradas con Scanner.hasNextX, uso de métodos static, y control de flujo con continue, break y return.

## Restricciones

1. Prohibido usar arreglos (arrays), colecciones (List, Set, Map) o streams.
2. Prohibido usar archivos, bases de datos o librerías externas.
3. Todo debe estar en consola.
4. No se acepta trabajo en la rama main. Si realizas push a main, el examen queda reprobado.

## Entrega (Git)

1. Clona el repositorio:
   git clone <URL\_DEL\_REPO>
2. Entra a la carpeta:
   cd <carpeta\_del\_repo>
3. Crea tu rama con la nomenclatura:
   nombres-apellidoPaterno-gradoygrupo
   Ejemplo: elieldavid-rodriguez-2c
4. Cambia a tu rama:
   git checkout -b elieldavid-rodriguez-2c
5. Abre el proyecto en IntelliJ (carpeta del repositorio) y resuelve el examen.
6. Guarda cambios, realiza commits y sube tu rama:
   git add .
   git commit -m "Recuperación U2: solución"
   git push -u origin elieldavid-rodriguez-2c

## Estructura del proyecto

* src/Main.java
* src/RecoveryService.java

## Compilar y ejecutar

1. Compilar:
   javac -d out src/\*.java
2. Ejecutar programa:
   java -cp out Main

## Problema

Construye un programa de consola para registrar tickets de atención y generar un resumen.

El programa opera por ciclos y se detiene cuando el usuario escriba FIN como folio.

### Entrada por ticket

En cada iteración solicita:

1. Folio (String). Si es FIN (sin importar mayúsculas), termina el ciclo y muestra el resumen final.
2. Tipo (int): 1) Soporte  2) Cobranza  3) Ventas
3. Minutos estimados (int)

### Validaciones obligatorias

A) Folio:

* No puede ser null ni estar vacío/en blanco.
* Debe tener exactamente 6 caracteres.
  Si falla: imprimir "Folio inválido" y usar continue.

B) Tipo:

* Debe ser entero (usar hasNextInt). Si no es entero: imprimir "Tipo inválido" y terminar con return.
* Debe ser 1, 2 o 3. Si no lo es: imprimir "Tipo inválido" y usar continue.

C) Minutos:

* Debe ser entero (usar hasNextInt). Si no es entero: imprimir "Minutos inválidos" y terminar con return.
* Debe estar entre 1 y 180. Si no cumple: imprimir "Minutos inválidos" y usar continue.

### Reglas de negocio

* Si el tipo es Soporte (1) y los minutos son mayores a 120: imprimir "ESCALADO" y terminar el ciclo con break.
* En cualquier ticket válido, clasifica la carga:

  * BAJA si minutos <= 30
  * MEDIA si 31..90
  * ALTA si > 90

### Resumen final

Al finalizar (por FIN o por break), imprime:

* totalTicketsValidos
* totalSoporte, totalCobranza, totalVentas
* totalBaja, totalMedia, totalAlta
* promedioMinutos (2 decimales) usando solo acumuladores (sin arreglos)

## Métodos obligatorios (en RecoveryService)

Implementa estos métodos static:

* boolean esFolioValido(String folio)
* boolean esTipoValido(int tipo)
* boolean esMinutoValido(int minutos)
* String clasificarCarga(int minutos)

boolean debeEscalar(int tipo, int minutos)


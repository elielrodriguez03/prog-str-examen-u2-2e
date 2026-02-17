# prog-str-examen-u2-2e


Sección B — Práctica (70%)
Entrega: repositorio del grupo (en TU RAMA). No se permite el uso de arreglos en esta unidad, si no subes tu rama el examen no será calificado.

Problema práctico (2E) — Monitoreo de temperatura
Construye un programa de consola en Java para monitoreo de temperaturas.

Requerimientos (NO usar arreglos):
1) Solicita temperaturas (double) una por una hasta que el usuario ingrese -999 para terminar.
2) Validaciones tipo clase:
    - Antes de leer temperatura, usa Scanner.hasNextDouble(). Si NO es double, muestra "Entrada inválida" y termina con return.
3) Reglas:
    - Si una lectura está fuera del rango -20 a 60, ignórala con continue y muestra "Lectura fuera de rango".
    - Si una lectura es crítica (>= 50), muestra "ALERTA CRÍTICA" y termina el ciclo con break.

4) Usa métodos static (mínimo):
    - static boolean esRangoValido(double t)
    - static boolean gt esCritica(double t)
    - static String clasificar(double t)  // "BAJA" (<10), "NORMAL"(10..35), "ALTA"(>35)

5) Al finalizar imprime:
    - lecturasValidas, bajas, normales, altas
    - Si hubo alerta crítica, indícalo.



#Proceso obligatorio de entrega:
- Clonar el repositorio del grupo (ejemplo): git clone <URL_DEL_REPO>
- Entrar al repositorio: cd <carpeta_del_repo>
- Crear tu rama con la nomenclatura: nombres-apellidoPaterno-gradoygrupo
- Ejemplo EXACTO: elieldavid-rodriguez-2c
- Crear y cambiarte a tu rama (ejemplo): git checkout -b elieldavid-rodriguez-2c
- Dentro de tu rama, crear el proyecto y copiar/pegar los archivos base proporcionados.
- Realizar commits con mensajes claros.
- Subir tu rama al remoto: git push -u origin <tu_rama>
- NO se acepta trabajo en main. Si haces push a main, automáticamente estás reprobado en U2.
- Si no subes tu rama, el examen no será calificado ni revisado, sin excepciones.

#Criterio de evaluación (70 puntos)
- Se revisará el código directamente (métodos, validaciones, control de flujo, resultados).
- 50 pts — Implementación de métodos solicitados (firmas correctas, static, retornos correctos).
- 20 pts — Validaciones y control de flujo (if/else, break, continue, return) usados correctamente.

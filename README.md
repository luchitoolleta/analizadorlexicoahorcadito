# Analizador Léxico - Ahorcadito

Analizador léxico escrito en Java. Lee un archivo de código fuente Java
(por defecto `Ahorcadito.java`) y lo separa en tokens.

## Archivos

| Archivo | Qué hace |
|---|---|
| `Token.java` | Representa un token: tipo, lexema, línea y columna |
| `AnalizadorLexico.java` | Recorre el texto carácter por carácter y genera los tokens |
| `Main.java` | Lee el archivo, ejecuta el análisis y muestra los resultados |
| `Ahorcadito.java` | Juego del ahorcado, usado como código de entrada |
| `pruebas/prueba_completa.txt` | Ejemplo sin errores que usa todos los tipos de token |
| `pruebas/prueba_errores.txt` | Ejemplo con errores léxicos a propósito |

## Cómo compilar y ejecutar

```
javac *.java
java Main
java Main pruebas/prueba_completa.txt
java Main pruebas/prueba_errores.txt
```

## Tipos de token

PALABRA_RESERVADA, IDENTIFICADOR, NUMERO_ENTERO, NUMERO_DECIMAL, CADENA,
CARACTER, DELIMITADOR, OP_ARITMETICO, OP_RELACIONAL, OP_LOGICO,
OP_ASIGNACION, OP_TERNARIO y ERROR.

Los espacios y los comentarios (`//` y `/* */`) se ignoran.

## Salida

1. Lista de tokens con su línea y columna
2. Cantidad de tokens por tipo
3. Tabla de símbolos (identificadores y la línea donde aparecen por primera vez)
4. Errores léxicos con su ubicación

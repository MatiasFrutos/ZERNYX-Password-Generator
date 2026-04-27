============================================================
ZERNYX PASSWORD GENERATOR
============================================================

Creado por:
Matias Frutos · ZERNYX

------------------------------------------------------------
DESCRIPCION
------------------------------------------------------------

ZERNYX Password Generator es una herramienta de escritorio
desarrollada en Java para generar contraseñas seguras de forma
rapida, local y simple.

El programa no utiliza internet, no envia informacion a ningun
servidor y funciona completamente en la computadora del usuario.

------------------------------------------------------------
FUNCIONES PRINCIPALES
------------------------------------------------------------

- Generar contraseñas seguras.
- Elegir longitud de la contraseña.
- Incluir mayusculas.
- Incluir minusculas.
- Incluir numeros.
- Incluir simbolos.
- Copiar la contraseña al portapapeles.
- Mostrar nivel basico de seguridad.
- Interfaz simple, compacta y clara.

------------------------------------------------------------
TECNOLOGIAS UTILIZADAS
------------------------------------------------------------

- Java
- Java Swing
- SecureRandom para generacion aleatoria segura

------------------------------------------------------------
ESTRUCTURA DEL PROYECTO
------------------------------------------------------------

ZERNYX-Password-Generator/
|
|-- ZernyxPasswordGenerator.java
|-- compilar.bat
|-- ejecutar.bat
|-- limpiar.bat
|-- README.txt

------------------------------------------------------------
REQUISITOS
------------------------------------------------------------

Para compilar y ejecutar el proyecto se necesita:

- Java JDK instalado
- Variable PATH configurada correctamente

Se recomienda usar Java 8 o superior.

Para verificar si Java esta instalado, abrir CMD y ejecutar:

java -version

Para verificar si el compilador esta disponible:

javac -version

Si javac no aparece, significa que esta instalado solo Java Runtime
o que el JDK no esta agregado al PATH.

------------------------------------------------------------
COMO COMPILAR
------------------------------------------------------------

Opcion recomendada:

1. Abrir la carpeta del proyecto.
2. Ejecutar el archivo:

compilar.bat

Esto va a generar el archivo:

ZernyxPasswordGenerator.class

------------------------------------------------------------
COMO EJECUTAR
------------------------------------------------------------

Despues de compilar, ejecutar:

ejecutar.bat

Tambien se puede ejecutar manualmente desde CMD con:

java ZernyxPasswordGenerator

------------------------------------------------------------
COMO LIMPIAR LA COMPILACION
------------------------------------------------------------

Para borrar los archivos .class generados por Java, ejecutar:

limpiar.bat

------------------------------------------------------------
USO DEL PROGRAMA
------------------------------------------------------------

1. Abrir la aplicacion.
2. Seleccionar la longitud deseada.
3. Marcar las opciones:
   - Mayusculas
   - Minusculas
   - Numeros
   - Simbolos
4. Presionar "Generar contraseña".
5. Presionar "Copiar" para copiar la contraseña al portapapeles.

------------------------------------------------------------
NOTAS DE SEGURIDAD
------------------------------------------------------------

- La aplicacion genera contraseñas localmente.
- No guarda contraseñas.
- No crea historial.
- No envia datos a internet.
- Utiliza SecureRandom, una clase recomendada para generar valores
  aleatorios con mejor nivel de seguridad que Random.

------------------------------------------------------------
POSIBLES MEJORAS FUTURAS
------------------------------------------------------------

- Agregar modo oscuro.
- Agregar boton para mostrar/ocultar contraseña.
- Agregar exportacion a TXT.
- Agregar generador de PIN.
- Agregar generador de frases seguras.
- Agregar instalador para Windows.
- Agregar icono personalizado.
- Generar archivo .jar ejecutable.

------------------------------------------------------------
LICENCIA
------------------------------------------------------------

Proyecto de uso libre para fines personales, educativos o internos.

------------------------------------------------------------
CREDITOS
------------------------------------------------------------

Desarrollo realizado por Matias Frutos · ZERNYX
============================================================
# Guía de Instalación y Ejecución del Proyecto

**Realizado por:** Pablo Jaén y Joaquín Chica (1º DAM)

---

Este documento explica de manera detallada y paso a paso cómo preparar el ordenador y ejecutar la aplicación, partiendo desde cero y sin asumir conocimientos previos de informática.

## 1. Requisitos previos: ¿Qué necesitas instalar?

El programa está desarrollado en Java (empaquetado en un archivo `.jar`). Para que Windows sea capaz de entender y ejecutar este archivo, es imprescindible tener instalado un entorno de ejecución de Java.

* **Software necesario:** Java Runtime Environment (JRE) o Java Development Kit (JDK) en su versión 17 o superior.
* **Sistema Operativo:** Windows 10 o Windows 11.

### Paso 1.1: Comprobar si ya tienes Java instalado

Antes de descargar nada, verifica si tu ordenador ya cuenta con Java:

1. Pulsa la tecla **Windows** en tu teclado (la que tiene el icono de la ventana, abajo a la izquierda).
2. Escribe `cmd` y pulsa **Enter**. Se abrirá una ventana negra llamada *Símbolo del sistema*.
3. Escribe exactamente el siguiente comando y pulsa **Enter**:

```cmd
java -version
```
<img width="623" height="148" alt="java version" src="https://github.com/user-attachments/assets/f5af5340-b6b4-4db5-a89e-0654b9611f76" />


* **Si te aparece un mensaje con un número de versión** (como en la imagen superior): Ya tienes Java instalado. Puedes saltar directamente al **Paso 2**.
* **Si te aparece un error** como *"java no se reconoce como un comando interno o externo"*: No tienes Java instalado. Sigue el siguiente punto.

### Paso 1.2: Descargar e instalar Java

1. Abre tu navegador de internet (Chrome, Edge, etc.) y busca JRE JAVA o entra en este enlace: https://www.java.com/es/download/manual.jsp
2. Una vez aquí, estarás en una pantalla así y deberás pinchar en el que señalo:

<img width="1907" height="946" alt="jre java readme" src="https://github.com/user-attachments/assets/ebf1f622-aa39-4919-842e-9ca45fb0466e" />

3. Una vez descargado, ve a tu carpeta de **Descargas** y haz doble clic sobre el archivo.
4. Sigue el asistente de instalación pulsando **Siguiente (Next)** en todas las pantallas hasta que aparezca **Instalar (Install)** y finalmente **Finalizar (Finish)**. No hace falta cambiar ninguna opción por defecto.

---

## 2. Preparación de los archivos del proyecto

Para que el programa funcione correctamente, los archivos deben estar organizados de una forma concreta y descomprimidos.

1. Descarga el proyecto desde este repositorio haciendo clic en el botón verde **Code** (arriba a la derecha) y luego en **Download ZIP**.
2. Ve a tu carpeta de **Descargas**, busca el archivo `.zip` que acabas de bajar y haz **clic derecho** sobre él.
3. Selecciona la opción **Extraer todo...** y pulsa **Extraer**. Se creará una carpeta normal (sin cremallera).

<img width="662" height="371" alt="extraerZIP" src="https://github.com/user-attachments/assets/dcdde719-4cb6-4ab5-96f9-70b878841fa8" />


4. Abre esa nueva carpeta. Dentro encontrarás, como mínimo, estos dos archivos fundamentales:
   * `programa.jar` (Es el programa en sí, suele tener el icono de una taza de café).
   * `ejecutar.bat` (Es el lanzador que hemos creado para abrir el programa automáticamente, tiene el icono de unos engranajes).

> **¡MUY IMPORTANTE!** Ambos archivos (`.jar` y `.bat`) **deben estar siempre juntos dentro de la misma carpeta**. Si mueves uno al escritorio y dejas el otro en descargas, el programa no arrancará.

---

## 3. Cómo ejecutar la aplicación

Una vez instalado Java y extraída la carpeta, iniciar el programa es muy sencillo:

1. Entra en la carpeta donde están los archivos descomprimidos.
2. Localiza el archivo acabado en **`.bat`** (si no ves las extensiones, es el archivo de tipo *Archivo por lotes de Windows* con icono de engranajes).
3. Haz **doble clic izquierdo** sobre él.

### ¿Qué ocurrirá al hacer doble clic?

1. Se abrirá una ventana negra de consola. **No la cierres**, es el motor que mantiene el programa encendido.
2. En unos segundos, aparecerá la interfaz de nuestra aplicación (o empezará a funcionar directamente en esa misma ventana si es una aplicación de consola).

---

## 4. Solución de problemas frecuentes (Errores comunes)

Si algo falla al intentar abrir el programa, revisa los siguientes casos:

### Caso A: Windows muestra una pantalla azul diciendo *"Windows protegió su PC"*

Esto ocurre porque Windows bloquea por precaución los archivos `.bat` descargados de internet que no tienen firma digital comercial.

* **Solución:** Haz clic en el texto subrayado que dice **Más información** y luego pulsa el botón **Ejecutar de todas formas**.

### Caso B: La ventana negra se abre y se cierra en menos de un segundo

Esto suele pasar por dos motivos:

1. **No reiniciaste tras instalar Java:** Cierra todas las ventanas, reinicia el ordenador e inténtalo de nuevo.
2. **Archivos separados o mal nombrados:** Asegúrate de que el archivo `.jar` está en la misma carpeta que el `.bat` y que no le has cambiado el nombre a ninguno de los dos.

### Caso C: Al hacer doble clic en el `.bat` se abre el Bloc de Notas en lugar de ejecutarse

Esto significa que el archivo se ha guardado con una extensión oculta errónea (por ejemplo, `ejecutar.bat.txt`).

* **Solución:** En la ventana de la carpeta, ve al menú superior **Ver > Mostrar > Extensiones de nombre de archivo**. Borra el `.txt` del final del nombre y acepta el aviso de Windows.

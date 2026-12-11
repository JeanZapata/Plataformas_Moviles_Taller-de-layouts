# Taller Práctico: Layouts en Android Studio

**Universidad:** Universidad Técnica Particular de Loja (UTPL)  
**Carrera:** Ingeniería en Ciencias de la Computación  
**Asignatura:** Desarrollo de Aplicaciones Móviles  
**Estudiante:** Jean Zapata  
**Entorno de desarrollo:** Android Studio  
**Lenguajes:** XML y Kotlin

---

## 1. Objetivo

Investigar y aplicar los principales tipos de layouts de Android Studio: LinearLayout, RelativeLayout, ConstraintLayout, FrameLayout y GridLayout, mediante la implementación de cinco interfaces gráficas integradas en una aplicación Android.

El propósito es comprender cómo organizar, posicionar y distribuir los elementos visuales en diferentes pantallas.

## 2. Desarrollo de los ejercicios

### Ejercicio 1: LinearLayout — Tarjeta de perfil

Se desarrolló una pantalla de perfil que contiene una imagen de usuario, nombre, carrera universitaria, biografía y tres botones: Seguir, Mensaje y Compartir.

Se utilizaron LinearLayout verticales y horizontales para organizar los elementos.

**Propiedades utilizadas:**
- `android:orientation`: establece la dirección de los elementos.
- `android:gravity`: permite alinear el contenido.
- `android:layout_weight`: distribuye proporcionalmente el espacio entre los botones.
- `android:maxLines`: limita la cantidad de líneas de la biografía.

**Análisis:** al asignar pesos iguales, los botones comparten proporcionalmente el espacio disponible. Al establecer pesos 1–2–1, el botón Mensaje ocupa aproximadamente el doble del espacio ponderado que Seguir y Compartir.

**Evidencia:**

<img width="694" height="1536" alt="image" src="https://github.com/user-attachments/assets/38e073ca-f793-4568-8213-fe2b0226ea2d" />


### Ejercicio 2: RelativeLayout — Tarjeta de noticia

Se implementó una tarjeta informativa sobre avances en Inteligencia Artificial en la UTPL, incorporando una imagen, título, fecha, autor y botón Leer más.

RelativeLayout permite colocar elementos tomando como referencia la posición de otros componentes.

**Propiedades utilizadas:**
- `android:layout_toEndOf`: coloca un elemento a la derecha de otro.
- `android:layout_below`: coloca un elemento debajo de otro.
- `android:layout_alignBottom`: alinea el borde inferior de dos elementos.
- `android:id`: identifica los componentes para establecer relaciones.

**Análisis:** si eliminamos el identificador de la imagen, las vistas que dependen de esa referencia dejan de tener una relación válida para su posicionamiento, lo que puede provocar errores de distribución.

Durante las pruebas se observó que el botón Leer más puede superponerse parcialmente con el texto del autor, por lo que es necesario ajustar los espacios disponibles.

**Evidencia:**

<img width="694" height="1536" alt="image" src="https://github.com/user-attachments/assets/8b5409d7-ac30-4e24-addc-0bfc519f4316" />

### Ejercicio 3: ConstraintLayout — Inicio de sesión

Se desarrolló una interfaz de inicio de sesión con los siguientes componentes:

- Campo de correo electrónico.
- Campo de contraseña.
- Casilla Recordarme.
- Botones Ingresar y Cancelar.
- Texto de registro de usuario.

Se empleó ConstraintLayout para establecer restricciones entre los componentes y una Guideline vertical al 50 % para distribuir los botones.

**Análisis:** ConstraintLayout permite organizar elementos mediante restricciones horizontales y verticales, evitando el uso excesivo de contenedores anidados. Al eliminar una restricción, un elemento puede perder su posición esperada.

**Evidencia:**

<img width="694" height="1536" alt="image" src="https://github.com/user-attachments/assets/20571f40-a6f5-4949-b3ce-d1e678e06041" />

### Ejercicio 4: FrameLayout — Notificaciones y banner

Se desarrollaron dos ejemplos utilizando FrameLayout.

**Ejemplo 1: Notificación**

Se colocó un icono de mensaje y se superpuso una insignia roja con el número 3 en su esquina inferior derecha.

**Ejemplo 2: Banner publicitario**

Se implementó un banner con un fondo de color degradado y un mensaje académico centrado.

**Análisis:** FrameLayout permite superponer componentes en diferentes capas. El orden en que se declaran las vistas en XML influye en qué elementos aparecen al frente. Generalmente, las últimas vistas dibujadas quedan por encima de las anteriores.

**Evidencia:**

<img width="694" height="1536" alt="image" src="https://github.com/user-attachments/assets/81ac6f32-6fb4-4ff8-bad5-f10dfa240f38" />

### Ejercicio 5: GridLayout — Calculadora básica

Se implementó una calculadora con una interfaz organizada mediante GridLayout.

La aplicación contiene botones numéricos del 0 al 9, operaciones aritméticas, un botón C para limpiar y un botón igual para obtener resultados.

**Propiedades utilizadas:**
- `android:columnCount`: establece cuatro columnas.
- `android:layout_columnWeight`: distribuye el espacio horizontal.
- `android:layout_columnSpan`: permite que un botón ocupe varias columnas.
- `android:textSize`: define el tamaño del texto del resultado.

**Análisis:** GridLayout permite organizar los botones por filas y columnas. Los botones 0 e igual ocupan dos columnas y la pantalla superior presenta el resultado de las operaciones.

La interfaz fue ejecutada en el dispositivo, mostrando el valor 16 como evidencia de una operación realizada.

**Evidencia:**

<img width="694" height="1536" alt="image" src="https://github.com/user-attachments/assets/500d0581-a7bf-4f5f-a0f7-c8a8c15609b2" />

---

## 3. Preguntas de verificación

### 1. ¿Qué ventaja ofrece ConstraintLayout frente a anidar varios LinearLayout?

ConstraintLayout permite posicionar los componentes mediante restricciones dentro de una estructura más plana, reduciendo la necesidad de utilizar múltiples contenedores anidados. Esto facilita la organización de interfaces complejas y puede mejorar su rendimiento.

### 2. ¿Para qué sirve usar 0dp junto con layout_weight?

Permite distribuir proporcionalmente el espacio disponible entre los elementos de un LinearLayout.

Por ejemplo, cuando tres botones tienen pesos 1–2–1, el segundo botón recibe el doble de espacio ponderado que cada uno de los otros dos.

### 3. ¿Cuál es la diferencia entre gravity y layout_gravity?

`gravity` permite alinear el contenido dentro de un componente o contenedor.

`layout_gravity` permite indicar cómo debe posicionarse un componente dentro de su contenedor padre, cuando este admite esa propiedad.

### 4. ¿Por qué se recomienda usar dp para medidas y sp para texto?

Se recomienda utilizar `dp` para dimensiones y espacios porque es una unidad independiente de la densidad de pantalla.

En cambio, `sp` se utiliza para tamaños de texto porque también considera las preferencias de escala de fuente del usuario, mejorando la accesibilidad.

### 5. ¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?

Anidar demasiados layouts aumenta la complejidad de la interfaz y puede afectar el rendimiento durante los procesos de medición y dibujo.

Se puede evitar eliminando contenedores innecesarios y utilizando ConstraintLayout cuando resulte conveniente.

---

## 4. Conclusiones

1. Se implementaron cinco interfaces Android utilizando diferentes tipos de layouts, lo que permitió comprender sus principales características y aplicaciones.

2. Se comprobó que LinearLayout organiza componentes en filas o columnas, RelativeLayout establece relaciones de posición, ConstraintLayout utiliza restricciones, FrameLayout permite superponer elementos y GridLayout organiza componentes en cuadrículas.

3. El desarrollo permitió fortalecer los conocimientos sobre diseño de interfaces, distribución de espacios, alineación de componentes y adaptación a distintas pantallas.

4. La integración de los cinco ejercicios dentro de una misma aplicación facilitó su ejecución y navegación mediante un menú principal.

## 5. Recomendaciones

1. Seleccionar el tipo de layout según las necesidades de organización de cada pantalla.

2. Evitar anidar demasiados contenedores para mantener interfaces más claras y fáciles de mantener.

3. Probar las aplicaciones en diferentes tamaños y orientaciones de pantalla para identificar posibles problemas visuales.

4. Utilizar recursos de cadenas para los textos y mantener una estructura organizada en los archivos XML.

5. Verificar que los elementos no se superpongan y que los botones sean completamente visibles antes de entregar el proyecto.


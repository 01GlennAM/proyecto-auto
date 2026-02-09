# Proyecto Auto 

## 1. Que es una clase

Una son como los planos que define cómo será un objeto. En este proyecto, la clase `Auto` define las características y comportamientos que puede tener un automóvil.

Ejemplo en el proyecto:
La clase `Auto` define atributos como `marca`, `modelo`, `color` y `nivelCombustible`, y métodos como `encender()`, `acelerar()` y `frenar()`.

---

### Objeto

Si la clase son los planos de un carro el objeto es el carro terminado, Es decir, es un elemento real creado a partir de los planos.

Ejemplo:
En la clase `Main`, se crean objetos como `auto1` y `auto2`, los cuales representan autos diferentes aunque pertenezcan a la misma clase `Auto`.

---

### Atributo

Un atributo es una característica del objeto.

Ejemplos de atributos en la clase `Auto`:

* marca
* modelo etc...


Cada objeto puede tener valores distintos para estos atributos.

---

###  Método

Es una acción o comportamiento que puede realizar un objeto.

en este caso serian:

* encender() → indica que el auto está encendido
* acelerar() → muestra que el auto acelera


Cada objeto puede ejecutar estos métodos de forma independiente.

---

## 2. Guía de Uso (Maven)

Para compilar el proyecto desde la terminal, se debe ejecutar el siguiente comando en la raíz del proyecto (donde se encuentra el archivo `pom.xml`):

--terminal
mvn clean compile


Para ejecutar el proyecto, se utiliza el comando:

--terminal 
mvn exec:java -Dexec.mainClass="com.actividad.Main"


Este comando ejecuta la clase principal del proyecto.

---

## 3. Reflexión sobre el uso de `private`

En esta práctica no se utiliza el modificador de acceso `private` porque el objetivo principal es comprender los conceptos básicos de la Programación Orientada a Objetos, como clases, objetos, atributos y métodos.

Al mantener los atributos como públicos, se facilita la comprensión de cómo se asignan valores a los objetos.

En futuras implementaciones, el uso de `private` será necesario para proteger los datos del objeto, aplicar el principio de encapsulación y controlar el acceso a los atributos mediante métodos como *getters* y *setters*, lo cual mejora la seguridad y el mantenimiento del código.

---

**Autor:** Glenn Alvarez

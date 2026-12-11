### EJERCICIO 1

* **Describa el modelo computacional de la programación orientada a objetos.**  
El modelo computacional de la programación orientada a objetos describe qué sucede en la computadora al ejecutar POO. Consiste en un mundo de objetos comunicándose entre sí mediante mensajes.
* **Defina los conceptos de objeto, clase, comando y consulta.**  
**Objeto:**  
Desde el punto de vista del problema, es una entidad física o conceptual con atributos y comportamiento, este último determinado por los servicios que brinda y las responsabilidades.  
Desde el punto de vista de Software/ejecución, representa a un objeto del problema. Tiene identidad y estado interno, se comunica con otros objetos en memoria mediante mensajes y respuestas (ejecución de servicios).
**Clase:**  
Los objetos son instancias de ella.  
Desde el punto de vista del diseño, es un patrón que establece atributos y comportamientos comunes de un conjunto de objetos.  
Desde el punto de vista de la implementación, es un módulo de software que puede construirse, verificarse y depurarse independientemente de los demás.  
**Comando:** Método que modifica el valor de uno o más atributos del objeto que recibió el mensaje.  
**Consulta:** Método que no modifica el valor de ningún atributo del objeto que recibió el mensaje. Suelen retornar un valor.


* **Explique qué es un constructor, cómo se define y usa en Java y para qué sirve.**  
Un constructor es un servicio que se invoca para crear un objeto e inicializar atributos de instancia.  
Debe definirse con el mismo nombre que la clase que lo contiene y ser público. Puede haber varios constructores mientras todos tengan distinta cantidad o tipo de parámetros.  
En Java se define como: `public NombreDeLaClase(tipo parámetro1, tipo parámetro2, ... etc.)`

* **Explique por qué la programación orientada a objetos favorece la productividad del software.**  
La programación orientada a objetos favorece la productividad del software ya que nos brinda herramientas que podemos utilizar a nuestro favor durante todo el proceso de desarrollo.   
Un lenguaje orientado a objetos permite retener durante la implementación la organización de las clases modeladas durante el desarrollo de requerimientos y la etapa de diseño. Además, cada clase se implementa como un módulo de software que resuelve un subproblema y que puede construirse, verificarse y depurarse con cierta independencia de los demás, para luego integrarse y resolver el problema global. Estos beneficios sobre la productividad quedan mejor ilustrados si se consideran en el contexto de un proyecto de mayor envergadura o en aplicaciones de gran escala.


* **¿Qué es la programación basada en eventos?**  
La programación basada en eventos es un paradigma de desarrollo donde la estructura y ejecución del programa dependen de sucesos o "eventos" externos, como acciones del usuario o mensajes del sistema. El propio usuario es el que dirije el flujo del programa.
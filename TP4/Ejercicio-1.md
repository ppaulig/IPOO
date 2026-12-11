- Definí el concepto de encapsulamiento y describí los recursos que brinda Java para encapsular.
El encapsulamiento es un mecanismo que permite agrupar en una clase los atributos y el comportamiento que caracterizan a sus instancias, ocultando la representación interna de los datos y los detalles de los algoritmos.
Java brinda recursos para encapsulamiento como la definición de clases, y los modificadores de acceso que permiten ocultar la visibilidad de los atributos y métodos.

- ¿Cuáles son las ventajas del encapsulamiento? ¿Cuál sería el problema si no encapsulamos los atributos de instancia de una clase?
Las ventajas del encapsulamiento es que permite utilizar cada componente como una "caja negra", es decir, sabiendo qué hace sin saber cómo lo hace.
Reduce dependencias entre componentes y cada uno es más fácil de entender, probar y modificar.
Si no encapsuláramos los atributos estos no estarían escondidos, por lo tanto las clases clientes acceden directamente al estado interno. El cambio en la representación de los datos deja de ser transparente y modifica el código de las clases asociadas.

- Definí el concepto de Tipo de Dato Abstracto.
Se define cuando una clase establece atributos y servicios ocultando la representación interna de sus datos. Favorece la reusabilidad y reduce el impacto de los cambios.
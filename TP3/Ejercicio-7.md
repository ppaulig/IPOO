- a. Una clase A está asociada a la clase B si tiene uno o más atributos de la clase B.
Verdadero.

- b. Si una clase A está asociada a una clase B, el ambiente de referenciamiento de un método definido en la clase A incluye a todos los atributos y servicios definidos en B.
Falso. El ambiente de referenciamiento de un método en A no incluye los atributos privados de B, ni tampoco sus métodos privados.

- c. Si una clase A está asociada a una clase B y A incluye un método p, la clase B no puede definir un método p con el mismo número y tipo de parámetros que el método p definido en A.
Falso. La asociación entre dos clases no impone restricciones sobre los nombres ni firmas de los métodos. Son clases independientes, por lo que B puede definir un método p sin ningún tipo de conflicto.

- d. Existe una relación de dependencia entre las clases A y B, si A declara una variable local, un parámetro o retorna un resultado de clase B. 
Verdadero.
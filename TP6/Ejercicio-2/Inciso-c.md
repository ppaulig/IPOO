**Analice el siguiente segmento de código definido en una clase cliente:**  
PolizaEscolar p4;  
Poliza p5;  
p4 = new PolizaEscolar(114, 100, 120, 1000, 1500);  
p5 = new PolizaEscolar(115, 100, 120, 1000, 1500);  
System.out.println(p4.obtenerNroPoliza()+" "+p4.obtenerCostoPoliza(2));  
System.out.println(p5.obtenerNroPoliza()+" "+p5.obtenerCostoPoliza(2));  

**SALIDA:**  
114 6220  
115 error de compilacion  
El tipo estatico de p5 es Poliza y esa clase no tiene un metodo obtenerCostoPoliza que acepte un parametro de tipo int, entonces no compila.   
La manera correcta es: ((PolizaEscolar) p5).obtenerCostoPoliza(2).
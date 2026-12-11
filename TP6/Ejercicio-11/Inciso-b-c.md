**Muestre la salida del siguiente segmento de código de la clase tester:**  
Sensor s1 = new Sensor(1, 2);  
Sensor s2 = new SensorAlfa(1, 2, 3, 4);  
SensorAlfa s3 = new SensorAlfa(1, 2, 3, 4);  
System.out.println(s1.equals(s2));  
System.out.println(s1.equals(s3));  
System.out.println(s2.equals(s1));  
System.out.println(s2.equals(s3));  
System.out.println(s3.equals(s1));  
System.out.println(s3.equals(s2));  

  
**SALIDA:**  
true  
true  
true  
true  
true  
true 


**Analizando la salida del tester, ¿qué condiciones deben verificarse para que dos sensores sean equivalentes, de acuerdo a este diseño e implementación?**
Deben tener los mismos valores en los atributos p1 y  p2.






**Identifique los errores que provoca el siguiente segmento de la clase tester y muestre la salida de las instrucciones que no provocan error:**   
Dispositivo s1 = new Dispositivo(1, 2);  
Dispositivo s2 = new DispositivoFull(1, 2, 3, 2);  
DispositivoFull s3 = new DispositivoFull(1, 2, 3, 4);  
DispositivoFull s4 = new DispositivoFull(1, 2, 3, 1);  
System.out.println(s1.equals(s2));  
System.out.println(s1.equals(s3));  
System.out.println(s2.equals(s1));  
System.out.println(s2.equals(s3));  
System.out.println(s3.equals(s1));  
System.out.println(s3.equals(s2));  
System.out.println(s3.equals(s4));  


**ERRORES EN EJECUCION:**  
System.out.println(s2.equals(s1));  
System.out.println(s3.equals(s1));    


**SALIDA:**  
true  
true  
false  
false  
false  

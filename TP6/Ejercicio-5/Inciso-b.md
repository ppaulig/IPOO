**Muestre la salida del siguiente segmento de instrucciones:**  
Rubrica r1, r2, r3, r4;  
RubricaAdministrador r5;  
r1 = new Rubrica(101, 10, 30, 20));  
System.out.println(r1.toString();  
System.out.println(r1.total()+" "+r1.promedio()+" "+r1.productividad());  
r2 = new RubricaProgramador(102, 10, 30, 20, 32000);  
System.out.println(r2.toString();  
System.out.println(r2.total()+" "+r2.promedio()+" "+r2.productividad());  
r3 = new RubricaLider(103, 10, 30, 20, 100, 100);  
System.out.println(r3.toString();  
System.out.println(r3.total()+" "+r3.promedio()+" "+r3.productividad());  
r4 = new RubricaAdministrador(104, 10, 30, 20, 100, 100, 50);  
System.out.println(r4.toString();  
System.out.println(r4.total()+" "+r4.promedio()+" "+r4.productividad());  
r5 = new = new RubricaAdministrador(105, 10, 30, 20, 100, 100, 52);  
System.out.println(r5.toString();  
System.out.println(r5.total()+" "+r5.promedio()+" "+r5.productividad());  

**SALIDA:**    
Legajo: 101, Comunicacion: 10, Autonomia: 30, Responsabilidad: 20  
60 20.0 210  
Legajo: 102, Comunicacion: 10, Autonomia: 30, Responsabilidad: 20, Lineas de codigo: 32000  
60 20.0 208.2   
Legajo: 103, Comunicacion: 10, Autonomia: 30, Responsabilidad: 20, Gestion conflictos: 100, Gestion cambios: 100  
260 52 210  
Legajo: 104, Comunicacion: 10, Autonomia: 30, Responsabilidad: 20, Gestion conflictos: 100, Gestion cambios: 100, Proyectos: 50   
260 52 708  
Legajo: 105, Comunicacion: 10, Autonomia: 30, Responsabilidad: 20, Gestion conflictos: 100, Gestion cambios: 100, Proyectos: 52  
260 52 728    





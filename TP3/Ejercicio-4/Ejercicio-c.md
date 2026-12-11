Muestre la salida de las siguientes instrucciones luego de haberse ejecutado el segmento de código
del inciso anterior.


- System.out.println(c1 == c2+" "+ c1 == c3+" "+ c1 == c4);
False True False  

- System.out.println( c1.equals(c2) +" "+ c1.equals(c3) +" "+ c1.equals(c4));
True True True

- System.out.println( b2 == b3+" "+ b2 == b4+" "+ b2 == b5+" "+ b2 == b6+" "+ b2 == b7);
True True True False False

- System.out.println(b2.equals(b1));
False

- System.out.println(b2.equals(b3));
True

- System.out.println(b2.equals(b4));
True

- System.out.println(b2.equals(b5));
True

- System.out.println(b2.equals(b6));
False

- System.out.println(b2.equals(b7));
False

- System.out.println(b2.obtenerGrosor() == b1.obtenerGrosor() & b2.obtenerColor() == b1.obtenerColor());
False

- System.out.println(b2.obtenerGrosor() == b3.obtenerGrosor() & b2.obtenerColor() == b3.obtenerColor());
False

- System.out.println(b2.obtenerGrosor() == b1.obtenerGrosor() & b2.obtenerColor().equals(b1.obtenerColor()));
True

- System.out.println(b2.obtenerGrosor() == b4.obtenerGrosor() & b2.obtenerColor().equals(b4.obtenerColor()));
True

- System.out.println(b2.obtenerGrosor() == b6.obtenerGrosor() & b2.obtenerColor().equals(b6.obtenerColor()));
True

- System.out.println(b2.obtenerGrosor() == b7.obtenerGrosor() & 2.obtenerColor().equals(b7.obtenerColor()));
True
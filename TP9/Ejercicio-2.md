**JButton botonRojo = new JButton("Rojo");**  
Crea una instancia de la clase JButton y asigna su referencia a la variable botonRojo que es el objeto fuente de evento.
**OyenteBotonR ponerRojo = new OyenteBotonR();**  
Crea una instancia de la clase OyenteBotonR, la cual implementa el ActionListener y define qué hacer en actionPerformed y la referencia con la variable ponerRojo que sera el objeto oyente.  
**botonRojo.addActionListener(ponerRojo);**  
Registra el objeto oyente ponerRojo en el objeto fuente botonRojo. Así, cuando el usuario interactúe con botonRojo y se dispare el evento de acción (ActionEvent), se invocará el método actionPerformed del oyente registrado.

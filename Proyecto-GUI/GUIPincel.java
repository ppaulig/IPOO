import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/*
JFrame: clase de Java (de la librería Swing) que representa una ventana de escritorio, 
contiene toda la interfaz del programa.
*/


public class GUIPincel extends JFrame{
    /* GUIPincel se convierte en un tipo de ventana y hereda todos los 
    métodos y comportamientos de JFrame.*/
    
    //Atributos de la aplicación. Conexion con el backend/logica.
    private MatrizColor matriz;
    private ColorRGB nuevoColor;
    
    //Objetos Gráficos
    //BOTONES
    /* JButton: botón clickeable que dispara una acción cuando el usuario 
    lo aprieta. Se usa en "Confirmar color" y para en casilla de la grilla*/
    private JButton boton;   
    private JButton [][] botonMatriz;
    private JCheckBox  consultar;
    /* JCheckBox: casilla de verificación (se marca o desmarca). "Ver RGB" */
    
    //ETIQUETAS
    /* JLabel: etiqueta de texto (o imagen) solo informativa, no editable por 
    el usuario. "Rojo:", "Verde:" y "Azul:" */
    private JLabel etiquetaRojo;
    private JLabel etiquetaVerde;
    private JLabel etiquetaAzul; 
    
    //CAMPOS DE TEXTO
    /* JTextField: caja de texto de una sola línea donde el usuario puede escribir.
    Ingresa los valores de rojo, verde y azul (arrancan en "0"). */
    private JTextField rojo;
    private JTextField verde;
    private JTextField azul;
    
    //PANELES
    /* JPanel: contenedor invisible para agrupar componentes y organizar 
    cómo se acomodan en pantalla. */
    private JPanel panelMenu;
    private JPanel panelMatriz;   
    private JPanel panelContainerControlColor;
    private JPanel panelContainerBoton;
    private JPanel panelColores;
    private JPanel panelControlColor;
    
    public GUIPincel(MatrizColor c){
        super("Pincel de IPOO"); // Constructor JFrame con el título de la ventana.
        
        matriz=c;
        nuevoColor= new ColorRGB(0,0,0); // Negro.

        setSize(700, 600); // Ajusta el tamanio de la ventana.
        
        getContentPane().setLayout(new BorderLayout()); 
        /* Obtiene el panel principal de la ventana y le ordena organizar lo que se agregue en regiones */ 
        
        inicializarPanelMenu();
        inicializarPanelMatriz();

        //Agrego cada panel al panel de contenido
        getContentPane().add(panelMatriz, BorderLayout.NORTH);
        getContentPane().add(panelMenu, BorderLayout.SOUTH);
        
        setVisible(true); // Muestra la ventana en pantalla.
        setResizable(false); // Fija el tamanio de la ventana impidiendo que el usuario la ajuste.
        setDefaultCloseOperation(EXIT_ON_CLOSE); // Termina por completo la ejecución del programa al cerrar la ventana.
    }

    
    private void inicializarPanelMatriz(){
        //Creo el panel, y ajusto el espacio para la grilla
        panelMatriz= new JPanel(); // Crea el panel
        panelMatriz.setPreferredSize(new Dimension(0,300)); // Fija una altura de 300 píxeles y el 0 de ancho se acomoda al espacio disponible.
        panelMatriz.setLayout(new GridLayout(matriz.cantFilas(),matriz.cantColumnas())); // Organiza los componentes en una tabla con la cantidad de filas y columnas.
        panelMatriz.setBorder(BorderFactory.createEmptyBorder(80,15,15,15)); // Agrega un margen vacío para separar la matriz de los bordes del panel.
        //Creo la grilla
        botonMatriz= new JButton[matriz.cantFilas()][matriz.cantColumnas()];
        for(int f=0;f<botonMatriz.length;f++)
            for(int c=0;c<botonMatriz[0].length;c++){
                //Creo los botones y los asigno a cada boton
                botonMatriz[f][c]= new JButton();
                botonMatriz[f][c].setBackground(Color.WHITE);
                //Creo los oyentes y los registro
                OyenteMatriz om=new OyenteMatriz();
                botonMatriz[f][c].addActionListener(om);
                botonMatriz[f][c].setActionCommand(f + "-" + c);
                //Agrego la grilla al panel
                panelMatriz.add(botonMatriz[f][c]);
            }
    }
    
    private void inicializarPanelMenu(){
        panelMenu = new JPanel();
        panelMenu.setLayout(new BorderLayout());

        // WEST: etiquetas y campos RGB inicializados en "0"
        panelColores = new JPanel();
        panelColores.setLayout(new GridLayout(3, 2, 5, 5)); // Divide 3 filas y 2 columnas. En la izquierda va JLabel y a la derecha JTextField.

        etiquetaRojo = new JLabel("Rojo:");
        etiquetaVerde = new JLabel("Verde:");
        etiquetaAzul = new JLabel("Azul:");

        rojo = new JTextField("0", 5); // Valor inicial y longitud del campo.
        verde = new JTextField("0", 5);
        azul = new JTextField("0", 5);

        panelColores.add(etiquetaRojo);
        panelColores.add(rojo);
        panelColores.add(etiquetaVerde);
        panelColores.add(verde);
        panelColores.add(etiquetaAzul);
        panelColores.add(azul);

        // CENTER: contenedor y visor de color (arranca en negro)
        panelContainerControlColor = new JPanel();
        panelContainerControlColor.setLayout(new FlowLayout()); // Acomoda los componentes uno al lado del otro en fila y centrados.

        panelControlColor = new JPanel();
        panelControlColor.setLayout(new FlowLayout());
        panelControlColor.setPreferredSize(new Dimension(50, 50)); // Ajusta tamanio.
        panelControlColor.setBackground(Color.BLACK);

        panelContainerControlColor.add(panelControlColor);

        // SOUTH: botón Confirmar color y checkbox Ver RGB
        panelContainerBoton = new JPanel();
        panelContainerBoton.setLayout(new FlowLayout());

        boton = new JButton("Confirmar color");
        consultar = new JCheckBox("Ver RGB");

        panelContainerBoton.add(boton);
        panelContainerBoton.add(consultar);
        
        // Crear oyentes y registrarlos
        OyenteBotonPincel obp= new OyenteBotonPincel();
        boton.addActionListener(obp);
        OyenteBotonCheckBox obc= new OyenteBotonCheckBox();
        consultar.addActionListener(obc);

        // Ensamble final de panelMenu
        panelMenu.add(panelColores, BorderLayout.WEST);
        panelMenu.add(panelContainerControlColor, BorderLayout.CENTER);
        panelMenu.add(panelContainerBoton, BorderLayout.SOUTH);
    }
    
    
    private class OyenteMatriz implements ActionListener{
        public void actionPerformed(ActionEvent e){
            // Recuperar la fila-columna de la casilla seleccionada
            String actionComand = e.getActionCommand();
            String [] arregloIndice = actionComand.split("-");
            /// Parsear a entero
            int fila = Integer.parseInt(arregloIndice[0]);
            int columna = Integer.parseInt(arregloIndice[1]);
            // Cambiar el color en la logica
            matriz.establecerColor(fila, columna, nuevoColor);
            // Cambiar el color en la interfaz
            botonMatriz[fila][columna].setBackground(new Color(nuevoColor.obtenerRojo(), nuevoColor.obtenerVerde(), nuevoColor.obtenerAzul()));
        }
    }
    
    private class OyenteBotonPincel implements ActionListener{
        public void actionPerformed(ActionEvent e){
            try{
                // Parsear JTextField a entero
                int r= Integer.parseInt(rojo.getText().trim());
                int v= Integer.parseInt(verde.getText().trim());
                int a= Integer.parseInt(azul.getText().trim());
                //Creo un color nuevo
                ColorRGB color= new ColorRGB(0,0,0);
                // Si los valores son validos
                if(color.establecerRojo(r)&&color.establecerVerde(v)&&color.establecerAzul(a)){
                    // Le asigno el nuevo color a nuevoColor
                    nuevoColor= color;
                    panelControlColor.setBackground(new Color(r,v,a));
                }
                else{ // Si alguno no es válido muestro ventana de error
                    JOptionPane.showMessageDialog(GUIPincel.this,"Ingrese valores válidos","Error",JOptionPane.ERROR_MESSAGE);
                    // Reestablecer valores anteriores
                    rojo.setText(String.valueOf(nuevoColor.obtenerRojo()));
                    verde.setText(String.valueOf(nuevoColor.obtenerVerde()));
                    azul.setText(String.valueOf(nuevoColor.obtenerAzul()));
                }
            }
            // Muestra error al poner valores invalidos no numéricos(letras,vacíos,otros caracteres)
            catch(NumberFormatException textoNoNumerico){
                JOptionPane.showMessageDialog(GUIPincel.this,"Ingrese valore válidos","Error",JOptionPane.ERROR_MESSAGE);
                // Reestablecer valores anteriores
                rojo.setText(String.valueOf(nuevoColor.obtenerRojo()));
                verde.setText(String.valueOf(nuevoColor.obtenerVerde()));
                azul.setText(String.valueOf(nuevoColor.obtenerAzul()));
            }
        }
    }
    
    private class OyenteBotonCheckBox implements ActionListener{
        public void actionPerformed(ActionEvent e){
            if(consultar.isSelected())
                for(int f=0;f<matriz.cantFilas();f++)
                    for(int c=0;c<matriz.cantColumnas();c++){
                        botonMatriz[f][c].setEnabled(false);
                        botonMatriz[f][c].setText(matriz.obtenerColor(f,c).toString());
                    }
            else
                for(int f=0;f<matriz.cantFilas();f++)
                    for(int c=0;c<matriz.cantColumnas();c++){
                        botonMatriz[f][c].setEnabled(true);
                        botonMatriz[f][c].setText("");
                    }
        }
    }
}
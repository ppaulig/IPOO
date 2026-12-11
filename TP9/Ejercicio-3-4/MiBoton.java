import java.awt.Color;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.border.LineBorder;

class MiBoton extends JButton {
    public MiBoton(String nombre) {
        super(nombre);
        setPreferredSize(new Dimension(124, 50));
        setSize(150,50);
        setBorder(BorderFactory.createCompoundBorder(new LineBorder(Color.GREEN, 3, false), null));
    }
}
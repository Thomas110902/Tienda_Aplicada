package paneles;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;

public class panelBuscar {  

    private JPanel paneldelbuscador;

    public panelBuscar(){
        paneldelbuscador = new JPanel();
        paneldelbuscador.setPreferredSize(new Dimension(200, 800));
        paneldelbuscador.setBackground(Color.BLUE);

        // Layout en columna
        paneldelbuscador.setLayout(new BoxLayout(paneldelbuscador, BoxLayout.Y_AXIS));

        JLabel label = new JLabel("Buscar");
        label.setForeground(Color.BLACK); 
        paneldelbuscador.add(label);

        paneldelbuscador.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        // Campo de texto
        JTextField campoBusqueda = new JTextField(15);
        campoBusqueda.setMaximumSize(new Dimension(250, 20)); // ancho 150px, alto 30px
        paneldelbuscador.add(campoBusqueda);
    }

    public JPanel getJPanel(){
        return paneldelbuscador;
    }
}
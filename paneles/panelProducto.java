package paneles;

import modulos.Productos;
import javax.swing.*;
import java.awt.*;

public class panelProducto {

    private JPanel panelProducto;

    public panelProducto() {
        panelProducto = new JPanel();
        panelProducto.setLayout(new BorderLayout());
        panelProducto.setBackground(Color.WHITE);
        panelProducto.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titulo = new JLabel("Productos");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        panelProducto.add(titulo, BorderLayout.NORTH);

        JPanel contenedorProductos = new JPanel();
        contenedorProductos.setLayout(new GridLayout(2, 4, 10, 10));
        contenedorProductos.setBackground(Color.WHITE);

        for (int i = 1; i <= 8; i++) {
            Productos prod = new Productos(
                    "Producto " + i,
                    "$" + (10 * i)
            );
            contenedorProductos.add(prod);
        }

        panelProducto.add(contenedorProductos, BorderLayout.CENTER);
    }

    public JPanel getPanel() {
        return panelProducto;
    }
}

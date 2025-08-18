package modulos;

import javax.swing.*;
import java.awt.*;

public class Productos extends JPanel {

    public Productos(String descripcion, String precio) {
        this.setPreferredSize(new Dimension(250, 400));
        this.setLayout(new BorderLayout());
        this.setBackground(Color.LIGHT_GRAY);

        JLabel labelImg = new JLabel("Imagen");
        labelImg.setHorizontalAlignment(SwingConstants.CENTER);
        labelImg.setPreferredSize(new Dimension(250, 250));
        this.add(labelImg, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BorderLayout());
        infoPanel.setBackground(Color.WHITE);

        JLabel labelDesc = new JLabel(descripcion);
        labelDesc.setHorizontalAlignment(SwingConstants.CENTER);
        infoPanel.add(labelDesc, BorderLayout.CENTER);

        JLabel labelPrecio = new JLabel(precio);
        labelPrecio.setHorizontalAlignment(SwingConstants.CENTER);
        infoPanel.add(labelPrecio, BorderLayout.SOUTH);

        this.add(infoPanel, BorderLayout.SOUTH);
    }
}

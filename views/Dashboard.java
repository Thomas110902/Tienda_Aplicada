package views;

import java.awt.BorderLayout;
import javax.swing.JFrame;

import paneles.panelBuscar;
import paneles.panelProducto;

public class Dashboard extends JFrame {
    public Dashboard(){
        this.setTitle("Tienda");
        this.setSize(1200,800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        this.setLocationRelativeTo(null);
 
        //El banner del buscador
        panelBuscar banner = new panelBuscar();
        this.add(banner.getJPanel(), BorderLayout.WEST);

        panelProducto bannerprodu = new panelProducto();
        this.add(bannerprodu.getPanel(), BorderLayout.CENTER);
        
        this.setVisible(true);

    }
    
}
import java.awt.*;
import java.awt.event.*;

public class Exercise1 {

    public static void main(String[] args) {
        Frame f = new Frame();

        MenuBar mb = new MenuBar();

        Menu fm = new Menu("File");
        Menu cm = new Menu("Color");

        Menu osm = new Menu("Open");
        MenuItem java = new MenuItem("Java");
        MenuItem html = new MenuItem("HTML");
        MenuItem gif = new MenuItem("GIF");

        osm.add(java);
        osm.add(html);
        osm.add(gif);

        MenuItem close = new MenuItem("Close");
        MenuItem exit = new MenuItem("Exit");

        fm.add(osm);
        fm.add(close);
        fm.add(exit);

        mb.add(fm);
        mb.add(cm);

        f.setMenuBar(mb);

        java.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Open > Java menu item was clicked.");
                }
            }
        );

        html.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Open > HTML menu item was clicked.");
                }
            }
        );

        gif.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    System.out.println("Open > GIF menu item was clicked.");
                }
            }
        );

        close.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    System.out.println("File > Close menu item was clicked.");
                }
            }
        );

        exit.addActionListener(
            new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    System.exit(0);
                }
            }
        );

        f.setTitle("Menu Test");
        f.setSize(400, 300);
        f.setLayout(null);
        f.setVisible(true);

        f.addWindowListener(
            new WindowAdapter() {
                public void windowClosing(WindowEvent we) {
                    System.exit(0);
                }
            }
        );
    }
}

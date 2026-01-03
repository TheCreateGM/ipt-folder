import java.awt.*;
import java.awt.event.*;

public class Exercise2 {

    public static void main(String[] args) {
        Frame f = new Frame("Contoh Menu AWT");
        f.setSize(400, 300);
        f.setLayout(new FlowLayout());

        MenuBar mb = new MenuBar();

        Menu fm = new Menu("File");
        MenuItem newItem = new MenuItem("New");
        MenuItem openItem = new MenuItem("Open");
        MenuItem saveItem = new MenuItem("Save");
        MenuItem exitItem = new MenuItem("Exit");

        fm.add(newItem);
        fm.add(openItem);
        fm.add(saveItem);
        fm.addSeparator();
        fm.add(exitItem);

        Menu editMenu = new Menu("Edit");
        MenuItem cutItem = new MenuItem("Cut");
        MenuItem copyItem = new MenuItem("Copy");
        MenuItem pasteItem = new MenuItem("Paste");

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);

        Menu helpMenu = new Menu("Help");
        MenuItem aboutItem = new MenuItem("About");
        helpMenu.add(aboutItem);

        mb.add(fm);
        mb.add(editMenu);
        mb.add(helpMenu);

        f.setMenuBar(mb);

        ActionListener listener = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                if (command.equals("Exit")) {
                    System.exit(0);
                } else {
                    System.out.println(command + " clicked");
                }
            }
        };

        newItem.addActionListener(listener);
        openItem.addActionListener(listener);
        saveItem.addActionListener(listener);
        exitItem.addActionListener(listener);
        cutItem.addActionListener(listener);
        copyItem.addActionListener(listener);
        pasteItem.addActionListener(listener);
        aboutItem.addActionListener(listener);

        f.addWindowListener(
            new WindowAdapter() {
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            }
        );

        f.setVisible(true);
    }
}

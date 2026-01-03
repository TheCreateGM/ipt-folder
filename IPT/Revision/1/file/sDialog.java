import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class sDialog {
    public static void open(Frame parent, data db) {
        JDialog dlg = new JDialog(parent, "Search Orders", true);
        dlg.setSize(700, 420);
        dlg.setLocationRelativeTo(parent);
        dlg.setLayout(new BorderLayout(8, 8));

        // components
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Search by Order ID or Customer Name:"));
        JTextField tfSearch = new JTextField(25);
        JButton btnSearch = new JButton("Search");
        JButton btnClear = new JButton("Clear");
        top.add(tfSearch);
        top.add(btnSearch);
        top.add(btnClear);
        // layout
        dlg.add(top, BorderLayout.NORTH);

        // table
        DefaultTableModel model = new DefaultTableModel();
        JTable table = new JTable(model);

        // item
        String[] col = {
            "Order ID", "Customer", "Phone", "Product", "Quantity", "Unit Price", "Total", "Payment", "Delivery", "Created At"
        };
        for (String c : col) {
            model.addColumn(c);
        }

        dlg.add(table.getTableHeader(), BorderLayout.CENTER);

        // event handlers
        
    }
}

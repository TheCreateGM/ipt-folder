import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.GridBagLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class frame extends JFrame {
    // database
    private data db = new data();
    
    // components
    private JTextField tfOrderId;
    private JTextField tfCustomer;
    private JTextField tfPhone;
    private JTextArea taAddress;
    private JComboBox cbProduct;
    private JSpinner spQty;
    private JTextField tfUnit;
    private JLabel lblTotal;
    private JRadioButton rbCash, rbCard, rbOnline;
    private JCheckBox chkDelivery;
    private JButton btnSubmit, btnClear;

    // main frame
    public frame() {
        setTitle("Triple A Bundle House");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 560);
        setLocationRelativeTo(null);

        // ui setup
        initUI();
        db.initDb(this);
    }

    // initialize Ui
    private void initUI() {
        JMenuBar mnBar = new JMenuBar();

        // file menu
        JMenu mnFile = new JMenu("File");
        JMenuItem miNew = new JMenuItem("New");
        JMenuItem miExit = new JMenuItem("Exit");
        mnFile.add(miNew);
        mnFile.addSeparator();
        mnFile.add(miExit);

        // order menu
        JMenu mnOrder = new JMenu("Order");
        JMenuItem miSearch = new JMenuItem("Search");
        JMenuItem miView = new JMenuItem("View All Orders");
        mnOrder.add(miSearch);
        mnOrder.add(miView);

        // help menu
        JMenu mnHelp = new JMenu("Help");
        JMenuItem miAbout = new JMenuItem("About");
        mnHelp.add(miAbout);

        // add menu to bar
        mnBar.add(mnFile);
        mnBar.add(mnOrder);
        mnBar.add(mnHelp);
        setJMenuBar(mnBar);

        // main panel
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(new EmptyBorder(12, 12, 12, 12));
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(6, 6, 6, 6);

        // order id - row 0
        c.gridx = 0; c.gridy = 0;
        p.add(new JLabel("Order ID:"), c);
        c.gridx = 1;
        tfOrderId = new JTextField();
        p.add(tfOrderId, c);
        c.gridx = 3;
        p.add(new JLabel("Customer Name:"), c);
        c.gridx = 4;
        tfCustomer = new JTextField();
        p.add(tfCustomer, c);

        // phone + product - row 1
        // phone
        c.gridx = 0; c.gridy = 1;
        p.add(new JLabel("Phone:"), c);
        c.gridx = 1;
        tfPhone = new JTextField();
        p.add(tfPhone, c);
        // product
        c.gridx = 3;
        p.add(new JLabel("Product:"), c);
        c.gridx = 4;
        cbProduct = new JComboBox(new String[] {"Bundle A", "Bundle B", "Bundle C", "Custom"});
        p.add(cbProduct, c);

        // address - row 2
        c.gridx = 0; c.gridy = 2;
        p.add(new JLabel("Address:"), c);
        c.gridx = 1; c.gridwidth = 5;
        taAddress = new JTextArea(4, 30);
        JScrollPane sc = new JScrollPane(taAddress);
        p.add(sc, c);
        c.gridwidth = 1;

        // quantity + unit + total - row 3
        // quantity
        c.gridx = 0; c.gridy = 3;
        p.add(new JLabel("Quantity"), c);
        c.gridx = 1;
        spQty = new JSpinner(new javax.swing.SpinnerNumberModel(1, 1, 1000, 1));
        p.add(spQty, c);
        // unit
        c.gridx = 2;
        p.add(new JLabel("Unit Price: RM"), c);
        c.gridx = 3;
        tfUnit = new JTextField("10.00");
        p.add(tfUnit, c);
        // total
        c.gridx = 4;
        lblTotal = new JLabel("Total: RM 10.00");
        p.add(lblTotal, c);

        // payment + delivery - row 4
        // payment
        c.gridx = 0; c.gridy = 4;
        p.add(new JLabel("Payment:"), c);
        c.gridx = 1;
        rbCash = new JRadioButton("Cash", true);
        rbCard = new JRadioButton("Card");
        rbOnline = new JRadioButton("Online");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbCash);
        bg.add(rbCard);
        bg.add(rbOnline);
        JPanel pPay = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pPay.add(rbCash);
        pPay.add(rbCard);
        pPay.add(rbOnline);
        p.add(pPay, c);
        // delivery
        c.gridx = 3;
        chkDelivery = new JCheckBox("Delivery Required");
        p.add(chkDelivery, c);

        // buttons - row 5
        c.gridx = 1; c.gridy = 5;
        btnSubmit = new JButton("Place Order");
        btnClear = new JButton("Clear Form");
        JPanel bp = new JPanel();
        bp.add(btnSubmit);
        bp.add(btnClear);
        p.add(bp, c);

        // display
        add(p);

        // event handlers
        spQty.addChangeListener(e -> uTotal());
        tfUnit.addKeyListener(new KeyAdapter() {
            public void KeyReleased(KeyEvent e) {
                uTotal();
            }
        });
        btnClear.addActionListener(e -> cForm());
        btnSubmit.addActionListener(e -> pOrder());
        // menu actions
        miNew.addActionListener(e -> cForm());
        miExit.addActionListener(e -> System.exit(0));
        //miSearch.addActionListener(e -> sDialog.open(this, db));
        //miView.addActionListener(e -> vDialog.open(this, db));
        miAbout.addActionListener(e -> JOptionPane.showMessageDialog(this, "Triple A Bundle House\nVersion 1.1\n© 2025 Triple A Co."));
    }

    // update total label
    private void uTotal() {
        try {
            int qty = ((Integer) spQty.getValue()).intValue();
            double unit = Double.parseDouble((tfUnit.getText()));
            lblTotal.setText(String.format("Total: RM %.2f", qty * unit));
        } catch (Exception e) {
            lblTotal.setText("Total: RM 0.00");
        }
    }

    // clear form
    private void cForm() {
        tfOrderId.setText("");
        tfCustomer.setText("");
        tfPhone.setText("");
        taAddress.setText("");
        cbProduct.setSelectedIndex(0);
        spQty.setValue(1);
        tfUnit.setText("10.00");
        rbCash.setSelected(true);
        chkDelivery.setSelected(false);
        uTotal();
    }

    // submit order
    private void pOrder() {
        db.inOrder(this, tfOrderId.getText(), tfCustomer.getText(), tfPhone.getText(), taAddress.getText(), (String) cbProduct.getSelectedItem(), ((Integer) spQty.getValue()).intValue(), tfUnit.getText(), rbCash.isSelected() ? "Cash" : rbCard.isSelected() ? "Card" : "Online", chkDelivery.isSelected());
    }
}

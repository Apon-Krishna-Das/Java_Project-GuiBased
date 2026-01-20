package gui;

import entities.*;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JTable;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Container;
import java.awt.Cursor;

public class Frame extends JFrame implements ActionListener {
    private Container c;
    private JLabel l1, l2, l3, l4, l5, l6, l7;
    private Font f1, f2, f3, f4, f5, f6, f7;
    private JTextField t1, t2, t3;
    private JPasswordField p1;
    private JButton b1, b2, b3, b4, b5, b6;
    private Cursor c1;
    private JTextArea T, T2;
    private JScrollPane s1, s2, s3;
    private JTable tb;
    private JComboBox<String> co;
    private PriceCalculator calculator;
    private FileIO fileIO;
    private int lastQty = 0;
    private String lastProduct = "";
    private String lastBuyer = "";
    private boolean isSaved = false;

    public Frame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(400, 140, 740, 725);
        setForeground(new Color(0, 70, 120));
        setFont(new Font("Segoe UI", Font.BOLD, 10));
        setTitle("Object Oriented Programing 1");
        setResizable(false);

        initComponent();
        setVisible(true);
    }

    public void initComponent() {
        fileIO = new FileIO();
        calculator = new PriceCalculator();

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(new Color(200, 230, 230));
        f1 = new Font("Segoe UI ", Font.PLAIN, 15);
        f2 = new Font("Segoe UI ", Font.BOLD, 21);
        f3 = new Font("Segoe AI ", Font.PLAIN, 16);
        f4 = new Font("Segoe UI ", Font.BOLD, 14);
        f5 = new Font("Times new roman", Font.PLAIN, 14);
        f6 = new Font("Segoe UI", Font.BOLD, 15);
        f7 = new Font("Monospaced", Font.PLAIN, 13);
        c1 = new Cursor(Cursor.HAND_CURSOR);

        l6 = new JLabel("Welcome to the Dashboard ");
        l6.setBounds(220, 8, 350, 30);
        l6.setFont(f2);
        l6.setForeground(new Color(0, 102, 102));
        l6.setOpaque(true);
        l6.setBackground(new Color(200, 230, 230));
        c.add(l6);

        l7 = new JLabel("Tech Shop Management System ");
        l7.setBounds(190, 8, 600, 30);
        l7.setFont(f2);
        l7.setForeground(new Color(0, 120, 0));
        l7.setOpaque(true);
        l7.setBackground(new Color(200, 230, 230));
        l7.setVisible(false);
        c.add(l7);

        l6.addMouseListener(new MouseListener() {

            @Override
            public void mouseEntered(MouseEvent e) {
                l7.setVisible(true);
                l6.setVisible(false);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                l7.setVisible(false);
                l6.setVisible(true);
            }

            @Override
            public void mouseClicked(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {

            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }
        });

        l1 = new JLabel("Enter buyer's name : ");
        l1.setBounds(30, 40, 185, 50);
        l1.setFont(f4);
        l1.setForeground(new Color(60, 120, 120));
        l1.setOpaque(true);
        l1.setBackground(new Color(200, 230, 230));
        t1 = new JTextField();
        t1.setBounds(210, 50, 150, 30);
        t1.setFont(f1);
        t1.setForeground(Color.BLACK);
        t1.setBackground(Color.LIGHT_GRAY);
        t1.setHorizontalAlignment(JTextField.CENTER);
        c.add(t1);
        c.add(l1);
        t1.setCursor(c1);

        l2 = new JLabel("Enter product category : ");
        l2.setBounds(30, 70, 180, 50);
        l2.setFont(f4);
        l2.setForeground(new Color(60, 120, 120));
        l2.setOpaque(true);
        l2.setBackground(new Color(200, 230, 230));
        co = new JComboBox<>(calculator.getType());

        co.setBounds(210, 80, 150, 30);
        co.setEditable(false);
        c.add(co);
        co.setCursor(c1);
        c.add(l2);

        l3 = new JLabel("Enter product name : ");
        l3.setBounds(30, 100, 180, 50);
        l3.setFont(f4);
        l3.setForeground(new Color(60, 120, 120));
        l3.setOpaque(true);
        l3.setBackground(new Color(200, 230, 230));
        t3 = new JTextField();
        t3.setBounds(210, 110, 150, 30);
        t3.setFont(f1);
        t3.setForeground(Color.BLACK);
        t3.setBackground(Color.LIGHT_GRAY);
        t3.setHorizontalAlignment(JTextField.CENTER);
        t3.setCursor(c1);
        c.add(t3);
        c.add(l3);

        l4 = new JLabel("Enter product quantity : ");
        l4.setBounds(30, 130, 180, 50);
        l4.setFont(f4);
        l4.setForeground(new Color(60, 120, 120));
        l4.setOpaque(true);
        l4.setBackground(new Color(200, 230, 230));
        t2 = new JTextField();
        t2.setBounds(210, 140, 150, 30);
        t2.setFont(f1);
        t2.setForeground(Color.BLACK);
        t2.setBackground(Color.LIGHT_GRAY);
        t2.setHorizontalAlignment(JTextField.CENTER);
        t2.setCursor(c1);
        c.add(t2);
        c.add(l4);

        l5 = new JLabel("Enter buyer's number : ");
        l5.setBounds(30, 160, 205, 50);
        l5.setFont(f4);
        l5.setForeground(new Color(60, 120, 120));
        l5.setOpaque(true);
        l5.setBackground(new Color(200, 230, 230));
        p1 = new JPasswordField();
        p1.setFont(f1);
        p1.setBounds(210, 170, 150, 30);
        p1.setForeground(Color.BLACK);
        p1.setBackground(Color.LIGHT_GRAY);
        p1.setHorizontalAlignment(JTextField.CENTER);
        p1.setCursor(c1);
        c.add(p1);
        c.add(l5);

        T = new JTextArea();
        c.add(T);
        T.setFont(f3);
        T.setBackground(Color.WHITE);
        T.setForeground(Color.DARK_GRAY);
        s1 = new JScrollPane(T);
        s1.setBounds(65, 290, 610, 350);
        c.add(s1);

        tb = new JTable(calculator.getRows(), calculator.getCol());
        tb.setRowHeight(12);
        tb.setRowHeight(17);
        tb.setFont(f5);
        tb.setEnabled(false);
        tb.getTableHeader().setFont(f6);

        s2 = new JScrollPane(tb);
        s2.setBounds(370, 55, 350, 140);
        c.add(s2);

        b1 = new JButton("Add");
        b1.setBounds(100, 230, 110, 40);
        c.add(b1);
        b1.setFont(f1);
        b1.setBackground(new Color(46, 204, 113));
        b1.setForeground(Color.WHITE);
        b1.setOpaque(true);
        b1.setBorderPainted(false);
        b1.setCursor(c1);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = t1.getText();
                String product = t3.getText();
                String qty = t2.getText();
                String phone = new String(p1.getPassword());
                String category = co.getSelectedItem().toString();

                if (name.isEmpty() && product.isEmpty() && qty.isEmpty() && phone.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all the info!", "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                else if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter customer's name!", "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (product.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter the product name!", "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (qty.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter product quantity!", "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (phone.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter customer's number!", "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int q;
                long phn;

                try {
                    q = Integer.parseInt(qty);
                    phn = Long.parseLong(phone);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Quantity and Phone Number cannot include letters!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (q <= 0 || phn < 0) {
                    JOptionPane.showMessageDialog(null, "Invalid Input!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int availableStock = calculator.getStock(product);
                if (availableStock == -1) {
                    JOptionPane.showMessageDialog(null, "Sorry, product not found!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (q > availableStock) {
                    JOptionPane.showMessageDialog(null, "Sorry, only " + availableStock + " quantity available!");
                    return;
                }

                String result = calculator.calculateWithCategory(q, product, category);

                if (result.toUpperCase().contains("CATEGORY MISSMATCHED")) {
                    JOptionPane.showMessageDialog(null, "Did not match the category!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                calculator.reduceStock(product, q);
                lastQty = q;
                lastProduct = product;
                lastBuyer = name;
                isSaved = false;

                for (int i = 0; i < calculator.getRows().length; i++) {
                    tb.setValueAt(calculator.getRows()[i][3], i, 3);
                }

                T.append("  Customer's name : " + name +
                        "\n  Customer's phone number : " + phone +
                        "\n  Quantity : " + q +
                        "\n" + result + "========================\n");

                JOptionPane.showMessageDialog(null, "Info Added.", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        b2 = new JButton("Clear");
        b2.setBounds(240, 230, 110, 40);
        c.add(b2);
        b2.setFont(f1);
        b2.setBackground(new Color(231, 76, 60));
        b2.setForeground(Color.WHITE);
        b2.setOpaque(true);
        b2.setBorderPainted(false);
        b2.setCursor(c1);
        b2.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                boolean isEmpty = t1.getText().isEmpty() &&
                        t2.getText().isEmpty() &&
                        t3.getText().isEmpty() &&
                        p1.getText().isEmpty();

                if (isEmpty) {
                    JOptionPane.showMessageDialog(null, "Dashboard is emplty!", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {

                    t1.setText("");
                    t2.setText("");
                    t3.setText("");
                    p1.setText("");
                    JOptionPane.showMessageDialog(null, "Dashboard is cleared.", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        b3 = new JButton("Save");
        b3.setBounds(380, 230, 110, 40);
        c.add(b3);
        b3.setFont(f1);
        b3.setBackground(new Color(243, 156, 18));
        b3.setForeground(Color.BLACK);
        b3.setOpaque(true);
        b3.setBorderPainted(false);
        b3.setCursor(c1);

        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (t1.getText().isEmpty() || t2.getText().isEmpty() || t3.getText().isEmpty()
                        || new String(p1.getPassword()).isEmpty()) {

                    JOptionPane.showMessageDialog(null, "PLease fill all the info before saving!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    fileIO.saveCustomerInfo(t1.getText(), new String(p1.getPassword()));
                    fileIO.saveProductInfo(t3.getText(), co.getSelectedItem().toString(), t2.getText());

                    isSaved = true;
                    JOptionPane.showMessageDialog(null, "Info Saved Successfully!", "Succcess",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Info saving failed!", "Warning", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        b4 = new JButton("Update ");
        b4.setBounds(520, 230, 110, 40);
        c.add(b4);
        b4.setFont(f1);
        b4.setBackground(new Color(52, 152, 219));
        b4.setForeground(Color.WHITE);
        b4.setOpaque(true);
        b4.setBorderPainted(false);
        b4.setCursor(c1);

        b4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String allText = T.getText();
                String product = t3.getText();
                String qty = t2.getText();
                String name = t1.getText();
                String phone = new String(p1.getPassword());
                String category = co.getSelectedItem().toString();

                if (allText.isEmpty() || product.isEmpty() || qty.isEmpty() || name.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No data to update or fields are empty!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    int newQty = Integer.parseInt(qty);

                    boolean isSameName = name.toUpperCase().equals(lastBuyer.toUpperCase());
                    boolean isSameProduct = product.toUpperCase().equals(lastProduct.toUpperCase());
                    boolean isSameQty = (newQty == lastQty);

                    if (isSameName && isSameProduct && isSameQty) {
                        JOptionPane.showMessageDialog(null, "Info already updated!", "Notification",
                                JOptionPane.INFORMATION_MESSAGE);
                        return;
                    }

                    if (!isSameProduct) {
                        JOptionPane.showMessageDialog(null,
                                "You can only update the quantity of the last added product!", "Warning",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    int diff = newQty - lastQty;
                    int availableStock = calculator.getStock(product);

                    if (diff > availableStock) {
                        JOptionPane.showMessageDialog(null, "Not enough quantity available!", "Warning",
                                JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    calculator.updateStock(product, diff);

                    for (int i = 0; i < calculator.getRows().length; i++) {
                        tb.setValueAt(calculator.getRows()[i][3], i, 3);
                    }

                    String result = calculator.calculateWithCategory(newQty, product, category);
                    String newEntry = "  Customer's name : " + name +
                            "\n  Customer's phone number : " + phone +
                            "\n  Quantity : " + newQty +
                            "\n" + result + "========================\n";

                    int lastSep = allText.lastIndexOf("========================\n");

                    if (lastSep != -1) {
                        int secondLastSep = allText.lastIndexOf("========================\n", lastSep - 1);

                        if (secondLastSep == -1) {

                            T.setText(newEntry);
                        } else {
                            String oldEntries = allText.substring(0, secondLastSep + 25);
                            T.setText(oldEntries + "" + newEntry);
                        }
                    } else {

                        T.setText(newEntry);
                    }

                    lastQty = newQty;
                    lastBuyer = name;
                    lastProduct = product;
                    isSaved = false;

                    JOptionPane.showMessageDialog(null, "Info updated!", "Success", JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Quantity must be a number!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        b5 = new JButton("Delete");
        b5.setBounds(90, 637, 120, 40);
        c.add(b5);
        b5.setFont(f1);
        b5.setBackground(new Color(192, 57, 43));
        b5.setForeground(Color.WHITE);
        b5.setOpaque(true);
        b5.setBorderPainted(false);
        b5.setCursor(c1);
        b5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (T.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nothing added to delete!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    int response = JOptionPane.showConfirmDialog(null,
                            "Do you want to delete all entries from the dashboard?",
                            "Confirm", JOptionPane.YES_NO_OPTION);

                    if (response == JOptionPane.YES_OPTION) {
                        T.setText("");
                        t1.setText("");
                        t2.setText("");
                        t3.setText("");
                        p1.setText("");
                        isSaved = false;

                        JOptionPane.showMessageDialog(null, "All the info deleted.", "Success",
                                JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });

        b6 = new JButton("Print");
        b6.setBounds(525, 637, 120, 40);
        c.add(b6);
        b6.setFont(f1);
        b6.setBackground(new Color(41, 128, 185));
        b6.setForeground(Color.WHITE);
        b6.setOpaque(true);
        b6.setBorderPainted(false);
        b6.setCursor(c1);
        b6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String targetName = t1.getText();
                String allText = T.getText();

                if (targetName.isEmpty() || allText.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Nothing added on the dashboard for print!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String invoiceDetails = "";
                String buyerPhone = "Not Found";
                int grandTotal = 0;
                int currentPos = 0;
                boolean keepSearching = true;
                int random = (int) (Math.random() * 987654321);

                String searchTag = "Customer's name : " + targetName;

                for (int i = 0; keepSearching == true; i++) {
                    int nameIndex = allText.indexOf(searchTag, currentPos);

                    if (nameIndex < 0) {
                        keepSearching = false;
                    } else {
                        int entryEnd = allText.indexOf("========================", nameIndex);

                        if (entryEnd > 0) {
                            String fullEntry = allText.substring(nameIndex, entryEnd);

                            if (buyerPhone.equals("Not Found")) {
                                int phIdx = fullEntry.indexOf("Customer's phone number : ");
                                if (phIdx != -1) {
                                    int phEnd = fullEntry.indexOf("\n", phIdx);
                                    buyerPhone = fullEntry.substring(phIdx + 26, phEnd);
                                }
                            }

                            int productStart = fullEntry.indexOf("  Product Name :");
                            if (productStart != -1) {
                                String productOnly = fullEntry.substring(productStart);
                                invoiceDetails = invoiceDetails + productOnly
                                        + "\n------------------------------------------\n";
                            }

                            int pLabel = fullEntry.indexOf("Total Price :");
                            int pEnd = fullEntry.indexOf(" TK", pLabel);
                            if (pLabel > 0 && pEnd > 0) {
                                String priceStr = fullEntry.substring(pLabel + 14, pEnd).trim();
                                grandTotal = grandTotal + Integer.parseInt(priceStr);
                            }

                            currentPos = entryEnd + 1;
                        } else {
                            keepSearching = false;
                        }
                    }
                }

                if (invoiceDetails.equals("")) {
                    JOptionPane.showMessageDialog(null, "No records found for: " + targetName);
                } else {
                    JFrame f = new JFrame("Invoice");
                    f.setBounds(600, 300, 350, 450);
                    f.setResizable(false);

                    T2 = new JTextArea();
                    T2.setEditable(false);
                    T2.setFont(f7);

                    String head = "******************************************\n" +
                            "              TECH SHOP AIUB          \n" +
                            "******************************************\n" +
                            "  Transaction ID : " + random + "\n" +
                            "  Customer Name  : " + targetName + "\n" +
                            "  Phone Number   : " + buyerPhone + "\n" +
                            "------------------------------------------\n" +
                            "            PURCHASED PRODUCTS            \n" +
                            "------------------------------------------\n";

                    String foot = "------------------------------------------\n" +
                            "  Total Amount Payable    :    " + grandTotal + " TK\n" +
                            "------------------------------------------\n\n" +
                            "      Thank You For Shopping With Us!     \n\n" +
                            "******************************************";

                    T2.setText(head + invoiceDetails + foot);

                    s3 = new JScrollPane(T2);
                    f.add(s3);
                    f.setVisible(true);
                }
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}

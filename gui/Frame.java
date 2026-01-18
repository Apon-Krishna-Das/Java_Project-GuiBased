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
    private Font f1, f2, f3, f4;
    private JTextField t1, t2, t3;
    private JPasswordField p1;
    private JButton b1, b2, b3, b4, b5, b6;
    private Cursor c1;
    private JTextArea T;
    private JScrollPane s1, s2, s3;
    private JTable tb;
    private JComboBox<String> co;
    private PriceCalculator calculator;
    private FileIO fileIO;

    public Frame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(450, 200, 650, 725);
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
        f1 = new Font("Segoe UI ", Font.PLAIN, 14);
        f2 = new Font("Segoe UI ", Font.BOLD, 20);
        f3 = new Font("Segoe AI ", Font.PLAIN, 16);
        f4 = new Font("Segoe UI ", Font.BOLD, 14);
        c1 = new Cursor(Cursor.HAND_CURSOR);

        l6 = new JLabel("Welcome to the Dashboard ");
        l6.setBounds(180, 8, 300, 30);
        l6.setFont(f2);
        l6.setForeground(new Color(0, 102, 102));
        l6.setOpaque(true);
        l6.setBackground(new Color(200, 230, 230));
        c.add(l6);

        l7 = new JLabel("Tech Shop Management System ");
        l7.setBounds(160, 8, 600, 30);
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
        t1.setBounds(215, 50, 150, 30);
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

        co.setBounds(215, 80, 150, 30);
        co.setEditable(false);
        c.add(co);
        co.setCursor(c1);
        c.add(l2);

        l3 = new JLabel("Enter product name : ");
        l3.setBounds(30, 100, 185, 50);
        l3.setFont(f4);
        l3.setForeground(new Color(60, 120, 120));
        l3.setOpaque(true);
        l3.setBackground(new Color(200, 230, 230));
        t3 = new JTextField();
        t3.setBounds(215, 110, 150, 30);
        t3.setFont(f1);
        t3.setForeground(Color.BLACK);
        t3.setBackground(Color.LIGHT_GRAY);
        t3.setHorizontalAlignment(JTextField.CENTER);
        t3.setCursor(c1);
        c.add(t3);
        c.add(l3);

        l4 = new JLabel("Enter product quantity : ");
        l4.setBounds(30, 130, 185, 50);
        l4.setFont(f4);
        l4.setForeground(new Color(60, 120, 120));
        l4.setOpaque(true);
        l4.setBackground(new Color(200, 230, 230));
        t2 = new JTextField();
        t2.setBounds(215, 140, 150, 30);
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
        p1.setBounds(215, 170, 150, 30);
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
        s1.setBounds(65, 290, 520, 350);
        c.add(s1);

        tb = new JTable(calculator.getRows(), calculator.getCol());
        tb.setRowHeight(12);
        tb.setRowHeight(17);
        tb.setFont(new Font("Times new roman", Font.PLAIN, 11));
        tb.setEnabled(false);
        tb.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 12));

        s2 = new JScrollPane(tb);
        s2.setBounds(365, 55, 350, 140);
        c.add(s2);

        b1 = new JButton("Add");
        b1.setBounds(90, 230, 100, 40);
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

                Customer customer = new Customer(name, phone, category, product, qty);

                if (name.isEmpty() && product.isEmpty() && qty.isEmpty() && phone.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all the info!", "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (name.isEmpty()) {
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
                    phn = Long.parseLong(customer.getPhone());
                    q = Integer.parseInt(customer.getQuantity());

                    if (phn < 0 && q <= 0) {
                        JOptionPane.showMessageDialog(null, "Invalid input for quantity and phone number!", "Warning",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(null, "Phone number and quantity cannot include letters!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    q = Integer.parseInt(customer.getQuantity());

                    if (q <= 0) {
                        JOptionPane.showMessageDialog(null, "Quantity must be positive!", "Warning",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(null, "Quantity must be a number!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    phn = Long.parseLong(customer.getPhone());

                    if (phn < 0) {
                        JOptionPane.showMessageDialog(null, "Please enter a valid phone number!", "Warning",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                } catch (NumberFormatException ex) {

                    JOptionPane.showMessageDialog(null, "Phone number cannot include letters!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String result = calculator.calculateWithCategory(
                        q,
                        customer.getProductName(),
                        customer.getCategory());

                if (result.equals("Product not found")) {
                    JOptionPane.showMessageDialog(null, "Product not found!", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                } else if (result.equals("Category Missmatched")) {
                    JOptionPane.showMessageDialog(null, "Category missmatched!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                T.append(
                        "Customer's name : " + customer.getName() +
                                "\nCustomer's phone number : " + customer.getPhone() +
                                "\n" + result + "\n");
                JOptionPane.showMessageDialog(null, "Info Added.", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        b2 = new JButton("Clear");
        b2.setBounds(210, 230, 100, 40);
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
        b3.setBounds(330, 230, 100, 40);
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

                if (t1.getText().isEmpty() ||
                        t2.getText().isEmpty() ||
                        t3.getText().isEmpty() ||
                        new String(p1.getPassword()).isEmpty()) {

                    JOptionPane.showMessageDialog(null, "PLease fill all the info before saving!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                try {
                    fileIO.saveCustomerInfo(
                            "Name : " + t1.getText() + "\n" +
                                    "Phone Number : " + new String(p1.getPassword()) + "\n");

                    fileIO.saveProductInfo(
                            "Name : " + t3.getText() + "\n" +
                                    "Category : " + co.getSelectedItem() + "\n" +
                                    "Quantity : " + t2.getText() + "\n");

                    JOptionPane.showMessageDialog(null, "Customer info and product info saved.", "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(null, "Error saving info!", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        b4 = new JButton("Update ");
        b4.setBounds(450, 230, 100, 40);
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

                if (T.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "No data to update!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String name = t1.getText().trim();
                String product = t3.getText().trim();
                String qty = t2.getText().trim();
                String phone = new String(p1.getPassword()).trim();
                String category = co.getSelectedItem().toString();

                if (name.isEmpty() || product.isEmpty() || qty.isEmpty() || phone.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "PLease fill all the info to perform an update!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String result = calculator.calculateWithCategory(
                        Integer.parseInt(qty),
                        product,
                        category);

                if (result.equals("Category Missmatched") || result.equals("Product not found")) {
                    JOptionPane.showMessageDialog(null, "Cannot update!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                T.setText("--- UPDATED INFORMATION ---" +
                        "\nCustomer's name : " + name +
                        "\nCustomer's phone number : " + phone +
                        "\n" + result + "\n");

                JOptionPane.showMessageDialog(null, "Info updated successfully.", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        b5 = new JButton("Delete");
        b5.setBounds(90, 637, 100, 40);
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
                boolean isEmpty = T.getText().isEmpty();
                if (isEmpty) {
                    JOptionPane.showMessageDialog(null, "Nothing added to delete!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                } else {

                    T.setText("");
                    JOptionPane.showMessageDialog(null, "All the info deleted.", "Success",
                            JOptionPane.INFORMATION_MESSAGE);

                }
            }
        });

        b6 = new JButton("Print");
        b6.setBounds(450, 637, 100, 40);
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

                if (T.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Has no data to create an invoice!", "Warning",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int random = (int) (Math.random() * 9000) + 1000;

                JFrame invoiceFrame = new JFrame("Tech Shop Invoice");
                invoiceFrame.setBounds(600, 400, 350, 300);

                invoiceFrame.setResizable(false);

                JTextArea invoiceArea = new JTextArea();

                invoiceArea.setEditable(false);
                invoiceArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
                invoiceArea.setBackground(new Color(245, 245, 245));
                invoiceArea.setBounds(600, 400, 350, 300);
                String content = T.getText();
                final String InvoiceText = "=========================================\n" +
                        "                 INVOICE        \n" +
                        "=========================================\n\n" +
                        "Transaction ID : " + random + "\n" +
                        "" + content + "    \n" +
                        "=========================================\n" +
                        "            Thanks for shopping! \n" +
                        "=========================================";

                invoiceArea.setText(InvoiceText);

                s3 = new JScrollPane(invoiceArea);
                s3.setBounds(20, 20, 350, 420);
                invoiceFrame.add(s3);

                invoiceFrame.setVisible(true);
            }
        });

    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}

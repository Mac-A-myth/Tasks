package outer;
import java.util.*;
import java.util.List;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product Name: " + name + ", Price: " + price;
    }
}

public class ProductManagerGUI extends JFrame {
    private List<Product> productList;
    private JTextArea productArea;
    private JTextField nameField, priceField, newNameField, newPriceField;
    private JButton addButton, deleteButton, updateButton, listButton;

    public ProductManagerGUI() {
        productList = new ArrayList<>();
        setTitle("Product Manager");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Initialize components
        nameField = new JTextField(20);
        priceField = new JTextField(20);
        newNameField = new JTextField(20);
        newPriceField = new JTextField(20);
        productArea = new JTextArea(10, 30);
        productArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(productArea);

        addButton = new JButton("Add Product");
        deleteButton = new JButton("Delete Product");
        updateButton = new JButton("Update Product");
        listButton = new JButton("List Products");

        // Add components to frame
        add(new JLabel("Product Name:"));
        add(nameField);
        add(new JLabel("Product Price:"));
        add(priceField);
        add(addButton);

        add(new JLabel("Old Product Name:"));
        add(newNameField);
        add(new JLabel("New Product Name:"));
        add(new JTextField(20));
        add(new JLabel("New Product Price:"));
        add(newPriceField);
        add(updateButton);

        add(new JLabel("Products:"));
        add(scrollPane);
        add(deleteButton);
        add(listButton);

        // Add button actions
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                addProduct(name, price);
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                deleteProduct(name);
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String oldName = newNameField.getText();
                String newName = nameField.getText();
                double newPrice = Double.parseDouble(newPriceField.getText());
                updateProduct(oldName, newName, newPrice);
            }
        });

        listButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listProducts();
            }
        });
    }

    public void addProduct(String name, double price) {
        productList.add(new Product(name, price));
        JOptionPane.showMessageDialog(this, "Product added successfully.");
        nameField.setText("");
        priceField.setText("");
    }

    public void deleteProduct(String name) {
        boolean removed = false;
        for (Iterator<Product> iterator = productList.iterator(); iterator.hasNext(); ) {
            Product product = iterator.next();
            if (product.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                removed = true;
                JOptionPane.showMessageDialog(this, "Product " + name + " removed successfully.");
                break;
            }
        }
        if (!removed) {
            JOptionPane.showMessageDialog(this, "Product with name " + name + " not found.");
        }
        nameField.setText("");
    }

    public void updateProduct(String oldName, String newName, double newPrice) {
        for (Product product : productList) {
            if (product.getName().equalsIgnoreCase(oldName)) {
                product.setName(newName);
                product.setPrice(newPrice);
                JOptionPane.showMessageDialog(this, "Product updated successfully.");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Product with name " + oldName + " not found.");
    }

    public void listProducts() {
        if (productList.isEmpty()) {
            productArea.setText("No products available.");
        } else {
            StringBuilder sb = new StringBuilder("Product List:\n");
            for (Product product : productList) {
                sb.append(product).append("\n");
            }
            productArea.setText(sb.toString());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ProductManagerGUI().setVisible(true);
            }
        });
    }
}


package productsalesapp;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class ProductSalesApp extends JFrame {
    private JTextArea textArea;
    private JLabel yearsLabel;
    private ProductSales productSales;

       public ProductSalesApp() {
        super("Product Sales Application");
        productSales = new ProductSales();
 
        
        
  // Layout
        setLayout(new BorderLayout());

        // Text Area
        textArea = new JTextArea(10, 30);
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton loadButton = new JButton("Load Product Data");
        JButton saveButton = new JButton("Save Product Data");
        buttonPanel.add(loadButton);
        buttonPanel.add(saveButton);
        add(buttonPanel, BorderLayout.NORTH);

        // Years label
        yearsLabel = new JLabel("Years Processed: 0");
        add(yearsLabel, BorderLayout.SOUTH);

        // Menu
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem loadMenuItem = new JMenuItem("Load Product Data");
        JMenuItem saveMenuItem = new JMenuItem("Save Product Data");
        JMenuItem clearMenuItem = new JMenuItem("Clear");

        loadMenuItem.addActionListener(e -> loadData());
        saveMenuItem.addActionListener(e -> saveData());
        clearMenuItem.addActionListener(e -> clearData());

        toolsMenu.add(loadMenuItem);
        toolsMenu.add(saveMenuItem);
        toolsMenu.add(clearMenuItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        // Button actions
        loadButton.addActionListener(e -> loadData());
        saveButton.addActionListener(e -> saveData());

        // Frame setup
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    private void loadData() {
        int total = productSales.getTotalSales();
        double avg = productSales.getAverageSales();
        int over = productSales.getSalesOverLimit();
        int under = productSales.getSalesUnderLimit();
        int years = productSales.getProductsProcessed();

        String info = "Total Sales: " + total + "\n" +
                      "Average Sales: " + avg + "\n" +
                      "Sales over limit: " + over + "\n" +
                      "Sales under limit: " + under + "\n";
        textArea.setText(info);
        yearsLabel.setText("Years Processed: " + years);
    }

    private void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("data.txt"))) {
            writer.println("DATA LOG");
            writer.println(textArea.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage());
        }
    }

    private void clearData() {
        textArea.setText("");
        yearsLabel.setText("Years Processed: 0");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ProductSalesApp::new);
    }
}       
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    
    


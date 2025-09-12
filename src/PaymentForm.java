import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;
public class PaymentForm extends javax.swing.JFrame {
    private Connection connection;
    private DefaultTableModel tableModel;
    
    public PaymentForm() {
        initComponents();
        connection = DatabaseConnection.getConnection();
        initializeForm();
        loadPayments();
        populateComboBoxes();
    }
private void addTableSelectionListener() {
    jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            jTable1MouseClicked(evt);
        }
    });
}
    
private void initializeForm() {
        // Set current date
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        txtPaymentDate.setText(dateFormat.format(new Date()));
        
        // Initialize table model
        tableModel = (DefaultTableModel) jTable1.getModel();
        jTable1.setModel(tableModel);
    }
    
private void populateComboBoxes() {
        populateApplicationsComboBox();
        populatePaymentMethodsComboBox();
    }
    
private void populateApplicationsComboBox() {
    try {
        cbSelectApplication.removeAllItems();
        cbSelectApplication.addItem("-- Select Application --"); // Add default item
        
        String query = "SELECT a.application_id, s.first_name, s.last_name, b.bursary_name " +
                     "FROM applications a " +
                     "JOIN students s ON a.student_id = s.student_id " +
                     "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                     "WHERE a.status = 'Approved' " +
                     "ORDER BY a.application_id DESC";
        
        PreparedStatement pst = connection.prepareStatement(query);
        ResultSet rs = pst.executeQuery();
        
        while (rs.next()) {
            String applicationInfo = rs.getString("application_id") + " - " + 
                                   rs.getString("first_name") + " " + 
                                   rs.getString("last_name") + " (" + 
                                   rs.getString("bursary_name") + ")";
            cbSelectApplication.addItem(applicationInfo);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error loading applications: " + e.getMessage());
    }
}

private void populatePaymentMethodsComboBox() {
    cbPaymentMethod.removeAllItems();
    cbPaymentMethod.addItem("-- Select Payment Method --"); // Add default item
    cbPaymentMethod.addItem("Bank Transfer");
    cbPaymentMethod.addItem("Credit Card");
    cbPaymentMethod.addItem("Debit Card");
    cbPaymentMethod.addItem("Cash");
    cbPaymentMethod.addItem("Other");
}
      
private boolean validateForm() {
    // Validate required fields
    if (cbSelectApplication.getSelectedIndex() == 0 || cbSelectApplication.getSelectedItem().toString().startsWith("--")) {
        JOptionPane.showMessageDialog(this, "Please select an application");
        cbSelectApplication.requestFocus();
        return false;
    }
    
    if (txtPaymentDate.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Payment date is required");
        txtPaymentDate.requestFocus();
        return false;
    }
    
    if (txtAmount.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Amount is required");
        txtAmount.requestFocus();
        return false;
    }
    
    // Validate amount
    try {
        double amount = Double.parseDouble(txtAmount.getText().trim());
        if (amount <= 0) {
            JOptionPane.showMessageDialog(this, "Amount must be greater than 0");
            txtAmount.requestFocus();
            return false;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Please enter a valid amount");
        txtAmount.requestFocus();
        return false;
    }
    
    if (cbPaymentMethod.getSelectedIndex() == 0 || cbPaymentMethod.getSelectedItem().toString().startsWith("--")) {
        JOptionPane.showMessageDialog(this, "Please select a payment method");
        cbPaymentMethod.requestFocus();
        return false;
    }
    
    return true;
}

private int extractIdFromComboBox(JComboBox<String> comboBox) {
    String selected = (String) comboBox.getSelectedItem();
    if (selected != null && selected.contains("-") && !selected.startsWith("--")) {
        try {
            return Integer.parseInt(selected.split(" - ")[0]);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    return -1;
}

private void clearForm() {
    txtPaymentID.setText("");
    cbSelectApplication.setSelectedIndex(0);
    cbPaymentMethod.setSelectedIndex(0);
    txtAmount.setText("");
    txtRefNumber.setText("");
    txtPaymentNotes.setText("");
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    txtPaymentDate.setText(dateFormat.format(new Date()));
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtBackToMainMenu = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        cbSelectApplication = new javax.swing.JComboBox<>();
        cbPaymentMethod = new javax.swing.JComboBox<>();
        txtPaymentDate = new javax.swing.JTextField();
        txtPaymentNotes = new javax.swing.JTextField();
        txtAmount = new javax.swing.JTextField();
        txtRefNumber = new javax.swing.JTextField();
        txtPaymentID = new javax.swing.JTextField();
        btnProccessPayment = new javax.swing.JButton();
        btnUpdatePayment = new javax.swing.JButton();
        btnDeletePayment = new javax.swing.JButton();
        btnPaymentReport = new javax.swing.JButton();
        btnSearchPayment = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(51, 51, 255));

        txtBackToMainMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/cancel.png"))); // NOI18N
        txtBackToMainMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtBackToMainMenuMouseClicked(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/payment-gateway.png"))); // NOI18N
        jLabel2.setText("Payment Management System");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtBackToMainMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtBackToMainMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setText("Select Application*");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Payment Date*");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("Reference Number");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setText("Payment Notes");

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setText("Amount to Pay (ZAR)*");

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setText("Payment Method");

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setText("Payment ID");

        cbSelectApplication.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cbSelectApplication.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbPaymentMethod.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cbPaymentMethod.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        txtPaymentDate.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txtPaymentNotes.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txtAmount.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txtRefNumber.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txtPaymentID.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        btnProccessPayment.setBackground(new java.awt.Color(51, 255, 51));
        btnProccessPayment.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnProccessPayment.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/payment-gateway.png"))); // NOI18N
        btnProccessPayment.setText("Process Payment");
        btnProccessPayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProccessPaymentActionPerformed(evt);
            }
        });

        btnUpdatePayment.setBackground(new java.awt.Color(51, 51, 255));
        btnUpdatePayment.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnUpdatePayment.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/edit.png"))); // NOI18N
        btnUpdatePayment.setText("Update Payment");
        btnUpdatePayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdatePaymentActionPerformed(evt);
            }
        });

        btnDeletePayment.setBackground(new java.awt.Color(255, 0, 0));
        btnDeletePayment.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnDeletePayment.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/delete.png"))); // NOI18N
        btnDeletePayment.setText("Delete Payment");
        btnDeletePayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeletePaymentActionPerformed(evt);
            }
        });

        btnPaymentReport.setBackground(new java.awt.Color(51, 255, 204));
        btnPaymentReport.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnPaymentReport.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/report.png"))); // NOI18N
        btnPaymentReport.setText("Payment Report");
        btnPaymentReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPaymentReportActionPerformed(evt);
            }
        });

        btnSearchPayment.setBackground(new java.awt.Color(255, 204, 204));
        btnSearchPayment.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSearchPayment.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/search.png"))); // NOI18N
        btnSearchPayment.setText("Search Payment");
        btnSearchPayment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchPaymentActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnProccessPayment)
                        .addGap(63, 63, 63)
                        .addComponent(btnUpdatePayment)
                        .addGap(58, 58, 58)
                        .addComponent(btnDeletePayment)
                        .addGap(53, 53, 53)
                        .addComponent(btnPaymentReport)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtPaymentID)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtRefNumber, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtAmount, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtPaymentDate, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(240, 240, 240)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel3)
                                        .addComponent(cbSelectApplication, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel8)
                                        .addComponent(txtPaymentNotes)
                                        .addComponent(cbPaymentMethod, 0, 300, Short.MAX_VALUE))
                                    .addComponent(jLabel6)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(btnSearchPayment)))
                        .addGap(355, 355, 355))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtPaymentID, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSearchPayment))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4)
                        .addGap(13, 13, 13)
                        .addComponent(txtPaymentDate, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(txtRefNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(jLabel3)
                        .addGap(12, 12, 12)
                        .addComponent(cbSelectApplication, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(jLabel8)
                        .addGap(18, 18, 18)
                        .addComponent(cbPaymentMethod, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6)
                        .addGap(12, 12, 12)
                        .addComponent(txtPaymentNotes, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(46, 46, 46)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnProccessPayment)
                    .addComponent(btnUpdatePayment)
                    .addComponent(btnDeletePayment)
                    .addComponent(btnPaymentReport))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Payment ID", "Student Name", "Application", "Bursary Amount", "Amount Paid", "Balance", "Payment Date", "Method", "Reference", "Status"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 910, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtBackToMainMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtBackToMainMenuMouseClicked
        // TODO add your handling code here:
        this.setVisible(false);          // Hide current page
        new MainMenuForm().setVisible(true);    // Show next page
    }//GEN-LAST:event_txtBackToMainMenuMouseClicked

    private void btnProccessPaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProccessPaymentActionPerformed
        // TODO add your handling code here:
        // Process Payment button
        if (!validateForm()) {
            return;
        }
        
        try {
            int applicationId = extractIdFromComboBox(cbSelectApplication);
            String paymentDate = txtPaymentDate.getText();
            double amount = Double.parseDouble(txtAmount.getText().trim());
            String paymentMethod = (String) cbPaymentMethod.getSelectedItem();
            String referenceNumber = txtRefNumber.getText().trim();
            String paymentNotes = txtPaymentNotes.getText().trim();
            
            if (applicationId == -1) {
                JOptionPane.showMessageDialog(this, "Please select a valid application");
                return;
            }
            
            // Check if payment exceeds bursary amount
            String checkAmountQuery = "SELECT b.amount_awarded, COALESCE(SUM(p.amount_paid), 0) as total_paid " +
                                   "FROM applications a " +
                                   "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                                   "LEFT JOIN payments p ON a.application_id = p.application_id " +
                                   "WHERE a.application_id = ? " +
                                   "GROUP BY a.application_id";
            
            PreparedStatement pst = connection.prepareStatement(checkAmountQuery);
            pst.setInt(1, applicationId);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                double bursaryAmount = rs.getDouble("amount_awarded");
                double totalPaid = rs.getDouble("total_paid");
                double remainingAmount = bursaryAmount - totalPaid;
                
                if (amount > remainingAmount) {
                    JOptionPane.showMessageDialog(this, 
                        "Payment amount exceeds remaining bursary amount.\n" +
                        "Bursary Amount: R" + bursaryAmount + "\n" +
                        "Already Paid: R" + totalPaid + "\n" +
                        "Remaining: R" + remainingAmount);
                    return;
                }
            }
            
            // Generate reference number if not provided
            if (referenceNumber.isEmpty()) {
                referenceNumber = "REF" + System.currentTimeMillis();
                txtRefNumber.setText(referenceNumber);
            }
            
            String query = "INSERT INTO payments (application_id, payment_date, amount_paid, " +
                         "payment_method, reference_number, payment_notes, status) " +
                         "VALUES (?, ?, ?, ?, ?, ?, 'Completed')";
            
            pst = connection.prepareStatement(query);
            pst.setInt(1, applicationId);
            pst.setString(2, paymentDate);
            pst.setDouble(3, amount);
            pst.setString(4, paymentMethod);
            pst.setString(5, referenceNumber);
            pst.setString(6, paymentNotes);
            
            int rowsAffected = pst.executeUpdate();
            
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Payment processed successfully!");
                clearForm();
                loadPayments();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to process payment");
            }
            
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry") && e.getMessage().contains("reference_number")) {
                JOptionPane.showMessageDialog(this, "Reference number already exists");
            } else {
                JOptionPane.showMessageDialog(this, "Error processing payment: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnProccessPaymentActionPerformed

    private void btnUpdatePaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdatePaymentActionPerformed
    if (txtPaymentID.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please select a payment from the table to update");
        return;
    }
    
    if (!validateForm()) {
        return;
    }
    
    try {
        int paymentId = Integer.parseInt(txtPaymentID.getText().trim());
        int applicationId = extractIdFromComboBox(cbSelectApplication);
        String paymentDate = txtPaymentDate.getText().trim();
        double amount = Double.parseDouble(txtAmount.getText().trim());
        String paymentMethod = (String) cbPaymentMethod.getSelectedItem();
        String referenceNumber = txtRefNumber.getText().trim();
        String paymentNotes = txtPaymentNotes.getText().trim();
        
        if (applicationId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a valid application");
            return;
        }
        
        // Check if payment exceeds bursary amount (excluding current payment)
        String checkAmountQuery = "SELECT b.amount_awarded, " +
                                "(COALESCE(SUM(CASE WHEN p.payment_id != ? THEN p.amount_paid ELSE 0 END), 0)) as other_payments " +
                                "FROM applications a " +
                                "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                                "LEFT JOIN payments p ON a.application_id = p.application_id " +
                                "WHERE a.application_id = ? " +
                                "GROUP BY a.application_id";
        
        PreparedStatement pst = connection.prepareStatement(checkAmountQuery);
        pst.setInt(1, paymentId);
        pst.setInt(2, applicationId);
        ResultSet rs = pst.executeQuery();
        
        if (rs.next()) {
            double bursaryAmount = rs.getDouble("amount_awarded");
            double otherPayments = rs.getDouble("other_payments");
            double remainingAmount = bursaryAmount - otherPayments;
            
            if (amount > remainingAmount) {
                JOptionPane.showMessageDialog(this, 
                    "Updated payment amount exceeds remaining bursary amount.\n" +
                    "Bursary Amount: R" + String.format("%.2f", bursaryAmount) + "\n" +
                    "Other Payments: R" + String.format("%.2f", otherPayments) + "\n" +
                    "Available for this payment: R" + String.format("%.2f", remainingAmount));
                return;
            }
        }
        
        // Generate reference number if empty
        if (referenceNumber.isEmpty()) {
            referenceNumber = "REF" + System.currentTimeMillis();
            txtRefNumber.setText(referenceNumber);
        }
        
        String updateQuery = "UPDATE payments SET application_id = ?, payment_date = ?, amount_paid = ?, " +
                           "payment_method = ?, reference_number = ?, payment_notes = ? " +
                           "WHERE payment_id = ?";
        
        pst = connection.prepareStatement(updateQuery);
        pst.setInt(1, applicationId);
        pst.setString(2, paymentDate);
        pst.setDouble(3, amount);
        pst.setString(4, paymentMethod);
        pst.setString(5, referenceNumber);
        pst.setString(6, paymentNotes);
        pst.setInt(7, paymentId);
        
        int rowsAffected = pst.executeUpdate();
        
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Payment updated successfully!");
            clearForm();
            loadPayments();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update payment. Payment may not exist.");
        }
        
    } catch (SQLException e) {
        if (e.getMessage().contains("Duplicate entry") && e.getMessage().contains("reference_number")) {
            JOptionPane.showMessageDialog(this, "Reference number already exists. Please use a different reference number.");
        } else {
            JOptionPane.showMessageDialog(this, "Error updating payment: " + e.getMessage());
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid payment ID or amount format");
    }
    }//GEN-LAST:event_btnUpdatePaymentActionPerformed

    private void btnDeletePaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeletePaymentActionPerformed
    if (txtPaymentID.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please select a payment from the table to delete");
        return;
    }
    
    try {
        int paymentId = Integer.parseInt(txtPaymentID.getText().trim());
        
        // Get payment details for confirmation
        String getPaymentQuery = "SELECT p.amount_paid, p.payment_date, p.reference_number, " +
                               "CONCAT(s.first_name, ' ', s.last_name) as student_name, b.bursary_name " +
                               "FROM payments p " +
                               "JOIN applications a ON p.application_id = a.application_id " +
                               "JOIN students s ON a.student_id = s.student_id " +
                               "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                               "WHERE p.payment_id = ?";
        
        PreparedStatement pst = connection.prepareStatement(getPaymentQuery);
        pst.setInt(1, paymentId);
        ResultSet rs = pst.executeQuery();
        
        if (rs.next()) {
            String confirmMessage = "Are you sure you want to delete this payment?\n\n" +
                                  "Payment ID: " + paymentId + "\n" +
                                  "Student: " + rs.getString("student_name") + "\n" +
                                  "Bursary: " + rs.getString("bursary_name") + "\n" +
                                  "Amount: R" + String.format("%.2f", rs.getDouble("amount_paid")) + "\n" +
                                  "Date: " + rs.getDate("payment_date") + "\n" +
                                  "Reference: " + rs.getString("reference_number") + "\n\n" +
                                  "This action cannot be undone!";
            
            int confirm = JOptionPane.showConfirmDialog(this, 
                confirmMessage, 
                "Confirm Delete Payment", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
            
            if (confirm == JOptionPane.YES_OPTION) {
                String deleteQuery = "DELETE FROM payments WHERE payment_id = ?";
                pst = connection.prepareStatement(deleteQuery);
                pst.setInt(1, paymentId);
                
                int rowsAffected = pst.executeUpdate();
                
                if (rowsAffected > 0) {
                    JOptionPane.showMessageDialog(this, "Payment deleted successfully!");
                    clearForm();
                    loadPayments();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete payment. Payment may not exist.");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Payment not found with ID: " + paymentId);
        }
        
    } catch (SQLException e) {
        if (e.getMessage().contains("foreign key constraint")) {
            JOptionPane.showMessageDialog(this, 
                "Cannot delete this payment as it is referenced by other records.\n" +
                "Please check for any dependent records first.");
        } else {
            JOptionPane.showMessageDialog(this, "Error deleting payment: " + e.getMessage());
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid payment ID format");
    }
    }//GEN-LAST:event_btnDeletePaymentActionPerformed

    private void btnSearchPaymentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchPaymentActionPerformed
        // TODO add your handling code here
        // Search Payment button
        String searchTerm = JOptionPane.showInputDialog(this, "Enter payment ID, reference number, or student name to search:");
        if (searchTerm != null && !searchTerm.trim().isEmpty()) {
            searchPayments(searchTerm.trim());
        }
    }                                                
    
    private void btnShowAllPaymentsActionPerformed(java.awt.event.ActionEvent evt) {
    loadPayments();
    clearForm();
}

    private void searchPayments(String searchTerm) {
    try {
        tableModel.setRowCount(0);
        
        String query = "SELECT p.payment_id, s.student_id, CONCAT(s.first_name, ' ', s.last_name) as student_name, " +
                     "b.bursary_name, b.amount_awarded, p.amount_paid, " +
                     "(b.amount_awarded - p.amount_paid) as balance, " +
                     "p.payment_date, p.payment_method, p.reference_number, p.status " +
                     "FROM payments p " +
                     "JOIN applications a ON p.application_id = a.application_id " +
                     "JOIN students s ON a.student_id = s.student_id " +
                     "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                     "WHERE p.payment_id = ? OR p.reference_number LIKE ? OR " +
                     "s.first_name LIKE ? OR s.last_name LIKE ? OR " +
                     "CONCAT(s.first_name, ' ', s.last_name) LIKE ? " +
                     "ORDER BY p.payment_date DESC";
        
        PreparedStatement pst = connection.prepareStatement(query);
        
        // Try to parse as integer for payment ID
        try {
            pst.setInt(1, Integer.parseInt(searchTerm));
        } catch (NumberFormatException e) {
            pst.setInt(1, -1);
        }
        
        String likeTerm = "%" + searchTerm + "%";
        pst.setString(2, likeTerm);
        pst.setString(3, likeTerm);
        pst.setString(4, likeTerm);
        pst.setString(5, likeTerm);
        
        ResultSet rs = pst.executeQuery();
        
        boolean found = false;
        while (rs.next()) {
            found = true;
            Object[] row = {
                rs.getInt("payment_id"),
                rs.getString("student_name"),
                rs.getString("bursary_name"),
                rs.getDouble("amount_awarded"),
                rs.getDouble("amount_paid"),
                rs.getDouble("balance"),
                rs.getDate("payment_date"),
                rs.getString("payment_method"),
                rs.getString("reference_number"),
                rs.getString("status")
            };
            tableModel.addRow(row);
        }
        
        if (!found) {
            JOptionPane.showMessageDialog(this, "No payments found for: " + searchTerm);
            loadPayments(); // Reload all payments
        }
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error searching payments: " + e.getMessage());
    }
    }//GEN-LAST:event_btnSearchPaymentActionPerformed

    private void btnPaymentReportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPaymentReportActionPerformed
        // TODO add your handling code here:
        // Payment Report button
        // This could generate a report of all payments
        JOptionPane.showMessageDialog(this, "Payment report generation functionality would be implemented here");
    }//GEN-LAST:event_btnPaymentReportActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {                                     
    int selectedRow = jTable1.getSelectedRow();
    if (selectedRow >= 0) {
        try {
            int paymentId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
            
            String query = "SELECT p.*, a.application_id, s.first_name, s.last_name, b.bursary_name " +
                         "FROM payments p " +
                         "JOIN applications a ON p.application_id = a.application_id " +
                         "JOIN students s ON a.student_id = s.student_id " +
                         "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                         "WHERE p.payment_id = ?";
            
            PreparedStatement pst = connection.prepareStatement(query);
            pst.setInt(1, paymentId);
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                txtPaymentID.setText(rs.getString("payment_id"));
                txtPaymentDate.setText(rs.getString("payment_date"));
                txtAmount.setText(rs.getString("amount_paid"));
                txtRefNumber.setText(rs.getString("reference_number") != null ? rs.getString("reference_number") : "");
                txtPaymentNotes.setText(rs.getString("payment_notes") != null ? rs.getString("payment_notes") : "");
                
                // Set combo boxes
                String applicationInfo = rs.getString("application_id") + " - " + 
                                       rs.getString("first_name") + " " + 
                                       rs.getString("last_name") + " (" + 
                                       rs.getString("bursary_name") + ")";
                
                // Find and select the matching application
                boolean found = false;
                for (int i = 0; i < cbSelectApplication.getItemCount(); i++) {
                    if (cbSelectApplication.getItemAt(i).toString().equals(applicationInfo)) {
                        cbSelectApplication.setSelectedIndex(i);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    // If not found, add it to the combo box
                    cbSelectApplication.addItem(applicationInfo);
                    cbSelectApplication.setSelectedItem(applicationInfo);
                }
                
                cbPaymentMethod.setSelectedItem(rs.getString("payment_method"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading payment details: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error parsing payment ID");
        }
    }
    }
    
    private void loadPayments() {
    try {
        tableModel.setRowCount(0); // Clear existing data
        
        String query = "SELECT p.payment_id, s.student_id, CONCAT(s.first_name, ' ', s.last_name) as student_name, " +
                     "b.bursary_name, b.amount_awarded, p.amount_paid, " +
                     "(b.amount_awarded - p.amount_paid) as balance, " +
                     "p.payment_date, p.payment_method, p.reference_number, p.status " +
                     "FROM payments p " +
                     "JOIN applications a ON p.application_id = a.application_id " +
                     "JOIN students s ON a.student_id = s.student_id " +
                     "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                     "ORDER BY p.payment_date DESC";
        
        PreparedStatement pst = connection.prepareStatement(query);
        ResultSet rs = pst.executeQuery();
        
        while (rs.next()) {
            Object[] row = {
                rs.getInt("payment_id"),
                rs.getString("student_name"),
                rs.getString("bursary_name"),
                rs.getDouble("amount_awarded"),
                rs.getDouble("amount_paid"),
                rs.getDouble("balance"),
                rs.getDate("payment_date"),
                rs.getString("payment_method"),
                rs.getString("reference_number"),
                rs.getString("status")
            };
            tableModel.addRow(row);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error loading payments: " + e.getMessage());
    }
}
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PaymentForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PaymentForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PaymentForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PaymentForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PaymentForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDeletePayment;
    private javax.swing.JButton btnPaymentReport;
    private javax.swing.JButton btnProccessPayment;
    private javax.swing.JButton btnSearchPayment;
    private javax.swing.JButton btnUpdatePayment;
    private javax.swing.JComboBox<String> cbPaymentMethod;
    private javax.swing.JComboBox<String> cbSelectApplication;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtAmount;
    private javax.swing.JLabel txtBackToMainMenu;
    private javax.swing.JTextField txtPaymentDate;
    private javax.swing.JTextField txtPaymentID;
    private javax.swing.JTextField txtPaymentNotes;
    private javax.swing.JTextField txtRefNumber;
    // End of variables declaration//GEN-END:variables
}

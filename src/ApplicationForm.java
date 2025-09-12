import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.text.SimpleDateFormat;
import java.util.Date;
public class ApplicationForm extends javax.swing.JFrame {
private Connection connection;
    private DefaultTableModel tableModel;
    
    /**
     * Creates new form ApplicationForm
     */
    public ApplicationForm() {
        initComponents();
        connection = DatabaseConnection.getConnection();
        initializeForm();
        loadApplications();
        populateComboBoxes();
    }
    
 private void initializeForm() {
    // Set current date
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    txtApplicationDate.setText(dateFormat.format(new Date()));
    
    // Initialize table model
    tableModel = (DefaultTableModel) ApplicationTable.getModel();
    ApplicationTable.setModel(tableModel);
    
    // Add mouse click listener to table - ADD THIS LINE
    ApplicationTable.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent evt) {
            ApplicationTableMouseClicked(evt);
        }
    });
}
    
    private void populateComboBoxes() {
        populateStudentsComboBox();
        populateBursariesComboBox();
        populateStatusComboBox();
    }
    
    private void populateStudentsComboBox() {
        try {
            cbSelectStudent.removeAllItems();
            String query = "SELECT student_id, first_name, last_name, student_number FROM students ORDER BY first_name, last_name";
            PreparedStatement pst = connection.prepareStatement(query);
            ResultSet rs = pst.executeQuery();
            
            while (rs.next()) {
                String studentInfo = rs.getString("student_id") + " - " + 
                                   rs.getString("first_name") + " " + 
                                   rs.getString("last_name") + " (" + 
                                   rs.getString("student_number") + ")";
                cbSelectStudent.addItem(studentInfo);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading students: " + e.getMessage());
        }
    }
    
    private void populateBursariesComboBox() {
        try {
            cbSelectBursary.removeAllItems();
            String query = "SELECT bursary_id, bursary_name, amount_awarded FROM bursaries ORDER BY bursary_name";
            PreparedStatement pst = connection.prepareStatement(query);
            ResultSet rs = pst.executeQuery();
            
            while (rs.next()) {
                String bursaryInfo = rs.getString("bursary_id") + " - " + 
                                   rs.getString("bursary_name") + " (R" + 
                                   rs.getDouble("amount_awarded") + ")";
                cbSelectBursary.addItem(bursaryInfo);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading bursaries: " + e.getMessage());
        }
    }
    
    private void populateStatusComboBox() {
        cbApplicationStatus.removeAllItems();
        cbApplicationStatus.addItem("Pending");
        cbApplicationStatus.addItem("Approved");
        cbApplicationStatus.addItem("Rejected");
        cbApplicationStatus.addItem("Under Review");
    }
    
    private void loadApplications() {
        try {
            tableModel.setRowCount(0); // Clear existing data
            
            String query = "SELECT a.application_id, s.student_id, s.first_name, s.last_name, s.email, " +
                         "b.bursary_name, b.amount_awarded, a.status, a.application_date, " +
                         "a.academic_status_at_application " +
                         "FROM applications a " +
                         "JOIN students s ON a.student_id = s.student_id " +
                         "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                         "ORDER BY a.application_date DESC";
            
            PreparedStatement pst = connection.prepareStatement(query);
            ResultSet rs = pst.executeQuery();
            
            while (rs.next()) {
                Object[] row = {
                    rs.getString("student_id"),
                    rs.getString("first_name") + " " + rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("bursary_name"),
                    rs.getDouble("amount_awarded"),
                    rs.getString("status"),
                    rs.getDate("application_date"),
                    rs.getString("academic_status_at_application")
                };
                tableModel.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading applications: " + e.getMessage());
        }
    }
    
    private void clearForm() {
        txtAppId.setText("");
        cbSelectStudent.setSelectedIndex(0);
        cbSelectBursary.setSelectedIndex(0);
        cbApplicationStatus.setSelectedIndex(0);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        txtApplicationDate.setText(dateFormat.format(new Date()));
    }
    
    private int extractIdFromComboBox(JComboBox<String> comboBox) {
        String selected = (String) comboBox.getSelectedItem();
        if (selected != null && selected.contains("-")) {
            return Integer.parseInt(selected.split(" - ")[0]);
        }
        return -1;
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
        cbSelectStudent = new javax.swing.JComboBox<>();
        cbSelectBursary = new javax.swing.JComboBox<>();
        cbApplicationStatus = new javax.swing.JComboBox<>();
        txtAppId = new javax.swing.JTextField();
        txtApplicationDate = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        btnAddApp = new javax.swing.JButton();
        btnUpdateApp = new javax.swing.JButton();
        btnDeleteApp = new javax.swing.JButton();
        btnSearchApp = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        ApplicationTable = new javax.swing.JTable();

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
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/application.png"))); // NOI18N
        jLabel2.setText("Bursary Application Management");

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

        jPanel2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setText("Select Student");

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Select bursary");

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("Application status");

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setText("Application date");

        cbSelectStudent.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cbSelectStudent.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbSelectBursary.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cbSelectBursary.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbApplicationStatus.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        cbApplicationStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        txtAppId.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N

        txtApplicationDate.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        txtApplicationDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtApplicationDateActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setText("Application Id");

        btnAddApp.setBackground(new java.awt.Color(102, 255, 102));
        btnAddApp.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnAddApp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/Add.png"))); // NOI18N
        btnAddApp.setText("Add application");
        btnAddApp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddAppActionPerformed(evt);
            }
        });

        btnUpdateApp.setBackground(new java.awt.Color(51, 0, 255));
        btnUpdateApp.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnUpdateApp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/edit.png"))); // NOI18N
        btnUpdateApp.setText("Update Application");
        btnUpdateApp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateAppActionPerformed(evt);
            }
        });

        btnDeleteApp.setBackground(new java.awt.Color(255, 0, 0));
        btnDeleteApp.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnDeleteApp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/delete.png"))); // NOI18N
        btnDeleteApp.setText("Delete Application");
        btnDeleteApp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteAppActionPerformed(evt);
            }
        });

        btnSearchApp.setBackground(new java.awt.Color(51, 255, 204));
        btnSearchApp.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnSearchApp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/search.png"))); // NOI18N
        btnSearchApp.setText("Search Application");
        btnSearchApp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchAppActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cbApplicationStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cbSelectStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel7)
                        .addGap(61, 61, 61)
                        .addComponent(txtAppId, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnAddApp, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGap(91, 91, 91)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel6))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbSelectBursary, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtApplicationDate, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnSearchApp)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUpdateApp)
                        .addGap(102, 102, 102)
                        .addComponent(btnDeleteApp)))
                .addContainerGap(61, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtAppId, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearchApp))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbSelectBursary, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbSelectStudent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE))))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbApplicationStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtApplicationDate, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(56, 56, 56)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAddApp)
                    .addComponent(btnUpdateApp)
                    .addComponent(btnDeleteApp))
                .addContainerGap(31, Short.MAX_VALUE))
        );

        ApplicationTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Student ID", "Student Name", "Student Email", "Bursary Name", "Amount", "Status", "Application Date", "Academic Status"
            }
        ));
        jScrollPane1.setViewportView(ApplicationTable);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 282, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtApplicationDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtApplicationDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtApplicationDateActionPerformed

    private void txtBackToMainMenuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtBackToMainMenuMouseClicked
        // TODO add your handling code here:
        this.setVisible(false);          // Hide current page
        new MainMenuForm().setVisible(true);    // Show next page

    }//GEN-LAST:event_txtBackToMainMenuMouseClicked

    private void btnAddAppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddAppActionPerformed
        // TODO add your handling code here:
        try {
            int studentId = extractIdFromComboBox(cbSelectStudent);
            int bursaryId = extractIdFromComboBox(cbSelectBursary);
            String status = (String) cbApplicationStatus.getSelectedItem();
            String applicationDate = txtApplicationDate.getText();
            
            if (studentId == -1 || bursaryId == -1) {
                JOptionPane.showMessageDialog(this, "Please select both student and bursary");
                return;
            }
            
            // Get student's current academic status
            String academicStatusQuery = "SELECT academic_status FROM students WHERE student_id = ?";
            PreparedStatement pst = connection.prepareStatement(academicStatusQuery);
            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();
            
            String academicStatus = "Good Standing";
            if (rs.next()) {
                academicStatus = rs.getString("academic_status");
            }
            
            // Get current academic year (assuming format 2023-2024)
            String academicYear = "2023-2024"; // You might want to make this dynamic
            
            String query = "INSERT INTO applications (student_id, bursary_id, application_date, status, academic_status_at_application, academic_year) " +
                         "VALUES (?, ?, ?, ?, ?, ?)";
            
            pst = connection.prepareStatement(query);
            pst.setInt(1, studentId);
            pst.setInt(2, bursaryId);
            pst.setString(3, applicationDate);
            pst.setString(4, status);
            pst.setString(5, academicStatus);
            pst.setString(6, academicYear);
            
            int rowsAffected = pst.executeUpdate();
            
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Application added successfully!");
                clearForm();
                loadApplications();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add application");
            }
            
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                JOptionPane.showMessageDialog(this, "This student has already applied for this bursary in the current academic year");
            } else {
                JOptionPane.showMessageDialog(this, "Error adding application: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_btnAddAppActionPerformed

    private void btnUpdateAppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateAppActionPerformed
    try {
        String appId = txtAppId.getText().trim();
        if (appId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please click on a table row to select an application to update");
            return;
        }
        
        int studentId = extractIdFromComboBox(cbSelectStudent);
        int bursaryId = extractIdFromComboBox(cbSelectBursary);
        String status = (String) cbApplicationStatus.getSelectedItem();
        String applicationDate = txtApplicationDate.getText();
        
        if (studentId == -1 || bursaryId == -1) {
            JOptionPane.showMessageDialog(this, "Please select both student and bursary");
            return;
        }
        
        String query = "UPDATE applications SET student_id = ?, bursary_id = ?, status = ?, application_date = ? WHERE application_id = ?";
        PreparedStatement pst = connection.prepareStatement(query);
        pst.setInt(1, studentId);
        pst.setInt(2, bursaryId);
        pst.setString(3, status);
        pst.setString(4, applicationDate);
        pst.setInt(5, Integer.parseInt(appId));
        
        int rowsAffected = pst.executeUpdate();
        
        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Application updated successfully!");
            clearForm();
            loadApplications();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update application - Application not found");
        }
        
    } catch (SQLException e) {
        if (e.getMessage().contains("Duplicate entry")) {
            JOptionPane.showMessageDialog(this, "This student has already applied for this bursary");
        } else {
            JOptionPane.showMessageDialog(this, "Error updating application: " + e.getMessage());
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid application ID");
    }
    }//GEN-LAST:event_btnUpdateAppActionPerformed

    private void btnDeleteAppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteAppActionPerformed
    try {
        String appId = txtAppId.getText().trim();
        if (appId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please click on a table row to select an application to delete");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this application?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            String query = "DELETE FROM applications WHERE application_id = ?";
            PreparedStatement pst = connection.prepareStatement(query);
            pst.setInt(1, Integer.parseInt(appId));
            
            int rowsAffected = pst.executeUpdate();
            
            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(this, "Application deleted successfully!");
                clearForm();
                loadApplications();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete application - Application not found");
            }
        }
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error deleting application: " + e.getMessage());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid application ID");
    }
    }//GEN-LAST:event_btnDeleteAppActionPerformed

    private void btnSearchAppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchAppActionPerformed
     String searchTerm = JOptionPane.showInputDialog(this, "Enter student name, email, bursary name, or application ID to search:");
    if (searchTerm != null && !searchTerm.trim().isEmpty()) {
        searchApplications(searchTerm.trim());
    } else {
        // If user cancels or enters empty string, reload all applications
        loadApplications();
    }
    }                                            

    private void searchApplications(String searchTerm) {
    try {
        tableModel.setRowCount(0);
        
        String query = "SELECT a.application_id, s.student_id, s.first_name, s.last_name, s.email, " +
                     "b.bursary_name, b.amount_awarded, a.status, a.application_date, " +
                     "a.academic_status_at_application " +
                     "FROM applications a " +
                     "JOIN students s ON a.student_id = s.student_id " +
                     "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                     "WHERE s.first_name LIKE ? OR s.last_name LIKE ? OR s.email LIKE ? OR " +
                     "b.bursary_name LIKE ? OR a.application_id LIKE ? OR " +
                     "CONCAT(s.first_name, ' ', s.last_name) LIKE ? " +
                     "ORDER BY a.application_date DESC";
        
        PreparedStatement pst = connection.prepareStatement(query);
        String likeTerm = "%" + searchTerm + "%";
        pst.setString(1, likeTerm);  // first_name
        pst.setString(2, likeTerm);  // last_name
        pst.setString(3, likeTerm);  // email
        pst.setString(4, likeTerm);  // bursary_name
        pst.setString(5, likeTerm);  // application_id
        pst.setString(6, likeTerm);  // full name
        
        ResultSet rs = pst.executeQuery();
        
        int resultCount = 0;
        while (rs.next()) {
            Object[] row = {
                rs.getString("student_id"),
                rs.getString("first_name") + " " + rs.getString("last_name"),
                rs.getString("email"),
                rs.getString("bursary_name"),
                rs.getDouble("amount_awarded"),
                rs.getString("status"),
                rs.getDate("application_date"),
                rs.getString("academic_status_at_application")
            };
            tableModel.addRow(row);
            resultCount++;
        }
        
        if (resultCount == 0) {
            JOptionPane.showMessageDialog(this, "No applications found for: '" + searchTerm + "'");
            loadApplications(); // Reload all applications
        } else {
            JOptionPane.showMessageDialog(this, "Found " + resultCount + " application(s) matching: '" + searchTerm + "'");
        }
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error searching applications: " + e.getMessage());
        loadApplications(); // Reload all applications on error
   }
    }//GEN-LAST:event_btnSearchAppActionPerformed
    private void ApplicationTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ApplicationTableMouseClicked
    int selectedRow = ApplicationTable.getSelectedRow();
    if (selectedRow >= 0) {
        try {
            String studentId = tableModel.getValueAt(selectedRow, 0).toString();
            String studentName = tableModel.getValueAt(selectedRow, 1).toString();
            String studentEmail = tableModel.getValueAt(selectedRow, 2).toString();
            String bursaryName = tableModel.getValueAt(selectedRow, 3).toString();
            String status = tableModel.getValueAt(selectedRow, 5).toString();
            String applicationDate = tableModel.getValueAt(selectedRow, 6).toString();
            
            // Get application ID from database
            String query = "SELECT a.application_id " +
                         "FROM applications a " +
                         "JOIN students s ON a.student_id = s.student_id " +
                         "JOIN bursaries b ON a.bursary_id = b.bursary_id " +
                         "WHERE s.student_id = ? AND b.bursary_name = ? AND a.application_date = ?";
            
            PreparedStatement pst = connection.prepareStatement(query);
            pst.setInt(1, Integer.parseInt(studentId));
            pst.setString(2, bursaryName);
            pst.setString(3, applicationDate);
            
            ResultSet rs = pst.executeQuery();
            
            if (rs.next()) {
                // Fill the form fields
                txtAppId.setText(rs.getString("application_id"));
                txtApplicationDate.setText(applicationDate);
                
                // Set combo boxes to match selected row
                setComboBoxSelection(cbSelectStudent, studentId, studentName);
                setComboBoxSelection(cbSelectBursary, bursaryName);
                cbApplicationStatus.setSelectedItem(status);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading application details: " + e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    }//GEN-LAST:event_ApplicationTableMouseClicked
private void setComboBoxSelection(JComboBox<String> comboBox, String searchText) {
    setComboBoxSelection(comboBox, searchText, null);
}

private void setComboBoxSelection(JComboBox<String> comboBox, String searchText, String additionalText) {
    for (int i = 0; i < comboBox.getItemCount(); i++) {
        String item = comboBox.getItemAt(i).toString();
        if (item.contains(searchText) || (additionalText != null && item.contains(additionalText))) {
            comboBox.setSelectedIndex(i);
            break;
        }
    }
}
    private void cbSelectStudentActionPerformed(java.awt.event.ActionEvent evt) {                                                
        // TODO add your handling code here:
    }
    private void showAllApplications() {
    loadApplications();
    clearForm();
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
            java.util.logging.Logger.getLogger(ApplicationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ApplicationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ApplicationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ApplicationForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ApplicationForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable ApplicationTable;
    private javax.swing.JButton btnAddApp;
    private javax.swing.JButton btnDeleteApp;
    private javax.swing.JButton btnSearchApp;
    private javax.swing.JButton btnUpdateApp;
    private javax.swing.JComboBox<String> cbApplicationStatus;
    private javax.swing.JComboBox<String> cbSelectBursary;
    private javax.swing.JComboBox<String> cbSelectStudent;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtAppId;
    private javax.swing.JTextField txtApplicationDate;
    private javax.swing.JLabel txtBackToMainMenu;
    // End of variables declaration//GEN-END:variables
}

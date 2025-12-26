package admin;

import app.LoginPage;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import utilities.DBConnection;

public class ManageNotices extends javax.swing.JFrame {

    private static Connection con = DBConnection.getConnection();
    private static Statement stmt = null;
    private static ResultSet rs = null;
    private static int rows = 0;
    private DefaultTableModel table_model = null;

    
    public ManageNotices() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        table_model = (DefaultTableModel) notices_table.getModel();
        clearTable();
        setRecordsToTable();
    }

    private void clearTable(){
        table_model.setRowCount(0);
    }
    
    private void setRecordsToTable(){
        try{
            String query = "select * from notices";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            while(rs.next()){
                Object [] obj = {rs.getString("notice_id"), rs.getString("title"), rs.getString("target")};
                table_model.addRow(obj);
            }
        }
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
        }
    }
    
    private void clear(){
        title_txt.setText("");
        message_txt.setText("");
        target_combobox.setSelectedItem("All");
        title_txt.setEditable(true);
        message_txt.setEditable(true);
        target_combobox.setEnabled(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        title_txt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        message_txt = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        target_combobox = new javax.swing.JComboBox<>();
        save_btn = new javax.swing.JButton();
        delete_btn = new javax.swing.JButton();
        back_btn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        notices_table = new javax.swing.JTable();
        clear_btn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        managestudents_label = new javax.swing.JLabel();
        manageteachers_lablel = new javax.swing.JLabel();
        exit_label = new javax.swing.JLabel();
        logout_label = new javax.swing.JLabel();
        manageclass_btn = new javax.swing.JLabel();
        managnotices_label = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        jLabel1.setText("Manage Notices");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel2.setText("Title:");

        title_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel3.setText("Message:");

        message_txt.setColumns(20);
        message_txt.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        message_txt.setRows(5);
        jScrollPane1.setViewportView(message_txt);

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel4.setText("Target:");

        target_combobox.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        target_combobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Teachers", "Students" }));

        save_btn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        save_btn.setText("Save");
        save_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                save_btnActionPerformed(evt);
            }
        });

        delete_btn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        delete_btn.setText("Delete");
        delete_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete_btnActionPerformed(evt);
            }
        });

        back_btn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        back_btn.setText("Back");
        back_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back_btnActionPerformed(evt);
            }
        });

        notices_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Notice Id", "Title", "Target"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        notices_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                notices_tableMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(notices_table);

        clear_btn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        clear_btn.setText("Clear");
        clear_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(374, 374, 374)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(184, 184, 184)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(194, 194, 194)
                        .addComponent(save_btn)))
                .addGap(35, 35, 35)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(delete_btn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(clear_btn)
                        .addGap(18, 18, 18)
                        .addComponent(back_btn))
                    .addComponent(title_txt)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(target_combobox, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 99, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(jLabel1)
                .addGap(97, 97, 97)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(title_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(38, 38, 38)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(53, 53, 53)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(target_combobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(79, 79, 79)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(save_btn)
                            .addComponent(delete_btn)
                            .addComponent(back_btn)
                            .addComponent(clear_btn)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(117, Short.MAX_VALUE))
        );

        managestudents_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/adminimages/managestudent.png"))); // NOI18N
        managestudents_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                managestudents_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                managestudents_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                managestudents_labelMouseExited(evt);
            }
        });

        manageteachers_lablel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/adminimages/manageteacher.png"))); // NOI18N
        manageteachers_lablel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                manageteachers_lablelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                manageteachers_lablelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                manageteachers_lablelMouseExited(evt);
            }
        });

        exit_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/adminimages/exitbutton.png"))); // NOI18N
        exit_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                exit_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exit_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                exit_labelMouseExited(evt);
            }
        });

        logout_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/adminimages/logoutbutton.png"))); // NOI18N
        logout_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logout_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logout_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logout_labelMouseExited(evt);
            }
        });

        manageclass_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/adminimages/manageclass.png"))); // NOI18N
        manageclass_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                manageclass_btnMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                manageclass_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                manageclass_btnMouseExited(evt);
            }
        });

        managnotices_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/adminimages/managenotices.png"))); // NOI18N
        managnotices_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                managnotices_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                managnotices_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                managnotices_labelMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(managestudents_label)
                            .addComponent(manageteachers_lablel)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(managnotices_label)
                            .addComponent(manageclass_btn)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(103, 103, 103)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(exit_label))
                            .addComponent(logout_label))))
                .addContainerGap(67, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(123, 123, 123)
                .addComponent(manageteachers_lablel)
                .addGap(74, 74, 74)
                .addComponent(managestudents_label)
                .addGap(74, 74, 74)
                .addComponent(manageclass_btn)
                .addGap(74, 74, 74)
                .addComponent(managnotices_label)
                .addGap(74, 74, 74)
                .addComponent(logout_label)
                .addGap(74, 74, 74)
                .addComponent(exit_label)
                .addContainerGap(120, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(151, 151, 151)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(204, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(176, 176, 176)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(270, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void save_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_save_btnActionPerformed
        if(title_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Notice Title!");
        }
        else if(message_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Notice Message!");
        }
        else{
            try{
                String query = "insert into notices (title, message, target) values ('"+ title_txt.getText() +"', '"+ message_txt.getText() +"', '"+ target_combobox.getSelectedItem() +"')";           
                stmt = con.createStatement();
                rows = stmt.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Notice Sent Successfully!");
                clear();
                clearTable();
                setRecordsToTable();
            }
            catch(SQLException s){
                JOptionPane.showMessageDialog(null, s.getMessage());
            }
        }
    }//GEN-LAST:event_save_btnActionPerformed

    private void notices_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_notices_tableMouseClicked
        int index = notices_table.getSelectedRow();
        TableModel model = notices_table.getModel();
        try{
            title_txt.setEditable(false);
            message_txt.setEditable(false);
            target_combobox.setEnabled(false);
            String query = "select * from notices where notice_id = '"+ Integer.parseInt((String) model.getValueAt(index, 0)) +"'";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            if(rs.next()){
                title_txt.setText(rs.getString("title"));
                message_txt.setText(rs.getString("message"));
                target_combobox.setSelectedItem(rs.getString("target"));
            }
        }
            
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
        }
    }//GEN-LAST:event_notices_tableMouseClicked

    private void clear_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear_btnActionPerformed
        clear();
    }//GEN-LAST:event_clear_btnActionPerformed

    private void delete_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete_btnActionPerformed
        int index = notices_table.getSelectedRow();
        TableModel model = notices_table.getModel();
        String title = title_txt.getText();
        String id = model.getValueAt(index, 0).toString();
        int yn = JOptionPane.showConfirmDialog(null, "Do you want to Delete "+ title +" Notice!", "Select", JOptionPane.YES_NO_OPTION);
        if(yn == 0){
            try{
                String query = "delete from notices where notice_id = '"+ id +"'";
                stmt = con.createStatement();
                rows = 0;
                rows = stmt.executeUpdate(query);
                if(rows != 0){
                    JOptionPane.showMessageDialog(null, "Notice Deleted Successfully!");
                    clear();
                    clearTable();
                    setRecordsToTable();
                }                
            }
            catch(SQLException s){
                JOptionPane.showMessageDialog(null, s.getMessage());
            }
        }
    }//GEN-LAST:event_delete_btnActionPerformed

    private void back_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back_btnActionPerformed
        new AdminHomePage().setVisible(true);
        dispose();
    }//GEN-LAST:event_back_btnActionPerformed

    private void managestudents_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managestudents_labelMouseClicked
        new ManageStudents().setVisible(true);
        dispose();
    }//GEN-LAST:event_managestudents_labelMouseClicked

    private void managestudents_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managestudents_labelMouseEntered
        managestudents_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/managestudent1.png")));
    }//GEN-LAST:event_managestudents_labelMouseEntered

    private void managestudents_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managestudents_labelMouseExited
        managestudents_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/managestudent.png")));
    }//GEN-LAST:event_managestudents_labelMouseExited

    private void manageteachers_lablelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageteachers_lablelMouseClicked
        new ManageTeachers().setVisible(true);
        disable();
        //        dispose();
    }//GEN-LAST:event_manageteachers_lablelMouseClicked

    private void manageteachers_lablelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageteachers_lablelMouseEntered
        manageteachers_lablel.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/manageteacher1.png")));
    }//GEN-LAST:event_manageteachers_lablelMouseEntered

    private void manageteachers_lablelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageteachers_lablelMouseExited
        manageteachers_lablel.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/manageteacher.png")));
    }//GEN-LAST:event_manageteachers_lablelMouseExited

    private void exit_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseClicked
        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Exit Application?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            System.exit(0);
        }
    }//GEN-LAST:event_exit_labelMouseClicked

    private void exit_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseEntered
        exit_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/exitbutton1.png")));
    }//GEN-LAST:event_exit_labelMouseEntered

    private void exit_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseExited
        exit_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/exitbutton.png")));
    }//GEN-LAST:event_exit_labelMouseExited

    private void logout_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseClicked
        new LoginPage().setVisible(true);
        dispose();
    }//GEN-LAST:event_logout_labelMouseClicked

    private void logout_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseEntered
        logout_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/logoutbutton1.png")));
    }//GEN-LAST:event_logout_labelMouseEntered

    private void logout_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseExited
        logout_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/logoutbutton.png")));
    }//GEN-LAST:event_logout_labelMouseExited

    private void manageclass_btnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageclass_btnMouseClicked
        new ManageClasses().setVisible(true);
        dispose();
    }//GEN-LAST:event_manageclass_btnMouseClicked

    private void manageclass_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageclass_btnMouseEntered
        manageclass_btn.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/manageclass1.png")));
    }//GEN-LAST:event_manageclass_btnMouseEntered

    private void manageclass_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageclass_btnMouseExited
        manageclass_btn.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/manageclass.png")));
    }//GEN-LAST:event_manageclass_btnMouseExited

    private void managnotices_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managnotices_labelMouseClicked
        new ManageNotices().setVisible(true);
        dispose();
    }//GEN-LAST:event_managnotices_labelMouseClicked

    private void managnotices_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managnotices_labelMouseEntered
        managnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/managenotices1.png")));
    }//GEN-LAST:event_managnotices_labelMouseEntered

    private void managnotices_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managnotices_labelMouseExited
        managnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/managenotices.png")));
    }//GEN-LAST:event_managnotices_labelMouseExited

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
            java.util.logging.Logger.getLogger(ManageNotices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ManageNotices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ManageNotices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ManageNotices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ManageNotices().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back_btn;
    private javax.swing.JButton clear_btn;
    private javax.swing.JButton delete_btn;
    private javax.swing.JLabel exit_label;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel logout_label;
    private javax.swing.JLabel manageclass_btn;
    private javax.swing.JLabel managestudents_label;
    private javax.swing.JLabel manageteachers_lablel;
    private javax.swing.JLabel managnotices_label;
    private javax.swing.JTextArea message_txt;
    private javax.swing.JTable notices_table;
    private javax.swing.JButton save_btn;
    private javax.swing.JComboBox<String> target_combobox;
    private javax.swing.JTextField title_txt;
    // End of variables declaration//GEN-END:variables
}

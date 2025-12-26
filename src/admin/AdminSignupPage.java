package admin;

import app.*;
import java.awt.Color;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import utilities.DBConnection;

public class AdminSignupPage extends javax.swing.JFrame {

    private static Connection con = DBConnection.getConnection();
    private static Statement stmt = null;
    private static ResultSet rs = null;
    private static int rows = 0;
    
    public AdminSignupPage() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(MAXIMIZED_BOTH);
        jPanel1.setBackground(new Color(0, 0, 0, 0));
        jPanel1.setOpaque(false);
    }
    
    public boolean insertData(){
        try{
            String query = "insert into admin(name, email, password) values('"+ name_txt.getText() +"', '"+ emailid_txt.getText() +"', '"+ password_txt.getText() +"')"; 
            String squery = "insert into users(user_id, name, email, password, role) values('"+ emailid_txt.getText() +"', '"+ name_txt.getText() +"', '"+ emailid_txt.getText() +"', '"+ password_txt.getText() +"', 'admin')";
            stmt = con.createStatement();
            rows = stmt.executeUpdate(query);
            int r = 0; 
            r = stmt.executeUpdate(squery);
            if(rows != 0 && r != 0){
                return true;
            }
            else
                return false;
        }
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s.getMessage());
        }
        return false;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        name_txt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        emailid_txt = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        save_btn = new javax.swing.JButton();
        clear_btn = new javax.swing.JButton();
        password_txt = new javax.swing.JPasswordField();
        showpassword_checkbox = new javax.swing.JCheckBox();
        exit_btn = new javax.swing.JButton();
        login_btn = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        passkey_txt = new javax.swing.JTextField();
        save_btn1 = new javax.swing.JButton();
        adminbutton_label = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setText("Enter Passkey:");

        name_txt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        name_txt.setEnabled(false);

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setText("Enter Email ID:");
        jLabel3.setPreferredSize(new java.awt.Dimension(125, 25));

        emailid_txt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        emailid_txt.setEnabled(false);

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel6.setText("Enter Password:");
        jLabel6.setPreferredSize(new java.awt.Dimension(125, 25));

        save_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        save_btn.setText("Save");
        save_btn.setEnabled(false);
        save_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                save_btnActionPerformed(evt);
            }
        });

        clear_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        clear_btn.setText("Clear");
        clear_btn.setEnabled(false);
        clear_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear_btnActionPerformed(evt);
            }
        });

        password_txt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        password_txt.setEnabled(false);

        showpassword_checkbox.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        showpassword_checkbox.setText("Show Password");
        showpassword_checkbox.setEnabled(false);
        showpassword_checkbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpassword_checkboxActionPerformed(evt);
            }
        });

        exit_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        exit_btn.setText("Exit");
        exit_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exit_btnActionPerformed(evt);
            }
        });

        login_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        login_btn.setText("Login");
        login_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                login_btnActionPerformed(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setText("Enter Name:");

        passkey_txt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N

        save_btn1.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        save_btn1.setText("Submit");
        save_btn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                save_btn1ActionPerformed(evt);
            }
        });

        adminbutton_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/adminimages/adminsignup.png"))); // NOI18N
        adminbutton_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                adminbutton_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                adminbutton_labelMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(name_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(emailid_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(password_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(7, 7, 7)
                        .addComponent(showpassword_checkbox, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(117, 117, 117)
                        .addComponent(save_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)
                        .addComponent(clear_btn)
                        .addGap(38, 38, 38)
                        .addComponent(login_btn)
                        .addGap(29, 29, 29)
                        .addComponent(exit_btn))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(adminbutton_label)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(passkey_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(19, 19, 19)
                                .addComponent(save_btn1, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(10, 10, 10))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(adminbutton_label)
                .addGap(78, 78, 78)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(passkey_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(save_btn1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(name_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailid_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(password_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(showpassword_checkbox, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(106, 106, 106)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(clear_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(save_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(login_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(exit_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(4, 4, 4))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 180, 810, 580));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void showpassword_checkboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpassword_checkboxActionPerformed
        if(showpassword_checkbox.isSelected())
            password_txt.setEchoChar((char)0);
        else
            password_txt.setEchoChar('*');
    }//GEN-LAST:event_showpassword_checkboxActionPerformed

    private void clear_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear_btnActionPerformed
        name_txt.setText("");
        emailid_txt.setText("");
        password_txt.setText("");
        
    }//GEN-LAST:event_clear_btnActionPerformed

    private void save_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_save_btnActionPerformed
        if(name_txt.getText().equals(""))
            JOptionPane.showMessageDialog(null, "Please Enter Name");
        else if(emailid_txt.getText().equals(""))
            JOptionPane.showMessageDialog(null, "Please Enter UserID");              
        else if(password_txt.getText().equals(""))
            JOptionPane.showMessageDialog(null, "Please Enter Password");
        else{
            if(insertData()){
                JOptionPane.showMessageDialog(null, "Admin Registered Successfully!");
                    new LoginPage().setVisible(true);
                    dispose();
            }
            else
                JOptionPane.showMessageDialog(null, "Admin Already Exist on this Email Id !");
        }
    }//GEN-LAST:event_save_btnActionPerformed

    private void exit_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exit_btnActionPerformed
        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Exit Application?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            System.exit(0);
        }
    }//GEN-LAST:event_exit_btnActionPerformed

    private void login_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_login_btnActionPerformed
        new LoginPage().setVisible(true);
        jPanel1.setVisible(false);
    }//GEN-LAST:event_login_btnActionPerformed

    private void adminbutton_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adminbutton_labelMouseEntered
        adminbutton_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/adminsignup1.png")));
    }//GEN-LAST:event_adminbutton_labelMouseEntered

    private void adminbutton_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_adminbutton_labelMouseExited
        adminbutton_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/adminsignup.png")));
    }//GEN-LAST:event_adminbutton_labelMouseExited

    private void save_btn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_save_btn1ActionPerformed
        if(passkey_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Passkey!");
        }
        else{
            emailid_txt.setEnabled(true);
            name_txt.setEnabled(true);
            password_txt.setEnabled(true);
            showpassword_checkbox.setEnabled(true);
            save_btn.setEnabled(true);
            clear_btn.setEnabled(true);
            login_btn.setEnabled(true);
            exit_btn.setEnabled(true);
        }
    }//GEN-LAST:event_save_btn1ActionPerformed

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
            java.util.logging.Logger.getLogger(AdminSignupPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminSignupPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminSignupPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminSignupPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminSignupPage().setVisible(true);
            }
        });
    }
  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel adminbutton_label;
    private javax.swing.JButton clear_btn;
    private javax.swing.JTextField emailid_txt;
    private javax.swing.JButton exit_btn;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton login_btn;
    private javax.swing.JTextField name_txt;
    private javax.swing.JTextField passkey_txt;
    private javax.swing.JPasswordField password_txt;
    private javax.swing.JButton save_btn;
    private javax.swing.JButton save_btn1;
    private javax.swing.JCheckBox showpassword_checkbox;
    // End of variables declaration//GEN-END:variables
}

package app;

import admin.AdminHomePage;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import utilities.DBConnection;

public class LoginPage extends javax.swing.JFrame {

    private static final Connection con = DBConnection.getConnection();
    private static Statement stmt = null;
    private static ResultSet rs = null;
    public static String email = null;
    private String query = null;
    private String role = null;
    public static String name = null;
    public static String student_id = null;
    
    public LoginPage() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        login_panel.setVisible(false);
    }

    public boolean userExist(String query){
        if(emailid_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Please Enter Email!");
        }
        else if(password_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Please Enter Password!");
        }
        else{
            try {
                stmt = con.createStatement();
                rs = stmt.executeQuery(query);
                if(rs.next()){
                    return true;
                }
                else{
                    return false;
                }
            } catch (SQLException s) {
                JOptionPane.showMessageDialog(null, s);
            }
            return false;
        }
        return false;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        login_panel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        emailid_txt = new javax.swing.JTextField();
        password_txt = new javax.swing.JPasswordField();
        login_btn = new javax.swing.JButton();
        back_btn = new javax.swing.JButton();
        forgotpassword_btn = new javax.swing.JButton();
        signup_btn = new javax.swing.JButton();
        userlogin_label = new javax.swing.JLabel();
        showpassword_checkbox = new javax.swing.JCheckBox();
        header_panel = new javax.swing.JPanel();
        exit_label = new javax.swing.JLabel();
        userlogin_label1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1920, 1080));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel4.setText("Enter UserId:");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel3.setText("Enter Password:");

        emailid_txt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N

        password_txt.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N

        login_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        login_btn.setText("Login");
        login_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                login_btnActionPerformed(evt);
            }
        });

        back_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        back_btn.setText("Back");
        back_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back_btnActionPerformed(evt);
            }
        });

        forgotpassword_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        forgotpassword_btn.setText("Forgot Password?");
        forgotpassword_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                forgotpassword_btnActionPerformed(evt);
            }
        });

        signup_btn.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        signup_btn.setText("Signup");
        signup_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signup_btnActionPerformed(evt);
            }
        });

        userlogin_label.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        userlogin_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/appimages/userlogin.png"))); // NOI18N
        userlogin_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                userlogin_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                userlogin_labelMouseExited(evt);
            }
        });

        showpassword_checkbox.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        showpassword_checkbox.setText("Show Password");
        showpassword_checkbox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpassword_checkboxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout login_panelLayout = new javax.swing.GroupLayout(login_panel);
        login_panel.setLayout(login_panelLayout);
        login_panelLayout.setHorizontalGroup(
            login_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, login_panelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(login_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(login_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(login_panelLayout.createSequentialGroup()
                        .addComponent(password_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(showpassword_checkbox, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(emailid_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 386, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(233, 233, 233))
            .addGroup(login_panelLayout.createSequentialGroup()
                .addGroup(login_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(login_panelLayout.createSequentialGroup()
                        .addGap(159, 159, 159)
                        .addComponent(login_btn)
                        .addGap(105, 105, 105)
                        .addComponent(signup_btn))
                    .addGroup(login_panelLayout.createSequentialGroup()
                        .addGap(111, 111, 111)
                        .addComponent(forgotpassword_btn)
                        .addGap(102, 102, 102)
                        .addComponent(back_btn))
                    .addGroup(login_panelLayout.createSequentialGroup()
                        .addGap(244, 244, 244)
                        .addComponent(userlogin_label)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        login_panelLayout.setVerticalGroup(
            login_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(login_panelLayout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(userlogin_label)
                .addGap(102, 102, 102)
                .addGroup(login_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailid_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(login_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(password_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(showpassword_checkbox, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(45, 45, 45)
                .addGroup(login_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(login_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(signup_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(login_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(forgotpassword_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(back_btn))
                .addContainerGap(72, Short.MAX_VALUE))
        );

        getContentPane().add(login_panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(607, 301, 740, -1));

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

        userlogin_label1.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        userlogin_label1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/appimages/userlogin.png"))); // NOI18N
        userlogin_label1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                userlogin_label1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                userlogin_label1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                userlogin_label1MouseExited(evt);
            }
        });

        javax.swing.GroupLayout header_panelLayout = new javax.swing.GroupLayout(header_panel);
        header_panel.setLayout(header_panelLayout);
        header_panelLayout.setHorizontalGroup(
            header_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, header_panelLayout.createSequentialGroup()
                .addGap(352, 352, 352)
                .addComponent(userlogin_label1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 636, Short.MAX_VALUE)
                .addComponent(exit_label)
                .addGap(385, 385, 385))
        );
        header_panelLayout.setVerticalGroup(
            header_panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, header_panelLayout.createSequentialGroup()
                .addContainerGap(53, Short.MAX_VALUE)
                .addComponent(exit_label)
                .addGap(48, 48, 48))
            .addGroup(header_panelLayout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(userlogin_label1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(header_panel, new org.netbeans.lib.awtextra.AbsoluteConstraints(114, 28, -1, -1));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void login_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_login_btnActionPerformed

        if(emailid_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Please Enter UserID!");
        }
        else if(password_txt.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Please Enter Password!");
        }
        else{
            try {
                query = "SELECT * FROM users WHERE user_id = '" + emailid_txt.getText() + "' and password = '" + password_txt.getText() + "'";
                stmt = con.createStatement();
                rs = stmt.executeQuery(query);
                if(rs.next()){
                    role = rs.getString("role");
                }
                else{
                    JOptionPane.showMessageDialog(null, "Wrong Id Password!");
                    return;
                }
                if(role.equals("admin")){
                    new AdminHomePage().setVisible(true);
                    dispose();
                }
                else if(role.equals("student")){
                    student_id = rs.getString("user_id");
                    new student.StudentHomePage().setVisible(true);
                    dispose();
                }
                else{
                    name = rs.getString("name");
                    new teacher.TeacherHomePage().setVisible(true);
                    dispose();
                }
            } catch (SQLException s) {
                JOptionPane.showMessageDialog(null, s);
            }
            
        }
    }//GEN-LAST:event_login_btnActionPerformed

    private void back_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back_btnActionPerformed
//        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Exit Application?", "Select", JOptionPane.YES_NO_OPTION);
//        if(no == 0){
//            System.exit(0);
//        }
        
        login_panel.setVisible(false);
        header_panel.setVisible(true);
    }//GEN-LAST:event_back_btnActionPerformed

    private void forgotpassword_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_forgotpassword_btnActionPerformed
//        new ForgotPassword().setVisible(true);
        
    }//GEN-LAST:event_forgotpassword_btnActionPerformed

    private void signup_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signup_btnActionPerformed
        new admin.AdminSignupPage().setVisible(true);
        dispose();
    }//GEN-LAST:event_signup_btnActionPerformed

    private void showpassword_checkboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpassword_checkboxActionPerformed
        if(showpassword_checkbox.isSelected())
        password_txt.setEchoChar((char)0);
        else
        password_txt.setEchoChar('*');
    }//GEN-LAST:event_showpassword_checkboxActionPerformed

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

    private void userlogin_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userlogin_labelMouseEntered
        userlogin_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/appimages/userlogin1.png")));
    }//GEN-LAST:event_userlogin_labelMouseEntered

    private void userlogin_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userlogin_labelMouseExited
        userlogin_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/appimages/userlogin.png")));
    }//GEN-LAST:event_userlogin_labelMouseExited

    private void userlogin_label1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userlogin_label1MouseEntered
        userlogin_label1.setIcon(new ImageIcon(getClass().getResource("/projectimages/appimages/userlogin1.png")));
    }//GEN-LAST:event_userlogin_label1MouseEntered

    private void userlogin_label1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userlogin_label1MouseExited
        userlogin_label1.setIcon(new ImageIcon(getClass().getResource("/projectimages/appimages/userlogin.png")));
    }//GEN-LAST:event_userlogin_label1MouseExited

    private void userlogin_label1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userlogin_label1MouseClicked
        login_panel.setVisible(true);
        header_panel.setVisible(false);
    }//GEN-LAST:event_userlogin_label1MouseClicked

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
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LoginPage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginPage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back_btn;
    private javax.swing.JTextField emailid_txt;
    private javax.swing.JLabel exit_label;
    private javax.swing.JButton forgotpassword_btn;
    private javax.swing.JPanel header_panel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JButton login_btn;
    private javax.swing.JPanel login_panel;
    private javax.swing.JPasswordField password_txt;
    private javax.swing.JCheckBox showpassword_checkbox;
    private javax.swing.JButton signup_btn;
    private javax.swing.JLabel userlogin_label;
    private javax.swing.JLabel userlogin_label1;
    // End of variables declaration//GEN-END:variables
}

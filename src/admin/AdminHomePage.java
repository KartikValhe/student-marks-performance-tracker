package admin;

import app.LoginPage;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class AdminHomePage extends javax.swing.JFrame {

    public AdminHomePage() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        managestudents_label = new javax.swing.JLabel();
        manageteachers_lablel = new javax.swing.JLabel();
        exit_label = new javax.swing.JLabel();
        logout_label = new javax.swing.JLabel();
        manageclass_btn = new javax.swing.JLabel();
        managnotices_label = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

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
                .addContainerGap(1635, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(201, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void manageteachers_lablelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageteachers_lablelMouseEntered
        manageteachers_lablel.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/manageteacher1.png")));
    }//GEN-LAST:event_manageteachers_lablelMouseEntered

    private void manageteachers_lablelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageteachers_lablelMouseExited
        manageteachers_lablel.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/manageteacher.png")));
    }//GEN-LAST:event_manageteachers_lablelMouseExited

    private void managestudents_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managestudents_labelMouseEntered
        managestudents_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/managestudent1.png")));
    }//GEN-LAST:event_managestudents_labelMouseEntered

    private void managestudents_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managestudents_labelMouseExited
        managestudents_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/managestudent.png")));
    }//GEN-LAST:event_managestudents_labelMouseExited

    private void exit_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseEntered
        exit_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/exitbutton1.png")));
    }//GEN-LAST:event_exit_labelMouseEntered

    private void exit_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseExited
        exit_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/exitbutton.png")));
    }//GEN-LAST:event_exit_labelMouseExited

    private void exit_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseClicked
        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Exit Application?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            System.exit(0);
        }
    }//GEN-LAST:event_exit_labelMouseClicked

    private void logout_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseEntered
        logout_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/logoutbutton1.png")));
    }//GEN-LAST:event_logout_labelMouseEntered

    private void logout_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseExited
        logout_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/logoutbutton.png")));
    }//GEN-LAST:event_logout_labelMouseExited

    private void logout_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseClicked
        new LoginPage().setVisible(true);
        dispose();
    }//GEN-LAST:event_logout_labelMouseClicked

    private void manageteachers_lablelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageteachers_lablelMouseClicked
        new ManageTeachers().setVisible(true);
        disable();
//        dispose();
    }//GEN-LAST:event_manageteachers_lablelMouseClicked

    private void managestudents_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managestudents_labelMouseClicked
        new ManageStudents().setVisible(true);
        dispose();
    }//GEN-LAST:event_managestudents_labelMouseClicked

    private void manageclass_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageclass_btnMouseEntered
        manageclass_btn.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/manageclass1.png")));

    }//GEN-LAST:event_manageclass_btnMouseEntered

    private void manageclass_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageclass_btnMouseExited
        manageclass_btn.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/manageclass.png")));
    }//GEN-LAST:event_manageclass_btnMouseExited

    private void manageclass_btnMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_manageclass_btnMouseClicked
        new ManageClasses().setVisible(true);
        dispose();
    }//GEN-LAST:event_manageclass_btnMouseClicked

    private void managnotices_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managnotices_labelMouseEntered
        managnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/managenotices1.png")));
    }//GEN-LAST:event_managnotices_labelMouseEntered

    private void managnotices_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managnotices_labelMouseExited
        managnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/adminimages/managenotices.png")));
    }//GEN-LAST:event_managnotices_labelMouseExited

    private void managnotices_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_managnotices_labelMouseClicked
        new ManageNotices().setVisible(true);
        dispose();
    }//GEN-LAST:event_managnotices_labelMouseClicked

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
            java.util.logging.Logger.getLogger(AdminHomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminHomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminHomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminHomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminHomePage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel exit_label;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel logout_label;
    private javax.swing.JLabel manageclass_btn;
    private javax.swing.JLabel managestudents_label;
    private javax.swing.JLabel manageteachers_lablel;
    private javax.swing.JLabel managnotices_label;
    // End of variables declaration//GEN-END:variables
}

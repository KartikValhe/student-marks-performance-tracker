package teacher;

import app.LoginPage;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class TeacherHomePage extends javax.swing.JFrame {
    
    private String wlc_msg = null;
    
    public TeacherHomePage() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        wlc_msg = "Welcome Prof. " + LoginPage.name + "!";
        welcomemsg_label.setText(wlc_msg);

    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        welcomemsg_label = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        marksentry_label = new javax.swing.JLabel();
        viewstudentlist_label = new javax.swing.JLabel();
        exit_label = new javax.swing.JLabel();
        logout_label = new javax.swing.JLabel();
        studentresult_label = new javax.swing.JLabel();
        viewnotices_label = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1920, 1080));
        setUndecorated(true);

        welcomemsg_label.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N

        marksentry_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/teacherimages/marksentry.png"))); // NOI18N
        marksentry_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                marksentry_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                marksentry_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                marksentry_labelMouseExited(evt);
            }
        });

        viewstudentlist_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/teacherimages/viewstudents.png"))); // NOI18N
        viewstudentlist_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewstudentlist_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewstudentlist_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewstudentlist_labelMouseExited(evt);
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

        studentresult_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/teacherimages/studentresult.png"))); // NOI18N
        studentresult_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                studentresult_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                studentresult_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                studentresult_labelMouseExited(evt);
            }
        });

        viewnotices_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/teacherimages/viewnotices.png"))); // NOI18N
        viewnotices_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewnotices_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewnotices_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewnotices_labelMouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(viewstudentlist_label))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(marksentry_label))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(studentresult_label))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(viewnotices_label))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(logout_label)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(exit_label)))))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(123, 123, 123)
                .addComponent(viewstudentlist_label)
                .addGap(69, 69, 69)
                .addComponent(marksentry_label)
                .addGap(70, 70, 70)
                .addComponent(studentresult_label)
                .addGap(74, 74, 74)
                .addComponent(viewnotices_label)
                .addGap(73, 73, 73)
                .addComponent(logout_label)
                .addGap(73, 73, 73)
                .addComponent(exit_label)
                .addContainerGap(63, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(103, 103, 103)
                .addComponent(welcomemsg_label, javax.swing.GroupLayout.PREFERRED_SIZE, 1252, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(160, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(welcomemsg_label, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(146, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void exit_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseClicked
        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Exit Application?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            System.exit(0);
        }
    }//GEN-LAST:event_exit_labelMouseClicked

    private void exit_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseEntered
        exit_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/exitbutton1.png")));
    }//GEN-LAST:event_exit_labelMouseEntered

    private void exit_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseExited
        exit_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/exitbutton.png")));
    }//GEN-LAST:event_exit_labelMouseExited

    private void logout_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseClicked
        new LoginPage().setVisible(true);
        dispose();
    }//GEN-LAST:event_logout_labelMouseClicked

    private void logout_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseEntered
        logout_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/logoutbutton1.png")));
    }//GEN-LAST:event_logout_labelMouseEntered

    private void logout_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseExited
        logout_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/logoutbutton.png")));
    }//GEN-LAST:event_logout_labelMouseExited

    private void viewnotices_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_labelMouseExited
        viewnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewnotices.png")));
    }//GEN-LAST:event_viewnotices_labelMouseExited

    private void viewnotices_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_labelMouseEntered
        viewnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewnotices1.png")));
    }//GEN-LAST:event_viewnotices_labelMouseEntered

    private void viewnotices_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_labelMouseClicked
        new ViewNotices().setVisible(true);
        dispose();
    }//GEN-LAST:event_viewnotices_labelMouseClicked

    private void studentresult_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_studentresult_labelMouseExited
        studentresult_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/studentresult.png")));
    }//GEN-LAST:event_studentresult_labelMouseExited

    private void studentresult_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_studentresult_labelMouseEntered
        studentresult_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/studentresult1.png")));
    }//GEN-LAST:event_studentresult_labelMouseEntered

    private void studentresult_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_studentresult_labelMouseClicked
        new ViewStudentResults().setVisible(true);
        dispose();
    }//GEN-LAST:event_studentresult_labelMouseClicked

    private void marksentry_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_marksentry_labelMouseExited
        marksentry_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/marksentry.png")));
    }//GEN-LAST:event_marksentry_labelMouseExited

    private void marksentry_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_marksentry_labelMouseEntered
        marksentry_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/marksentry1.png")));
    }//GEN-LAST:event_marksentry_labelMouseEntered

    private void marksentry_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_marksentry_labelMouseClicked
        new MarksEntry().setVisible(true);
        dispose();
    }//GEN-LAST:event_marksentry_labelMouseClicked

    private void viewstudentlist_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewstudentlist_labelMouseExited
        viewstudentlist_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewstudents.png")));
    }//GEN-LAST:event_viewstudentlist_labelMouseExited

    private void viewstudentlist_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewstudentlist_labelMouseEntered
        viewstudentlist_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewstudents1.png")));
    }//GEN-LAST:event_viewstudentlist_labelMouseEntered

    private void viewstudentlist_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewstudentlist_labelMouseClicked
        new ViewStudentsList().setVisible(true);
        dispose();
    }//GEN-LAST:event_viewstudentlist_labelMouseClicked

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
            java.util.logging.Logger.getLogger(TeacherHomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TeacherHomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TeacherHomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TeacherHomePage.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {                
                new TeacherHomePage().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel exit_label;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel logout_label;
    private javax.swing.JLabel marksentry_label;
    private javax.swing.JLabel studentresult_label;
    private javax.swing.JLabel viewnotices_label;
    private javax.swing.JLabel viewstudentlist_label;
    private javax.swing.JLabel welcomemsg_label;
    // End of variables declaration//GEN-END:variables
}

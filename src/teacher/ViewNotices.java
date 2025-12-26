package teacher;

import admin.*;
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

public class ViewNotices extends javax.swing.JFrame {

    private static Connection con = DBConnection.getConnection();
    private static Statement stmt = null;
    private static ResultSet rs = null;
    private static int rows = 0;
    private DefaultTableModel table_model = null;

    
    public ViewNotices() {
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
            String query = "select * from notices where target = 'all' or target = 'Teachers'";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            while(rs.next()){
                Object [] obj = {rs.getString("notice_id"), rs.getString("title")};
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
        title_txt.setEditable(true);
        message_txt.setEditable(true);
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
        back_btn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        notices_table = new javax.swing.JTable();
        clear_btn = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        marksentry_label2 = new javax.swing.JLabel();
        viewstudentlist_label2 = new javax.swing.JLabel();
        exit_label2 = new javax.swing.JLabel();
        logout_label2 = new javax.swing.JLabel();
        studentresult_label2 = new javax.swing.JLabel();
        viewnotices_label2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        jLabel1.setText("Notices");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel2.setText("Title:");

        title_txt.setEditable(false);
        title_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel3.setText("Message:");

        message_txt.setEditable(false);
        message_txt.setColumns(20);
        message_txt.setFont(new java.awt.Font("Tahoma", 1, 13)); // NOI18N
        message_txt.setRows(5);
        jScrollPane1.setViewportView(message_txt);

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
                "Notice Id", "Title"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class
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
                .addGap(154, 154, 154)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(44, 44, 44)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(title_txt)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(clear_btn)
                        .addGap(154, 154, 154)
                        .addComponent(back_btn)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 57, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(429, 429, 429)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                        .addGap(158, 158, 158)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(back_btn)
                            .addComponent(clear_btn)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(117, Short.MAX_VALUE))
        );

        marksentry_label2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/teacherimages/marksentry.png"))); // NOI18N
        marksentry_label2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                marksentry_label2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                marksentry_label2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                marksentry_label2MouseExited(evt);
            }
        });

        viewstudentlist_label2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/teacherimages/viewstudents.png"))); // NOI18N
        viewstudentlist_label2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewstudentlist_label2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewstudentlist_label2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewstudentlist_label2MouseExited(evt);
            }
        });

        exit_label2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/adminimages/exitbutton.png"))); // NOI18N
        exit_label2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                exit_label2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exit_label2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                exit_label2MouseExited(evt);
            }
        });

        logout_label2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/adminimages/logoutbutton.png"))); // NOI18N
        logout_label2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logout_label2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logout_label2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logout_label2MouseExited(evt);
            }
        });

        studentresult_label2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/teacherimages/studentresult.png"))); // NOI18N
        studentresult_label2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                studentresult_label2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                studentresult_label2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                studentresult_label2MouseExited(evt);
            }
        });

        viewnotices_label2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/teacherimages/viewnotices.png"))); // NOI18N
        viewnotices_label2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewnotices_label2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewnotices_label2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewnotices_label2MouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(viewstudentlist_label2))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(marksentry_label2))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(studentresult_label2))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(viewnotices_label2))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(logout_label2)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(exit_label2)))))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(123, 123, 123)
                .addComponent(viewstudentlist_label2)
                .addGap(69, 69, 69)
                .addComponent(marksentry_label2)
                .addGap(70, 70, 70)
                .addComponent(studentresult_label2)
                .addGap(74, 74, 74)
                .addComponent(viewnotices_label2)
                .addGap(73, 73, 73)
                .addComponent(logout_label2)
                .addGap(73, 73, 73)
                .addComponent(exit_label2)
                .addContainerGap(63, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 233, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(233, 233, 233))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(115, 115, 115)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(280, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void clear_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear_btnActionPerformed
        clear();
    }//GEN-LAST:event_clear_btnActionPerformed

    private void notices_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_notices_tableMouseClicked
        int index = notices_table.getSelectedRow();
        TableModel model = notices_table.getModel();
        try{
            title_txt.setEditable(false);
            message_txt.setEditable(false);
            String query = "select * from notices where notice_id = '"+ Integer.parseInt((String) model.getValueAt(index, 0)) +"'";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            if(rs.next()){
                title_txt.setText(rs.getString("title"));
                message_txt.setText(rs.getString("message"));
            }
        }

        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
        }
    }//GEN-LAST:event_notices_tableMouseClicked

    private void back_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back_btnActionPerformed
        new AdminHomePage().setVisible(true);
        dispose();
    }//GEN-LAST:event_back_btnActionPerformed

    private void marksentry_label2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_marksentry_label2MouseClicked
        new MarksEntry().setVisible(true);
        dispose();
    }//GEN-LAST:event_marksentry_label2MouseClicked

    private void marksentry_label2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_marksentry_label2MouseEntered
        marksentry_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/marksentry1.png")));
    }//GEN-LAST:event_marksentry_label2MouseEntered

    private void marksentry_label2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_marksentry_label2MouseExited
        marksentry_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/marksentry.png")));
    }//GEN-LAST:event_marksentry_label2MouseExited

    private void viewstudentlist_label2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewstudentlist_label2MouseClicked
        new ViewStudentsList().setVisible(true);
        dispose();
    }//GEN-LAST:event_viewstudentlist_label2MouseClicked

    private void viewstudentlist_label2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewstudentlist_label2MouseEntered
        viewstudentlist_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewstudents1.png")));
    }//GEN-LAST:event_viewstudentlist_label2MouseEntered

    private void viewstudentlist_label2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewstudentlist_label2MouseExited
        viewstudentlist_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewstudents.png")));
    }//GEN-LAST:event_viewstudentlist_label2MouseExited

    private void exit_label2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_label2MouseClicked
        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Exit Application?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            System.exit(0);
        }
    }//GEN-LAST:event_exit_label2MouseClicked

    private void exit_label2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_label2MouseEntered
        exit_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/exitbutton1.png")));
    }//GEN-LAST:event_exit_label2MouseEntered

    private void exit_label2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_label2MouseExited
        exit_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/exitbutton.png")));
    }//GEN-LAST:event_exit_label2MouseExited

    private void logout_label2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_label2MouseClicked
        new LoginPage().setVisible(true);
        dispose();
    }//GEN-LAST:event_logout_label2MouseClicked

    private void logout_label2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_label2MouseEntered
        logout_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/logoutbutton1.png")));
    }//GEN-LAST:event_logout_label2MouseEntered

    private void logout_label2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_label2MouseExited
        logout_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/logoutbutton.png")));
    }//GEN-LAST:event_logout_label2MouseExited

    private void studentresult_label2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_studentresult_label2MouseClicked
        new ViewStudentResults().setVisible(true);
        dispose();
    }//GEN-LAST:event_studentresult_label2MouseClicked

    private void studentresult_label2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_studentresult_label2MouseEntered
        studentresult_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/studentresult1.png")));
    }//GEN-LAST:event_studentresult_label2MouseEntered

    private void studentresult_label2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_studentresult_label2MouseExited
        studentresult_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/studentresult.png")));
    }//GEN-LAST:event_studentresult_label2MouseExited

    private void viewnotices_label2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_label2MouseClicked
        new ViewNotices().setVisible(true);
        dispose();
    }//GEN-LAST:event_viewnotices_label2MouseClicked

    private void viewnotices_label2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_label2MouseEntered
        viewnotices_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewnotices1.png")));
    }//GEN-LAST:event_viewnotices_label2MouseEntered

    private void viewnotices_label2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_label2MouseExited
        viewnotices_label2.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewnotices.png")));
    }//GEN-LAST:event_viewnotices_label2MouseExited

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
            java.util.logging.Logger.getLogger(ViewNotices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ViewNotices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ViewNotices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ViewNotices.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ViewNotices().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back_btn;
    private javax.swing.JButton clear_btn;
    private javax.swing.JLabel exit_label2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel logout_label2;
    private javax.swing.JLabel marksentry_label2;
    private javax.swing.JTextArea message_txt;
    private javax.swing.JTable notices_table;
    private javax.swing.JLabel studentresult_label2;
    private javax.swing.JTextField title_txt;
    private javax.swing.JLabel viewnotices_label2;
    private javax.swing.JLabel viewstudentlist_label2;
    // End of variables declaration//GEN-END:variables
}

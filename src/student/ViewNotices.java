package student;

import teacher.*;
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
            String query = "select * from notices where target = 'all' or target = 'Students'";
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
        jPanel1 = new javax.swing.JPanel();
        viewperformance_label = new javax.swing.JLabel();
        viewmarks_label = new javax.swing.JLabel();
        exit_label = new javax.swing.JLabel();
        logout_label = new javax.swing.JLabel();
        viewnotices_label = new javax.swing.JLabel();
        viewdetails_label = new javax.swing.JLabel();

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(470, 470, 470))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jLabel1)
                .addGap(105, 105, 105)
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

        viewperformance_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/viewperformance.png"))); // NOI18N
        viewperformance_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewperformance_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewperformance_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewperformance_labelMouseExited(evt);
            }
        });

        viewmarks_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/viewmarks.png"))); // NOI18N
        viewmarks_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewmarks_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewmarks_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewmarks_labelMouseExited(evt);
            }
        });

        exit_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/exitbutton.png"))); // NOI18N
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

        logout_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/logoutbutton.png"))); // NOI18N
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

        viewnotices_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/viewnotices.png"))); // NOI18N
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

        viewdetails_label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/viewdetails.png"))); // NOI18N
        viewdetails_label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewdetails_labelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewdetails_labelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewdetails_labelMouseExited(evt);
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
                            .addComponent(viewperformance_label)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(29, 29, 29)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(viewdetails_label)
                                    .addComponent(viewmarks_label)))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(103, 103, 103)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(exit_label))
                            .addComponent(logout_label)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(viewnotices_label)))
                .addContainerGap(67, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(122, 122, 122)
                .addComponent(viewdetails_label)
                .addGap(77, 77, 77)
                .addComponent(viewmarks_label)
                .addGap(77, 77, 77)
                .addComponent(viewperformance_label)
                .addGap(78, 78, 78)
                .addComponent(viewnotices_label)
                .addGap(77, 77, 77)
                .addComponent(logout_label)
                .addGap(77, 77, 77)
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 190, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(233, 233, 233))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(115, 115, 115)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(62, Short.MAX_VALUE))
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

    private void viewperformance_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewperformance_labelMouseClicked
        new ViewPerformance().setVisible(true);
        dispose();
    }//GEN-LAST:event_viewperformance_labelMouseClicked

    private void viewperformance_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewperformance_labelMouseEntered
        viewperformance_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/viewperformance1.png")));
    }//GEN-LAST:event_viewperformance_labelMouseEntered

    private void viewperformance_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewperformance_labelMouseExited
        viewperformance_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/viewperformance.png")));
    }//GEN-LAST:event_viewperformance_labelMouseExited

    private void viewmarks_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewmarks_labelMouseClicked
        new ViewMarks().setVisible(true);
        dispose();
    }//GEN-LAST:event_viewmarks_labelMouseClicked

    private void viewmarks_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewmarks_labelMouseEntered
        viewmarks_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/viewmarks1.png")));
    }//GEN-LAST:event_viewmarks_labelMouseEntered

    private void viewmarks_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewmarks_labelMouseExited
        viewmarks_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/viewmarks.png")));
    }//GEN-LAST:event_viewmarks_labelMouseExited

    private void exit_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseClicked
        int no = JOptionPane.showConfirmDialog(null, "Do You really want to Exit Application?", "Select", JOptionPane.YES_NO_OPTION);
        if(no == 0){
            System.exit(0);
        }
    }//GEN-LAST:event_exit_labelMouseClicked

    private void exit_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseEntered
        exit_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/exitbutton1.png")));
    }//GEN-LAST:event_exit_labelMouseEntered

    private void exit_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_labelMouseExited
        exit_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/exitbutton.png")));
    }//GEN-LAST:event_exit_labelMouseExited

    private void logout_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseClicked
        new LoginPage().setVisible(true);
        dispose();
    }//GEN-LAST:event_logout_labelMouseClicked

    private void logout_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseEntered
        logout_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/logoutbutton1.png")));
    }//GEN-LAST:event_logout_labelMouseEntered

    private void logout_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_labelMouseExited
        logout_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/logoutbutton.png")));
    }//GEN-LAST:event_logout_labelMouseExited

    private void viewnotices_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_labelMouseClicked

    }//GEN-LAST:event_viewnotices_labelMouseClicked

    private void viewnotices_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_labelMouseEntered
        viewnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/viewnotices1.png")));
    }//GEN-LAST:event_viewnotices_labelMouseEntered

    private void viewnotices_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_labelMouseExited
        viewnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/viewnotices.png")));
    }//GEN-LAST:event_viewnotices_labelMouseExited

    private void viewdetails_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewdetails_labelMouseClicked
        new ViewDetails().setVisible(true);
        dispose();
    }//GEN-LAST:event_viewdetails_labelMouseClicked

    private void viewdetails_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewdetails_labelMouseEntered
        viewdetails_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/viewdetails1.png")));
    }//GEN-LAST:event_viewdetails_labelMouseEntered

    private void viewdetails_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewdetails_labelMouseExited
        viewdetails_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/studentimages/viewdetails.png")));
    }//GEN-LAST:event_viewdetails_labelMouseExited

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
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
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
    private javax.swing.JLabel exit_label;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel logout_label;
    private javax.swing.JTextArea message_txt;
    private javax.swing.JTable notices_table;
    private javax.swing.JTextField title_txt;
    private javax.swing.JLabel viewdetails_label;
    private javax.swing.JLabel viewmarks_label;
    private javax.swing.JLabel viewnotices_label;
    private javax.swing.JLabel viewperformance_label;
    // End of variables declaration//GEN-END:variables
}

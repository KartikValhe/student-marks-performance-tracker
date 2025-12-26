package student;

import teacher.*;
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

public class ViewMarks extends javax.swing.JFrame {

    private static Connection con = DBConnection.getConnection();
    private static Statement stmt = null;
    private static ResultSet rs = null;

    private String query = null;  
    
    public ViewMarks() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        try{
            query = "SELECT m.subject_id, m.marks_obtained, r.total_marks, r.percentage, r.status "
                     + "FROM marks m "
                     + "JOIN result r ON m.student_id = r.student_id "
                     + "WHERE m.student_id = '" + LoginPage.student_id + "'";
            stmt = con.createStatement();
            rs = null;
            rs = stmt.executeQuery(query);            
            while(rs.next()){                                
                switch (rs.getInt("subject_id")) {
                    case 1:
                        dbms_marks.setText(String.valueOf(rs.getInt("marks_obtained")));
                        break;
                    case 2:
                        csf_marks.setText(String.valueOf(rs.getInt("marks_obtained")));
                        break;
                    case 3:
                        m3_marks.setText(String.valueOf(rs.getInt("marks_obtained")));
                        break;
                    case 4:
                        uhv_marks.setText(String.valueOf(rs.getInt("marks_obtained")));
                        break;
                    case 5:
                        oe_marks.setText(String.valueOf(rs.getInt("marks_obtained")));
                        break;
                    default:
                        System.out.println("Unknown subject_id: " + rs.getInt("subject_id"));
                        break;
                }
            }
        }            

        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
//            System.out.println(""+s.getMessage());
        }        
    }

    

    
   @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        dbms_marks = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        m3_marks = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        csf_marks = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        uhv_marks = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        oe_marks = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        viewperformance_label = new javax.swing.JLabel();
        viewmarks_label = new javax.swing.JLabel();
        exit_label = new javax.swing.JLabel();
        logout_label = new javax.swing.JLabel();
        viewnotices_label = new javax.swing.JLabel();
        viewdetails_label = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        viewperformance_label1 = new javax.swing.JLabel();
        viewmarks_label1 = new javax.swing.JLabel();
        exit_label1 = new javax.swing.JLabel();
        logout_label1 = new javax.swing.JLabel();
        viewnotices_label1 = new javax.swing.JLabel();
        viewdetails_label1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1920, 1080));
        setUndecorated(true);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel5.setText("Enter DBMS Marks:");

        dbms_marks.setEditable(false);
        dbms_marks.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel7.setText("Enter M3 Marks:");

        m3_marks.setEditable(false);
        m3_marks.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel8.setText("Enter CSF Marks:");

        csf_marks.setEditable(false);
        csf_marks.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel9.setText("Enter UHV Marks:");

        uhv_marks.setEditable(false);
        uhv_marks.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel10.setText("Enter O.E Marks:");

        oe_marks.setEditable(false);
        oe_marks.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addGap(37, 37, 37)
                        .addComponent(oe_marks))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(17, 17, 17)
                        .addComponent(dbms_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel7)
                        .addGap(37, 37, 37)
                        .addComponent(m3_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(56, 56, 56)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9)
                    .addComponent(jLabel8))
                .addGap(29, 29, 29)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(csf_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(uhv_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(116, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dbms_marks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(csf_marks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(32, 32, 32)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(m3_marks)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(uhv_marks, javax.swing.GroupLayout.Alignment.LEADING)))
                .addGap(33, 33, 33)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(oe_marks)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(390, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 860, 610));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        jLabel6.setText("View Marks");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 13, -1, -1));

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
                .addGap(123, 123, 123)
                .addComponent(viewdetails_label)
                .addGap(76, 76, 76)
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

        viewperformance_label1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/viewperformance.png"))); // NOI18N
        viewperformance_label1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewperformance_label1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewperformance_label1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewperformance_label1MouseExited(evt);
            }
        });

        viewmarks_label1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/viewmarks.png"))); // NOI18N
        viewmarks_label1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewmarks_label1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewmarks_label1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewmarks_label1MouseExited(evt);
            }
        });

        exit_label1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/exitbutton.png"))); // NOI18N
        exit_label1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                exit_label1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                exit_label1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                exit_label1MouseExited(evt);
            }
        });

        logout_label1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/logoutbutton.png"))); // NOI18N
        logout_label1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logout_label1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logout_label1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logout_label1MouseExited(evt);
            }
        });

        viewnotices_label1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/viewnotices.png"))); // NOI18N
        viewnotices_label1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewnotices_label1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewnotices_label1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewnotices_label1MouseExited(evt);
            }
        });

        viewdetails_label1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/projectimages/studentimages/viewdetails.png"))); // NOI18N
        viewdetails_label1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                viewdetails_label1MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                viewdetails_label1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                viewdetails_label1MouseExited(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(viewperformance_label1)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(29, 29, 29)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(viewdetails_label1)
                                    .addComponent(viewmarks_label1)))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(103, 103, 103)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(exit_label1))
                            .addComponent(logout_label1)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addComponent(viewnotices_label1)))
                .addContainerGap(67, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(123, 123, 123)
                .addComponent(viewdetails_label1)
                .addGap(76, 76, 76)
                .addComponent(viewmarks_label1)
                .addGap(77, 77, 77)
                .addComponent(viewperformance_label1)
                .addGap(78, 78, 78)
                .addComponent(viewnotices_label1)
                .addGap(77, 77, 77)
                .addComponent(logout_label1)
                .addGap(77, 77, 77)
                .addComponent(exit_label1)
                .addContainerGap(120, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1424, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        new ViewNotices().setVisible(true);
        dispose();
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

    private void viewperformance_label1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewperformance_label1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_viewperformance_label1MouseClicked

    private void viewperformance_label1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewperformance_label1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_viewperformance_label1MouseEntered

    private void viewperformance_label1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewperformance_label1MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_viewperformance_label1MouseExited

    private void viewmarks_label1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewmarks_label1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_viewmarks_label1MouseClicked

    private void viewmarks_label1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewmarks_label1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_viewmarks_label1MouseEntered

    private void viewmarks_label1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewmarks_label1MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_viewmarks_label1MouseExited

    private void exit_label1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_label1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_exit_label1MouseClicked

    private void exit_label1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_label1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_exit_label1MouseEntered

    private void exit_label1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exit_label1MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_exit_label1MouseExited

    private void logout_label1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_label1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_logout_label1MouseClicked

    private void logout_label1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_label1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_logout_label1MouseEntered

    private void logout_label1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_label1MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_logout_label1MouseExited

    private void viewnotices_label1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_label1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_viewnotices_label1MouseClicked

    private void viewnotices_label1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_label1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_viewnotices_label1MouseEntered

    private void viewnotices_label1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_label1MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_viewnotices_label1MouseExited

    private void viewdetails_label1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewdetails_label1MouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_viewdetails_label1MouseClicked

    private void viewdetails_label1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewdetails_label1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_viewdetails_label1MouseEntered

    private void viewdetails_label1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewdetails_label1MouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_viewdetails_label1MouseExited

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
            java.util.logging.Logger.getLogger(ViewMarks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ViewMarks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ViewMarks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ViewMarks.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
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
                new ViewMarks().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField csf_marks;
    private javax.swing.JTextField dbms_marks;
    private javax.swing.JLabel exit_label;
    private javax.swing.JLabel exit_label1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel logout_label;
    private javax.swing.JLabel logout_label1;
    private javax.swing.JTextField m3_marks;
    private javax.swing.JTextField oe_marks;
    private javax.swing.JTextField uhv_marks;
    private javax.swing.JLabel viewdetails_label;
    private javax.swing.JLabel viewdetails_label1;
    private javax.swing.JLabel viewmarks_label;
    private javax.swing.JLabel viewmarks_label1;
    private javax.swing.JLabel viewnotices_label;
    private javax.swing.JLabel viewnotices_label1;
    private javax.swing.JLabel viewperformance_label;
    private javax.swing.JLabel viewperformance_label1;
    // End of variables declaration//GEN-END:variables
}

package teacher;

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

public class ViewStudentResults extends javax.swing.JFrame {

    private static Connection con = DBConnection.getConnection();
    private static Statement stmt = null;
    private static ResultSet rs = null;
    private DefaultTableModel table_model = null;
    private String query = null;  
    private String show = null;

    private String limit = "Limit 1";
    
    public ViewStudentResults() {
        initComponents();
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        table_model = (DefaultTableModel) student_table.getModel();
        clearTable();
        setRecordsToClassCombo();
        setRecordsToStudentTable();
    }

    private void clearTable(){
        table_model.setRowCount(0);
    }
    
    private void setRecordsToStudentTable(){

            String stud_class = class_combobox.getSelectedItem().toString();            
            if(stud_class.equals("All Classes")){
                query = "SELECT "
              + "s.rollno, "
              + "CONCAT(s.first_name, ' ', s.last_name) AS student_name, "
              + "s.class, "
              + "r.percentage, "
              + "r.status AS result "
              + "FROM students s "
              + "LEFT JOIN result r ON s.student_id = r.student_id "
              + "ORDER BY r.percentage DESC " + limit;  
            }
            else{
                query = "SELECT "
              + "s.rollno, "
              + "CONCAT(s.first_name, ' ', s.last_name) AS student_name, "
              + "s.class, "
              + "r.percentage, "
              + "r.status AS result "
              + "FROM students s "
              + "LEFT JOIN result r ON s.student_id = r.student_id "
              + "WHERE s.class = '" + class_combobox.getSelectedItem().toString() + "' "
              + "ORDER BY r.percentage DESC " + limit;
            }
            
            try{
                stmt = con.createStatement();
                rs = stmt.executeQuery(query);
                while (rs.next()) {                
                    int rollno = rs.getInt(1); 
                    String studentName = rs.getString(2); 
                    String studentClass = rs.getString(3); 
                    // Handle possible NULL for percentage
                    float percentage = 0;
                    if (rs.getObject(4) != null) {
                        percentage = rs.getFloat(4);
                    }
                    // Handle possible NULL for result
                    String result = rs.getString(5);
                    if (result == null) {
                        result = "Not Available";
                    }
                    Object[] obj = {
                        rollno,
                        studentName,
                        studentClass,
                        percentage,
                        result
                    };
                    table_model.addRow(obj);
                }
            }
            catch(SQLException s){
                JOptionPane.showMessageDialog(null, s);
                System.out.println("" + s.getMessage());
            }                   
        
    }

    private void setRecordsToClassCombo(){        
        try{
            String query = "select name from classes";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            while(rs.next()){               
                class_combobox.addItem(rs.getString("name"));
             }
        }
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s.getMessage());
        }              
    }
    
    private void clear(){
        
        result_txt.setText("");
        percentage_txt.setText("");
        id_txt.setText("");
        dbms_marks.setText("");
        oe_marks.setText("");
        uhv_marks.setText("");
        csf_marks.setText("");
        m3_marks.setText("");
        totalmarks_txt.setText("");

    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        student_table = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        class_combobox = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        id_txt = new javax.swing.JTextField();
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
        jLabel11 = new javax.swing.JLabel();
        totalmarks_txt = new javax.swing.JTextField();
        percentage_txt = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        result_txt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        showtop_combobox = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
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

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        student_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Roll No.", "Name", "Class", "Percentage", "Result"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        student_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                student_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(student_table);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 110, 630, 500));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel1.setText("Select Class:");

        class_combobox.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        class_combobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Class:", "All Classes" }));
        class_combobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                class_comboboxActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel2.setText("Student Id:");

        id_txt.setEditable(false);
        id_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel5.setText("Enter DBMS Marks:");

        dbms_marks.setEditable(false);
        dbms_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel7.setText("Enter M3 Marks:");

        m3_marks.setEditable(false);
        m3_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel8.setText("Enter CSF Marks:");

        csf_marks.setEditable(false);
        csf_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel9.setText("Enter UHV Marks:");

        uhv_marks.setEditable(false);
        uhv_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel10.setText("Enter O.E Marks:");

        oe_marks.setEditable(false);
        oe_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel11.setText("Total Marks:");

        totalmarks_txt.setEditable(false);
        totalmarks_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        percentage_txt.setEditable(false);
        percentage_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel12.setText("Percentage:");

        jLabel13.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel13.setText("Result:");

        result_txt.setEditable(false);
        result_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel3.setText("Merit List:");

        showtop_combobox.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        showtop_combobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Show Top Students:", "All Students", "3", "5", "10" }));
        showtop_combobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showtop_comboboxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(17, 17, 17)
                        .addComponent(class_combobox, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(id_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(17, 17, 17)
                        .addComponent(dbms_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel12))
                        .addGap(37, 37, 37)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(oe_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(percentage_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jLabel7)
                        .addGap(37, 37, 37)
                        .addComponent(m3_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(56, 56, 56)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(35, 35, 35)
                        .addComponent(showtop_combobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(jLabel13)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(result_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(jLabel11)
                            .addGap(70, 70, 70)
                            .addComponent(totalmarks_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addGap(29, 29, 29)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(csf_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(uhv_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(32, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(class_combobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(showtop_combobox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(38, 38, 38)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(id_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dbms_marks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(csf_marks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(32, 32, 32)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(uhv_marks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(m3_marks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(33, 33, 33)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(oe_marks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(totalmarks_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(percentage_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(result_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(264, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, 700, 610));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        jLabel6.setText("Select Student From Table");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 13, -1, -1));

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 1424, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 760, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(46, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void class_comboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_class_comboboxActionPerformed
        clear();
        clearTable();
    }//GEN-LAST:event_class_comboboxActionPerformed

    private void student_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_student_tableMouseClicked
        clear();
        int index = student_table.getSelectedRow();
        TableModel model = student_table.getModel();
        try{
            stmt = con.createStatement();
            String q = "select * from students where rollno = '"+ model.getValueAt(index, 0).toString() +"' and class = '"+ model.getValueAt(index, 2).toString() +"'";
            String stud_id = null;
            rs = stmt.executeQuery(q);
            if(rs.next()){
                stud_id= rs.getString("student_id");
            }
            String query = "SELECT m.subject_id, m.marks_obtained, r.total_marks, r.percentage, r.status "
                     + "FROM marks m "
                     + "JOIN result r ON m.student_id = r.student_id "
                     + "WHERE m.student_id = '" + stud_id + "'";

            rs = null;
            rs = stmt.executeQuery(query);            
            while(rs.next()){                                
                id_txt.setText(stud_id);
                percentage_txt.setText("" + rs.getFloat("percentage"));
                totalmarks_txt.setText("" + rs.getInt("total_marks"));
                result_txt.setText(rs.getString("status"));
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
            if(id_txt.getText().equals("")){
                JOptionPane.showMessageDialog(null, "Student Result is Not Available!");
            }
        }            

        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
//            System.out.println(""+s.getMessage());
        }
    }//GEN-LAST:event_student_tableMouseClicked

    private void showtop_comboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showtop_comboboxActionPerformed
        clearTable();
        String selected = showtop_combobox.getSelectedItem().toString();
        if(selected.equals("Show Top Students:")){
            JOptionPane.showMessageDialog(null, "Please Select a Valid Top Students Option!");
            limit = "";
            return;
        } 
        else if(selected.equals("All Students")){
            limit = "";
            setRecordsToStudentTable();
        }
        else{
            limit = " LIMIT " + selected;
            setRecordsToStudentTable();
        }
        
    }//GEN-LAST:event_showtop_comboboxActionPerformed

    private void marksentry_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_marksentry_labelMouseClicked
        new MarksEntry().setVisible(true);
        dispose();
    }//GEN-LAST:event_marksentry_labelMouseClicked

    private void marksentry_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_marksentry_labelMouseEntered
        marksentry_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/marksentry1.png")));
    }//GEN-LAST:event_marksentry_labelMouseEntered

    private void marksentry_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_marksentry_labelMouseExited
        marksentry_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/marksentry.png")));
    }//GEN-LAST:event_marksentry_labelMouseExited

    private void viewstudentlist_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewstudentlist_labelMouseClicked
        new ViewStudentsList().setVisible(true);
        dispose();
    }//GEN-LAST:event_viewstudentlist_labelMouseClicked

    private void viewstudentlist_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewstudentlist_labelMouseEntered
        viewstudentlist_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewstudents1.png")));
    }//GEN-LAST:event_viewstudentlist_labelMouseEntered

    private void viewstudentlist_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewstudentlist_labelMouseExited
        viewstudentlist_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewstudents.png")));
    }//GEN-LAST:event_viewstudentlist_labelMouseExited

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

    private void studentresult_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_studentresult_labelMouseClicked
        new ViewStudentResults().setVisible(true);
        dispose();
    }//GEN-LAST:event_studentresult_labelMouseClicked

    private void studentresult_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_studentresult_labelMouseEntered
        studentresult_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/studentresult1.png")));
    }//GEN-LAST:event_studentresult_labelMouseEntered

    private void studentresult_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_studentresult_labelMouseExited
        studentresult_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/studentresult.png")));
    }//GEN-LAST:event_studentresult_labelMouseExited

    private void viewnotices_labelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_labelMouseClicked
        new ViewNotices().setVisible(true);
        dispose();
    }//GEN-LAST:event_viewnotices_labelMouseClicked

    private void viewnotices_labelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_labelMouseEntered
        viewnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewnotices1.png")));
    }//GEN-LAST:event_viewnotices_labelMouseEntered

    private void viewnotices_labelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_viewnotices_labelMouseExited
        viewnotices_label.setIcon(new ImageIcon(getClass().getResource("/projectimages/teacherimages/viewnotices.png")));
    }//GEN-LAST:event_viewnotices_labelMouseExited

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
            java.util.logging.Logger.getLogger(ViewStudentResults.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ViewStudentResults.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ViewStudentResults.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ViewStudentResults.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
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
                new ViewStudentResults().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> class_combobox;
    private javax.swing.JTextField csf_marks;
    private javax.swing.JTextField dbms_marks;
    private javax.swing.JLabel exit_label;
    private javax.swing.JTextField id_txt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel logout_label;
    private javax.swing.JTextField m3_marks;
    private javax.swing.JLabel marksentry_label;
    private javax.swing.JTextField oe_marks;
    private javax.swing.JTextField percentage_txt;
    private javax.swing.JTextField result_txt;
    private javax.swing.JComboBox<String> showtop_combobox;
    private javax.swing.JTable student_table;
    private javax.swing.JLabel studentresult_label;
    private javax.swing.JTextField totalmarks_txt;
    private javax.swing.JTextField uhv_marks;
    private javax.swing.JLabel viewnotices_label;
    private javax.swing.JLabel viewstudentlist_label;
    // End of variables declaration//GEN-END:variables
}

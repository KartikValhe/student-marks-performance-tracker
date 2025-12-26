package teacher;

import app.LoginPage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import utilities.DBConnection;

public class MarksEntry extends javax.swing.JFrame {

    private static Connection con = DBConnection.getConnection();
    private static Statement stmt = null;
    private static ResultSet rs = null;
    private static int rows = 0;
    private DefaultTableModel table_model = null;
    private String query = null;
    private int s1 = 0, s2 = 0, s3 = 0, s4 = 0, s5 = 0;    
    private String wlc_msg = null;
    private float percentage = 0.0f;
    private int total_marks = 0;
    private String classes = null;
    
    public MarksEntry() {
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
        if(class_combobox.getSelectedItem().equals("All Classes")){
            query = "select * from students";
        }
        else{
           query = "select * from students where class = '"+ class_combobox.getSelectedItem() +"'";
        }
        try{
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);
            while(rs.next()){
                String fullname = rs.getString("first_name") + " " + rs.getString("last_name");
                Object [] obj = {rs.getString("student_id"), fullname};
                table_model.addRow(obj);
            }
        }
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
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
    
    private boolean marksValidOrNot(int m1, int m2, int m3, int m4, int m5){
        
        return (m1 >= 0 && m1 <= 100 && m2 >= 0 && m2 <= 100 && m3 >= 0 && m3 <= 100 && m4 >= 0 && m4 <= 100 && m5 >= 0 && m5 <= 100);

    }
    
    private boolean checkPassOrFail(int m1, int m2, int m3, int m4, int m5){
        
        if(m1 < 35 || m2 < 35 || m3 < 35 || m4 < 35 || m5 < 35)
            return false;        
        else
            return true;
        
    }
    
    private void clear(){
        
        name_txt.setText("");
        rollno_txt.setText("");
        id_txt.setText("");
        dbms_marks.setText("");
        oe_marks.setText("");
        uhv_marks.setText("");
        csf_marks.setText("");
        m3_marks.setText("");
        percentage_txt.setText("");
        totalmarks_txt.setText("");

    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        class_combobox = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        student_table = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        id_txt = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        rollno_txt = new javax.swing.JTextField();
        name_txt = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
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
        getpercentage_btn = new javax.swing.JButton();
        percentage_txt = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        totalmarks_txt = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        result_txt = new javax.swing.JTextField();
        submitmarks_btn = new javax.swing.JButton();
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

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel1.setText("Select Class:");

        class_combobox.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        class_combobox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Class:", "All Classes" }));
        class_combobox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                class_comboboxActionPerformed(evt);
            }
        });

        student_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Student ID", "Student Name"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class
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

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel2.setText("Student Id:");

        id_txt.setEditable(false);
        id_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel3.setText("Roll No.:");

        rollno_txt.setEditable(false);
        rollno_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        name_txt.setEditable(false);
        name_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel4.setText("Name:");

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        jLabel6.setText("Select Student from table for Enter Marks");

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel5.setText("Enter DBMS Marks:");

        dbms_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel7.setText("Enter M3 Marks:");

        m3_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel8.setText("Enter CSF Marks:");

        csf_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel9.setText("Enter UHV Marks:");

        uhv_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel10.setText("Enter O.E Marks:");

        oe_marks.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        getpercentage_btn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        getpercentage_btn.setText("Get Percentage");
        getpercentage_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                getpercentage_btnActionPerformed(evt);
            }
        });

        percentage_txt.setEditable(false);
        percentage_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel11.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel11.setText("Total Marks:");

        totalmarks_txt.setEditable(false);
        totalmarks_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        jLabel12.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N
        jLabel12.setText("Result:");

        result_txt.setEditable(false);
        result_txt.setFont(new java.awt.Font("Tahoma", 1, 16)); // NOI18N

        submitmarks_btn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        submitmarks_btn.setText("Submit Marks");
        submitmarks_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                submitmarks_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(152, 152, 152)
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(68, 68, 68)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel4))
                        .addGap(17, 17, 17)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(class_combobox, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(name_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(50, 50, 50)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rollno_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(id_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(getpercentage_btn)
                                .addGap(18, 18, 18)
                                .addComponent(percentage_txt))
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel7)
                                        .addComponent(jLabel10))
                                    .addGap(37, 37, 37)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(m3_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(oe_marks, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(17, 17, 17)
                                    .addComponent(dbms_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(102, 102, 102)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel12))
                        .addGap(29, 29, 29)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(result_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(csf_marks)
                                .addComponent(uhv_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(totalmarks_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(submitmarks_btn))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 56, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(jLabel6)
                .addGap(59, 59, 59)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(id_txt))
                                .addGap(34, 34, 34)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(rollno_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(class_combobox))
                                .addGap(34, 34, 34)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(name_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(32, 32, 32)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(dbms_marks)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(csf_marks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(33, 33, 33)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(m3_marks)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(32, 32, 32)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(uhv_marks, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(33, 33, 33)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(oe_marks, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(totalmarks_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(result_txt)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(getpercentage_btn)
                                .addComponent(percentage_txt)
                                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(50, 50, 50)
                        .addComponent(submitmarks_btn)
                        .addGap(231, 231, 231))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 169, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(51, 51, 51)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(127, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void class_comboboxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_class_comboboxActionPerformed
        clear();
        clearTable();
        setRecordsToStudentTable();
    }//GEN-LAST:event_class_comboboxActionPerformed

    private void student_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_student_tableMouseClicked
        clear();
        int index = student_table.getSelectedRow();
        TableModel model = student_table.getModel();
        try{
            String query = "select * from students where student_id = '"+ model.getValueAt(index, 0).toString() +"'";
            stmt = con.createStatement();
            rs = stmt.executeQuery(query);            
            if(rs.next()){
                String name = rs.getString("first_name") + " " + rs.getString("last_name");
                name_txt.setText(name);
                rollno_txt.setText(rs.getString("rollno"));
                id_txt.setText(rs.getString("student_id"));
                classes = rs.getString("class");
            }
        }
            
        catch(SQLException s){
            JOptionPane.showMessageDialog(null, s);
        }
    }//GEN-LAST:event_student_tableMouseClicked

    private void getpercentage_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_getpercentage_btnActionPerformed
        if(name_txt.equals("")){
            JOptionPane.showMessageDialog(null, "Select Student From Table!");
        }
        else if(dbms_marks.getText().equals("") || csf_marks.getText().equals("") || oe_marks.getText().equals("") || m3_marks.getText().equals("") || uhv_marks.getText().equals("")){
            JOptionPane.showMessageDialog(null, "Enter Subjects Marks!");
        }
        else{
            try{
                s1 = Integer.parseInt(dbms_marks.getText());
                s2 = Integer.parseInt(m3_marks.getText());
                s3 = Integer.parseInt(oe_marks.getText());
                s4 = Integer.parseInt(uhv_marks.getText());
                s5 = Integer.parseInt(csf_marks.getText());
                
                if(marksValidOrNot(s1, s2, s3, s4, s5)){
                    
                    total_marks = s1 + s2 + s3 + s4 + s5;
                    totalmarks_txt.setText(total_marks + "/500");
                    percentage = (s1 + s2 + s3 + s4 + s5) / 5.0f;
                    percentage_txt.setText("" + String.format("%.2f", percentage) + "%");
                    
                    if(checkPassOrFail(s1, s2, s3, s4, s5)){
                        result_txt.setText("Pass");
                    }
                    else{
                        result_txt.setText("Fail");
                    }
                }
                else{
                    JOptionPane.showMessageDialog(null, "Enter Valid Marks!");
                }
            }
            catch(NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Enter Marks in Number!");
            }
        }
    }//GEN-LAST:event_getpercentage_btnActionPerformed

    private void submitmarks_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitmarks_btnActionPerformed
        if(percentage_txt.equals("")){
            JOptionPane.showMessageDialog(null, "Calculate Percentage!");
        }
        else{
            
            try{
                con.setAutoCommit(false);
                String sql = "INSERT INTO marks (student_id, subject_id, marks_obtained) VALUES (?, ?, ?)";
                String query = "INSERT INTO result (student_id, class, total_marks, percentage, status) VALUES ('"+ id_txt.getText() +"','"+ classes +"', '"+ total_marks +"', '"+ percentage +"', '"+result_txt.getText()+"')";
                stmt = con.createStatement();
                PreparedStatement ps = con.prepareStatement(sql);
                
                String studentId = id_txt.getText();
                int[] subjectIds = {1, 2, 3, 4, 5};
                int[] marks = {s1, s2, s3, s4, s5};
                
                for (int i = 0; i < subjectIds.length; i++) {
                    ps.setString(1, studentId);
                    ps.setInt(2, subjectIds[i]);
                    ps.setInt(3, marks[i]);
                    ps.addBatch();
                }
                
                int[] result = ps.executeBatch();
                boolean all_inserted = true;
                for (int rows_affected : result) {
                    if (rows_affected == Statement.EXECUTE_FAILED) {
                        all_inserted = false;
                        break;
                    }
                }
                if (all_inserted) {
                    stmt.executeUpdate(query);
                    con.commit();                    
                    JOptionPane.showMessageDialog(null, "Marks Inserted Successfully!");
                    clear();
                } 
                else {
                    con.rollback();
                }                
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage());
            }
        }
    }//GEN-LAST:event_submitmarks_btnActionPerformed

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
            java.util.logging.Logger.getLogger(MarksEntry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MarksEntry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MarksEntry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MarksEntry.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {                
                new MarksEntry().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> class_combobox;
    private javax.swing.JTextField csf_marks;
    private javax.swing.JTextField dbms_marks;
    private javax.swing.JLabel exit_label;
    private javax.swing.JButton getpercentage_btn;
    private javax.swing.JTextField id_txt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel logout_label;
    private javax.swing.JTextField m3_marks;
    private javax.swing.JLabel marksentry_label;
    private javax.swing.JTextField name_txt;
    private javax.swing.JTextField oe_marks;
    private javax.swing.JTextField percentage_txt;
    private javax.swing.JTextField result_txt;
    private javax.swing.JTextField rollno_txt;
    private javax.swing.JTable student_table;
    private javax.swing.JLabel studentresult_label;
    private javax.swing.JButton submitmarks_btn;
    private javax.swing.JTextField totalmarks_txt;
    private javax.swing.JTextField uhv_marks;
    private javax.swing.JLabel viewnotices_label;
    private javax.swing.JLabel viewstudentlist_label;
    // End of variables declaration//GEN-END:variables
}

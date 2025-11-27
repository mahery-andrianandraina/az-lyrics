
import java.awt.Color;
import java.awt.FlowLayout;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JProgressBar;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;



public class transfert extends javax.swing.JFrame {
    JTextArea area;
    JTextField ts, tl;
    private String database;
    private String id;
    private String arti;
    private String ttrs;
    private String lyrics;
    private JComboBox<String> comboBox;
    private Map<String,String> dbConnections=new HashMap<>();
    public transfert(String database,String id,  String arti , String ttrs, String lyrics) {
        initComponents();
        initDB.setText(database);
        initID.setText(id);
        art.setText(arti);
        ttr.setText(ttrs);
        
    }

    transfert() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        initDB = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        initID = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        art = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        ttr = new javax.swing.JTextField();
        trans1 = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        transBar = new javax.swing.JProgressBar();
        jPanel2 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        db = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        od = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        aer = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        rt = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        trans = new javax.swing.JComboBox<>();
        progress = new javax.swing.JPanel();
        pro = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lyrics Version 26 Sept 2024");
        setLocation(new java.awt.Point(0, 0));
        setResizable(false);

        jLabel4.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N
        jLabel4.setText("<< BACK ");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("INITIAL DATABASE");

        initDB.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        initDB.setEnabled(false);
        initDB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                initDBActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setText("ID");

        initID.setEnabled(false);

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("ARTIST");

        art.setEnabled(false);

        jLabel6.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel6.setText("TITRE");

        ttr.setEnabled(false);

        trans1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "Notes", "Worship", "Malagasy", "Latino", "Bollywood", "French", "English" }));

        jLabel14.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel14.setText("TARGET DATABASE");

        jButton2.setText("VALIDER");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        transBar.setEnabled(false);
        transBar.setStringPainted(true);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(initDB, javax.swing.GroupLayout.DEFAULT_SIZE, 181, Short.MAX_VALUE)
                    .addComponent(initID))
                .addGap(159, 159, 159)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(art, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                    .addComponent(ttr))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 167, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(36, 36, 36)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(trans1, 0, 191, Short.MAX_VALUE))
                        .addGap(61, 61, 61))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(transBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(78, 78, 78))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(initDB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(art, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(trans1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(initID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)
                            .addComponent(ttr, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(transBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18))
        );

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));

        jButton1.setText("VALIDER");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        db.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "Notes", "Worship", "Malagasy", "Latino", "Bollywood", "French", "English" }));
        db.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dbActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setText("ARTIST");

        od.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                odActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setText("TITLE");

        aer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aerActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel10.setText("ID");

        jLabel11.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel11.setText("INITIAL DATABASE");

        jLabel7.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel7.setText("TARGET DATABASE");

        trans.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "Notes", "Worship", "Malagasy", "Latino", "Bollywood", "French", "English" }));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(103, 103, 103)
                .addComponent(jLabel7)
                .addContainerGap(142, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(trans, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(75, 75, 75))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(trans, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );

        pro.setText("progress");

        javax.swing.GroupLayout progressLayout = new javax.swing.GroupLayout(progress);
        progress.setLayout(progressLayout);
        progressLayout.setHorizontalGroup(
            progressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 377, Short.MAX_VALUE)
            .addGroup(progressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(progressLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(pro)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        progressLayout.setVerticalGroup(
            progressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 94, Short.MAX_VALUE)
            .addGroup(progressLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(progressLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(pro)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel11)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(db, 0, 146, Short.MAX_VALUE)
                    .addComponent(rt, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(aer, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(od, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(progress, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(209, 209, 209)
                .addComponent(jButton1)
                .addGap(158, 158, 158))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(101, 101, 101)
                        .addComponent(jButton1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(db, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(od, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(53, 53, 53)
                                .addComponent(jLabel9))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(61, 61, 61)
                                .addComponent(aer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(61, 61, 61)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(rt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(progress, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel12.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel12.setText("TRANSFER ANOTHER SONG HERE");

        jLabel13.setBackground(new java.awt.Color(204, 255, 255));
        jLabel13.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel13.setText("TRANSFER FROM PRE-SELECTED LYRICS HERE");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel4))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 1154, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addGap(529, 529, 529))
            .addGroup(layout.createSequentialGroup()
                .addGap(506, 506, 506)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addGap(8, 8, 8)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel12)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        // TODO add your handling code here:
        new search().setVisible(true);
        
        
    }//GEN-LAST:event_jLabel4MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

//CREATION DE LA DATE 
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
            LocalDateTime now=LocalDateTime.now();
            DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd MMMM yyyy à HH'h'mm");
            String formattedDateTimeFrench=now.format(formatter);
            System.out.println(formattedDateTimeFrench);
        // TRANSFER DU DONNEES ACTUEL VERS LA BASE SELECTIONE PAR L UTILASATEUR
        String targetDB=(String) trans.getSelectedItem();
        String initialDB=(String) db.getSelectedItem();
        String ids=(String) rt.getSelectedItem();
        
        String targetURL="jdbc:mysql://localhost:3306/"+targetDB;
        String initURL="jdbc:mysql://localhost:3306/"+initialDB;
        
        System.out.println("INITIAL DATABASE: "+initialDB);
        System.out.println("TARGET DATABASE: "+targetDB);
       
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            //RECUPERATION DE DONNEES DANS LA BASE INITIAL
            Connection connect = DriverManager.getConnection(initURL, "root", "");
            System.out.println("Connected to "+initialDB);

           Statement stm = connect.createStatement();
           String sql = "SELECT hira,sgr,ttl,gnr,propos,orgn,ajout,pic FROM datalyrics WHERE ID=?";
           PreparedStatement pstmt = connect.prepareStatement(sql);
           pstmt.setString(1, ids); // assuming ID is an integer
           ResultSet res =pstmt.executeQuery();
           System.out.println("Recuperation reussi");
           if(res.next()){

                         //AJOUT DES DONNEES DE L ANCIEN BASE VERS LE TARGET
                          Connection connect1 = DriverManager.getConnection(targetURL, "root", "");
                          System.out.println("CONNECTE AU "+targetDB);
                          if(targetDB.equals("")){
                              JOptionPane.showMessageDialog(null,"Sélectionnez une database.","Message",JOptionPane.WARNING_MESSAGE);
                          } else{
                               // Use prepared statements to prevent SQL injection
                         String sql1 = "INSERT INTO datalyrics VALUES (?,?, ?, ?, ?, ?, ?,?,?)";
                         PreparedStatement pstmt1 = connect1.prepareStatement(sql1);
                         pstmt1.setString(1, null);
                         System.out.println(res.getString("sgr"));
                         pstmt1.setString(2, res.getString("sgr"));
                         pstmt1.setString(3, res.getString("ttl"));
                         System.out.println(res.getString("ttl"));
                         pstmt1.setString(4,"from "+initialDB);
                         System.out.println(res.getString("gnr"));
                         pstmt1.setString(5,res.getString("orgn"));
                         System.out.println(res.getString("orgn"));
                         pstmt1.setString(6,formattedDateTimeFrench);
                         System.out.println(formattedDateTimeFrench);
                         pstmt1.setString(7,res.getString("hira"));
                         System.out.println(res.getString("hira"));
                         pstmt1.setString(8, res.getString("propos"));
                         System.out.println(res.getString("propos"));
                         pstmt1.setString(9,res.getString("pic"));
                         System.out.println(res.getString("pic"));
                         pstmt1.executeUpdate();
                         
                        //EFFACER LE DATA DANS LA BASE ACTUEL
                        Connection connect2 = DriverManager.getConnection(initURL, "root", "");
                        String sql3="DELETE FROM datalyrics WHERE id=?";
                        PreparedStatement stmst=connect2.prepareStatement(sql3);
                        stmst.setString(1, ids);
                        stmst.executeUpdate();
                        System.out.println("Deleted");
                        JOptionPane.showMessageDialog(null,"Transfer Done","Message",JOptionPane.INFORMATION_MESSAGE);
                         transfert.super.dispose();
                          }
                        
                    }else{
                         JOptionPane.showMessageDialog(null,"Sélectionnez une ligne à supprimer.","Aucune ligne sélectionnée",JOptionPane.WARNING_MESSAGE);
                    }
        }catch (Exception e){
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void aerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aerActionPerformed
        String targetDB=(String) db.getSelectedItem();
        String ex=(String) aer.getSelectedItem();
        String url="jdbc:mysql://localhost:3306/"+targetDB;
        System.out.println(url);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT id FROM datalyrics where ttl=?" ;
                    PreparedStatement stmt = cnx.prepareStatement(auth);
                    stmt.setString(1,ex);
                    ResultSet res=stmt.executeQuery();
                    System.out.println(res);
                    DefaultComboBoxModel<String> modely=new DefaultComboBoxModel<>();
                    while(res.next()){
                    //RECUPERATION DES DONNES DANS LA BASE 
                 
                    String sfr=res.getString("id");
                    modely.addElement(sfr);
                    }
                    rt.setModel(modely);       
        }catch(Exception e){
            e.printStackTrace();
           
        }        
    }//GEN-LAST:event_aerActionPerformed

    private void dbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dbActionPerformed

       String targetDB=(String) db.getSelectedItem();
       String url="jdbc:mysql://localhost:3306/"+targetDB;
       System.out.println(url);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT sgr FROM datalyrics" ;
                    Statement stm=cnx.createStatement();
                    ResultSet res=stm.executeQuery(auth);
                    System.out.println(res);
                    DefaultComboBoxModel<String> modely=new DefaultComboBoxModel<>();
                    while(res.next()){
                        
                    //RECUPERATION DES DONNES DANS LA BASE 
                    String sfr=res.getString("sgr");
                    modely.addElement(sfr);
                    }
                    od.setModel(modely); 
        }catch(Exception e){
            e.printStackTrace();
        }
    }//GEN-LAST:event_dbActionPerformed

    private void initDBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_initDBActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_initDBActionPerformed

    private void odActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_odActionPerformed
        String targetDB=(String) db.getSelectedItem();
        String ex=(String) od.getSelectedItem();
       String url="jdbc:mysql://localhost:3306/"+targetDB;
       System.out.println(url);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT ttl FROM datalyrics where sgr=?" ;
                    PreparedStatement stmt = cnx.prepareStatement(auth);
                    stmt.setString(1,ex);
                    ResultSet res=stmt.executeQuery();
                    System.out.println(res);
                    DefaultComboBoxModel<String> modely=new DefaultComboBoxModel<>();
                    while(res.next()){
                    //RECUPERATION DES DONNES DANS LA BASE 
                 
                    String sfr=res.getString("ttl");
                    modely.addElement(sfr);
                    }
                    aer.setModel(modely);       
        }catch(Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(rootPane, "No database selected");
        }
      
    }//GEN-LAST:event_odActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
                              
                          //PROGRESSBAR
                         for(int i=1;i<=100;i++){
                             try{
                             Thread.sleep(50);
                             transfert.transBar.setValue(i);   
                             if(i==100){
                             JOptionPane.showMessageDialog(null,"Transfer Done","Message",JOptionPane.INFORMATION_MESSAGE);
                            transfert.super.dispose();
                            new search().setVisible(true); 
                             }
                           }catch(Exception e){
                            System.out.println(e);
                             }    
                         }    
       //CREATION DE LA DATE 
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
            LocalDateTime now=LocalDateTime.now();
            DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd MMMM yyyy à HH'h'mm");
            String formattedDateTimeFrench=now.format(formatter);
            System.out.println(formattedDateTimeFrench);
            
        // TRANSFER DU DONNEES ACTUEL VERS LA BASE SELECTIONE PAR L UTILASATEUR
        String targetDB=(String) trans1.getSelectedItem();
        String initialDB=initDB.getText();
        
        String targetURL="jdbc:mysql://localhost:3306/lyricsdatabase";
        String initURL="jdbc:mysql://localhost:3306/lyricsdatabase";
        
        System.out.println("INITIAL DATABASE: "+initialDB);
        System.out.println("TARGET DATABASE: "+targetDB);
        if(initialDB.equals(targetDB)){
             JOptionPane.showMessageDialog(null,"Base de données initial identique au target. Selectionnez un autre","Message",JOptionPane.WARNING_MESSAGE);
        } else {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            //RECUPERATION DE DONNEES DANS LA BASE INITIAL
            Connection connect = DriverManager.getConnection(initURL, "root", "");
            System.out.println("Connected to "+initialDB);

           Statement stm = connect.createStatement();
           String sql = "SELECT hira,sgr,ttl,gnr,propos,orgn,ajout,pic FROM "+initialDB+" WHERE ID=?";
           PreparedStatement pstmt = connect.prepareStatement(sql);
           pstmt.setString(1, initID.getText()); // assuming ID is an integer
           ResultSet res =pstmt.executeQuery();
           System.out.println("OK");
           if(res.next()){

                         //AJOUT DES DONNEES DE L ANCIEN BASE VERS LE TARGET
                          Connection connect1 = DriverManager.getConnection(targetURL, "root", "");
                          System.out.println("CONNECTE AU "+targetDB);
                          if(targetDB.equals("")){
                              JOptionPane.showMessageDialog(null,"Sélectionnez une database.","Message",JOptionPane.WARNING_MESSAGE);
                          } else{
                               // Use prepared statements to prevent SQL injection
                         String sql1 = "INSERT INTO "+targetDB+" VALUES (?,?, ?, ?, ?, ?, ?,?,?)";
                         PreparedStatement pstmt1 = connect1.prepareStatement(sql1);
                         pstmt1.setString(1, null);
                         System.out.println(res.getString("sgr"));
                         pstmt1.setString(2, res.getString("sgr"));
                         pstmt1.setString(3, res.getString("ttl"));
                         System.out.println(res.getString("ttl"));
                         pstmt1.setString(4,"from "+initialDB);
                         System.out.println(res.getString("gnr"));
                         pstmt1.setString(5,res.getString("orgn"));
                         System.out.println(res.getString("orgn"));
                         pstmt1.setString(6,formattedDateTimeFrench);
                         System.out.println(formattedDateTimeFrench);
                         pstmt1.setString(7,res.getString("hira"));
                         System.out.println(res.getString("hira"));
                         pstmt1.setString(8, res.getString("propos"));
                         System.out.println(res.getString("propos"));
                         pstmt1.setString(9,res.getString("pic"));
                         System.out.println(res.getString("pic"));
                         pstmt1.executeUpdate();
                         
                        //EFFACER LE DATA DANS LA BASE ACTUEL
                        Connection connect2 = DriverManager.getConnection(initURL, "root", "");
                        String sql3="DELETE FROM "+initialDB+" WHERE id=?";
                        PreparedStatement stmst=connect2.prepareStatement(sql3);
                        String ids=initID.getText();
                        stmst.setString(1, ids);
                        stmst.executeUpdate();
                        System.out.println("Deleted");
 
                         
                          }
                        
                    }else{
                         JOptionPane.showMessageDialog(null,"Sélectionnez une ligne à supprimer.","Aucune ligne sélectionnée",JOptionPane.WARNING_MESSAGE);
                    }
        }catch (Exception e){
            e.printStackTrace();
        }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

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
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(login.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> aer;
    private javax.swing.JTextField art;
    private javax.swing.JComboBox<String> db;
    private javax.swing.JTextField initDB;
    private javax.swing.JTextField initID;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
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
    private javax.swing.JPanel jPanel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JComboBox<String> od;
    private javax.swing.JLabel pro;
    private javax.swing.JPanel progress;
    private javax.swing.JComboBox<String> rt;
    private javax.swing.JComboBox<String> trans;
    private javax.swing.JComboBox<String> trans1;
    public static javax.swing.JProgressBar transBar;
    private javax.swing.JTextField ttr;
    // End of variables declaration//GEN-END:variables
}

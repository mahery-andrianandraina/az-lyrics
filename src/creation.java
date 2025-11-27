


import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class creation extends javax.swing.JFrame {
    JTextArea area;
    JTextField ts, tl;
    private JComboBox<String> comboBox;
    private Map<String,String> dbConnections=new HashMap<>();
    public creation() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        propos = new javax.swing.JLabel();
        ds = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        liste = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        restore = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        rest = new javax.swing.JTable();
        art = new javax.swing.JLabel();
        cat = new javax.swing.JComboBox<>();
        comboid = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lyrics Version 26 Sept 2024");
        setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        setLocation(new java.awt.Point(0, 0));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        propos.setFont(new java.awt.Font("Gabriola", 1, 24)); // NOI18N
        propos.setText("    ");

        ds.setFont(new java.awt.Font("Dialog", 2, 14)); // NOI18N
        ds.setText("    ");

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/k.PNG"))); // NOI18N
        jButton2.setToolTipText("Show All");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        liste.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        liste.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CATEGORY", "ID", "ARTIST", "TITRE", "DATE"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(liste);
        if (liste.getColumnModel().getColumnCount() > 0) {
            liste.getColumnModel().getColumn(0).setResizable(false);
            liste.getColumnModel().getColumn(1).setResizable(false);
            liste.getColumnModel().getColumn(2).setResizable(false);
            liste.getColumnModel().getColumn(3).setResizable(false);
        }

        jLabel3.setBackground(new java.awt.Color(255, 0, 51));
        jLabel3.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/c.PNG"))); // NOI18N
        jLabel3.setText("CORBEILLE");

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/ex.PNG"))); // NOI18N
        jButton3.setToolTipText("Export to Excel");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        restore.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/s.PNG"))); // NOI18N
        restore.setToolTipText("Restore");
        restore.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                restoreActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(ds)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(propos))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(577, 577, 577)
                .addComponent(jLabel3)
                .addGap(0, 692, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(75, 75, 75)
                .addComponent(jButton3)
                .addGap(497, 497, 497)
                .addComponent(restore)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addGap(88, 88, 88))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(restore, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(4, 4, 4))
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(86, 86, 86)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ds)
                    .addComponent(propos))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel1.setText("ADVANCED DELETE");

        jLabel4.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N
        jLabel4.setText("<< BACK ");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));
        jPanel2.setForeground(new java.awt.Color(153, 153, 153));

        rest.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        rest.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CATEGORY", "ID", "ARTIST", "TITRE"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(rest);
        if (rest.getColumnModel().getColumnCount() > 0) {
            rest.getColumnModel().getColumn(0).setResizable(false);
            rest.getColumnModel().getColumn(1).setResizable(false);
            rest.getColumnModel().getColumn(3).setResizable(false);
        }

        art.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        art.setText("CATEGORY");

        cat.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "Notes", "Worship", "Malagasy", "Latino", "Bollywood", "French", "English" }));
        cat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                catActionPerformed(evt);
            }
        });

        comboid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboidActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel2.setText("ID");

        jButton1.setText("SHOW ALL");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/res.PNG"))); // NOI18N
        jButton4.setToolTipText("Refresh ");

        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/del.PNG"))); // NOI18N
        jButton5.setToolTipText("Delete");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(art)
                        .addGap(55, 55, 55)
                        .addComponent(cat, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(216, 216, 216)
                        .addComponent(jLabel2)
                        .addGap(53, 53, 53)
                        .addComponent(comboid, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(224, 224, 224)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 260, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(158, 158, 158))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(art)
                            .addComponent(cat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(comboid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2)
                            .addComponent(jButton1))))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 28, Short.MAX_VALUE)
                        .addComponent(jLabel4)
                        .addGap(497, 497, 497)
                        .addComponent(jLabel1)
                        .addGap(0, 618, Short.MAX_VALUE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        // TODO add your handling code here:
        new home().setVisible(true);
        
        
    }//GEN-LAST:event_jLabel4MouseClicked

    private void catActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_catActionPerformed
        String targetDB=(String) cat.getSelectedItem();
        String url="jdbc:mysql://localhost:3306/lyricsdatabase";
       System.out.println(url);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT id FROM "+targetDB ;
                    Statement stm=cnx.createStatement();
                    ResultSet res=stm.executeQuery(auth);
                    System.out.println(res);
                    DefaultComboBoxModel<String> modely=new DefaultComboBoxModel<>();
                    DefaultTableModel model=(DefaultTableModel) rest.getModel();
                    model.setRowCount(0);
                    while(res.next()){
                    //RECUPERATION DES DONNES DANS LA BASE 
                 
                    String id=res.getString("id");
                    modely.addElement(id);
                    }
                    comboid.setModel(modely);
        }catch(Exception e){
            e.printStackTrace();
          
        }
        
    }//GEN-LAST:event_catActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        LocalDateTime now=LocalDateTime.now();
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd MMMM yyyy à HH'h'mm");
        DateTimeFormatter forma=DateTimeFormatter.ofPattern("dd/MMMM/yyyy à HH/h/m");
        String formattedDateTimeFrench=now.format(formatter);
               
        DefaultTableModel model=(DefaultTableModel) rest.getModel();
        int selectedRow = rest.getSelectedRow();
        //Vérifie si une ligne est sélectionnée
        if (selectedRow != -1) {
            //effacer dans la base
            String db=rest.getValueAt(selectedRow,0).toString();
            String id=rest.getValueAt(selectedRow,1).toString();
            String url="jdbc:mysql://localhost:3306/lyricsdatabase";
            try{
               Class.forName("com.mysql.cj.jdbc.Driver");
               System.out.println("driver");
               Connection cnx=DriverManager.getConnection(url,"root","");              
               System.out.println("Vous etes connecté"); 

               String sql = "SELECT hira,sgr,ttl,gnr,propos,orgn,ajout,pic FROM "+db+" WHERE ID=?";
               PreparedStatement stm=cnx.prepareStatement(sql);
               stm.setString(1, id);
               ResultSet res =stm.executeQuery();
               int choice=JOptionPane.showConfirmDialog(null,"Are you sure to delete this lyrics ?" , "Confirmation", JOptionPane.YES_NO_OPTION);
               if (choice==JOptionPane.YES_OPTION){
               if(res.next()){
                   Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/lyricsdatabase", "root", "");
                   String sql1 = "INSERT INTO corbeille VALUES (?,?, ?, ?, ?, ?, ?,?,?)";
                         PreparedStatement pstmt1 = connect.prepareStatement(sql1);
                         pstmt1.setString(1, id);
                         pstmt1.setString(2, res.getString("sgr"));
                         pstmt1.setString(3, res.getString("ttl"));
                         pstmt1.setString(4,db);
                         pstmt1.setString(5,res.getString("orgn"));
                         pstmt1.setString(6,formattedDateTimeFrench);
                         pstmt1.setString(7,res.getString("hira"));
                         pstmt1.setString(8, res.getString("propos"));
                         pstmt1.setString(9,res.getString("pic"));
                         pstmt1.executeUpdate();     
                         Connection connect2 = DriverManager.getConnection(url, "root", "");
                        String sql3="DELETE FROM "+db+" WHERE id=?";
                        PreparedStatement stmst=connect2.prepareStatement(sql3);
                        stmst.setString(1, id);
                        stmst.executeUpdate();  
               }
                   
                  //ajout du liste dans un autre tableau
             int modelRow = rest.convertRowIndexToModel(selectedRow);
             String data=rest.getValueAt(selectedRow,0).toString();
             String uds=rest.getValueAt(selectedRow,1).toString();
             String arts=rest.getValueAt(selectedRow,2).toString();
             String ttg=rest.getValueAt(selectedRow,3).toString();
             DefaultTableModel modely=(DefaultTableModel) liste.getModel();
             String tab[]={data,uds,arts,ttg,"Deleted on "+formattedDateTimeFrench};
                    modely.addRow(tab);
             
               System.out.println("Deleted Successfully ");
               model.removeRow(selectedRow);
               JOptionPane.showMessageDialog(null,"Moved to corbeille ","Message",JOptionPane.INFORMATION_MESSAGE); 
               }
               else{
                   System.out.println("Cancel delete");
               }
             }catch(Exception e){
                 JOptionPane.showMessageDialog(null,e , "ERROR",JOptionPane.ERROR_MESSAGE);
                 e.printStackTrace();
             }
            
        } else{
            JOptionPane.showMessageDialog(null,"Sélectionnez un titre.","Aucune titre sélectionnée",JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void comboidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboidActionPerformed
        String targetDB=(String)cat.getSelectedItem();
        String targetid=(String) comboid.getSelectedItem();
        System.out.println(targetid);
        String url="jdbc:mysql://localhost:3306/lyricsdatabase";
        System.out.println(url);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT *FROM "+targetDB+" WHERE id=?" ;
                    PreparedStatement stm=cnx.prepareStatement(auth);
                    stm.setInt(1, Integer.parseInt(targetid));
                    System.out.println("ID = "+targetid);
                    ResultSet res=stm.executeQuery();
                    DefaultTableModel model=(DefaultTableModel) rest.getModel();
                    model.setRowCount(0);
                    while(res.next()){
                    //RECUPERATION DES DONNES DANS LA BASE 
                    String id=res.getString("id");
                    String tist=res.getString("sgr");
                    String ttr=res.getString("ttl");
                    String bum=res.getString("ajout");
                    String str=res.getString("gnr");
                    String tab[]={targetDB,id,tist,ttr,bum,str};
                    model.addRow(tab);
                    }
        }catch(Exception e){
            e.printStackTrace();
       
        }
    }//GEN-LAST:event_comboidActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
         String targetDB=(String) cat.getSelectedItem();
         String url="jdbc:mysql://localhost:3306/lyricsdatabase";
         System.out.println(url);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT *FROM "+targetDB ;
                    Statement stm=cnx.createStatement();
                    ResultSet res=stm.executeQuery(auth);
                    DefaultTableModel model=(DefaultTableModel) rest.getModel();
                    model.setRowCount(0);
                    while(res.next()){
                    //RECUPERATION DES DONNES DANS LA BASE 
                    String id=res.getString("id");
                    String tist=res.getString("sgr");
                    String ttr=res.getString("ttl");
                    String bum=res.getString("ajout");
                    String str=res.getString("gnr");
                    String tab[]={targetDB,id,tist,ttr,bum,str};
                    model.addRow(tab);
                    }
        }catch(Exception e){
            e.printStackTrace();
           
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        LocalDateTime now=LocalDateTime.now();
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd MMMM yyyy à HH'h'mm");
        DateTimeFormatter forma=DateTimeFormatter.ofPattern("dd/MMMM/yyyy à HH/h/m");
        String formattedDateTimeFrench=now.format(formatter);
        String nomDuFichier="Delete Liste on "+formattedDateTimeFrench;
        HSSFWorkbook workbook=new HSSFWorkbook();
        HSSFSheet sheet = workbook.createSheet("Delete");
        DefaultTableModel model=(DefaultTableModel) liste.getModel();
        
        //En tete du fichier excel
        HSSFRow row=sheet.createRow(0);
        for(int i=0;i<liste.getColumnCount();i++){
            row.createCell((short) i).setCellValue(liste.getColumnName(i));
        }
        // Créer un style pour les cellules de données
       HSSFCellStyle dataCellStyle = workbook.createCellStyle();
       dataCellStyle.setWrapText(true);
       
        //ECRIRE LES DONEES DANS EXCEL 
        for(int i=0;i<model.getRowCount();i++){
            row=sheet.createRow(i+1);
            for(int j=0;j<model.getColumnCount();j++){
                row.createCell((short) j).setCellValue(model.getValueAt(i,j).toString());
            }
        }
        try(FileOutputStream outputStream=new FileOutputStream(nomDuFichier+".xls")){
          
            workbook.write(outputStream);
            JOptionPane.showMessageDialog(rootPane, "Exporté vers C:\\Users\\BEST\\lyrics\\"+nomDuFichier+".xls");
        } catch (IOException ex) {
            Logger.getLogger(search.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
   //SHOW ALL DATA IN OORBEILLE
   try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection("jdbc:mysql://localhost:3306/lyricsdatabase","root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT *FROM corbeille" ;
                    Statement stm=cnx.createStatement();
                    ResultSet res=stm.executeQuery(auth);
                    DefaultTableModel model=(DefaultTableModel) liste.getModel();
                    model.setRowCount(0);
                    while(res.next()){
                    //RECUPERATION DES DONNES DANS LA BASE 
                    String id=res.getString("id");
                    String tist=res.getString("sgr");
                    String ttr=res.getString("ttl");
                    String bum=res.getString("ajout");
                    String str=res.getString("gnr");
                    String mp=res.getString("orgn");
                    if(mp.isEmpty()){
                        String audio="No";
                        String tab[]={str,id,tist,ttr,bum,audio};
                    model.addRow(tab);
                    }else{
                        String audio="Yes";
                        String tab[]={str,id,tist,ttr,bum,audio};
                        model.addRow(tab);
                    }
                    
                    }
        }catch(ClassNotFoundException | SQLException e){
        }

       
    }//GEN-LAST:event_jButton2ActionPerformed

    private void restoreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_restoreActionPerformed
        creation.super.dispose();
        new corbeille().setVisible(true);
        

       
    }//GEN-LAST:event_restoreActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        setLocationRelativeTo(null);
    }//GEN-LAST:event_formWindowOpened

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
    private javax.swing.JLabel art;
    private javax.swing.JComboBox<String> cat;
    private javax.swing.JComboBox<String> comboid;
    private javax.swing.JLabel ds;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable liste;
    private javax.swing.JLabel propos;
    private javax.swing.JTable rest;
    private javax.swing.JButton restore;
    // End of variables declaration//GEN-END:variables
}

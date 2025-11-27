import java.awt.Desktop;
import java.awt.HeadlessException;
import java.awt.print.PrinterException;
import java.io.File;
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
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
//IMPORT NECESSAIRE POUR ITEXT CORE
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import java.awt.Color;
import java.awt.Graphics;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import javax.swing.JPanel;


public class bySinger extends javax.swing.JFrame {
    private class chargement extends JPanel{
        private int angle=0;
        @Override
        protected void paintComponent(Graphics g){
           super.paintComponent(g);
           int larg=getWidth();
           int haut=getHeight();
           
           //dessin de cercle en rotation
           g.setColor(Color.blue);
           g.fillOval(larg/2-20,haut/2-20,40,40);
           
        }
        public void anime(){
            angle++;
            repaint();
        }
    }
    JTextArea area;
    JTextField ts, tl;
    JComboBox db;
    private JComboBox<String> comboBox;
    private final Map<String,String> dbConnections=new HashMap<>();
    public bySinger() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        propos = new javax.swing.JLabel();
        ds = new javax.swing.JLabel();
        info = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        information = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        sc = new javax.swing.JTextField();
        serc = new javax.swing.JButton();
        base = new javax.swing.JComboBox<>();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        exc = new javax.swing.JButton();
        exc1 = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        chargement = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lyrics Version 26 Sept 2024");
        setLocation(new java.awt.Point(0, 0));

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        propos.setFont(new java.awt.Font("Gabriola", 1, 24)); // NOI18N
        propos.setText("    ");

        ds.setFont(new java.awt.Font("Dialog", 2, 14)); // NOI18N
        ds.setText("    ");

        info.setFont(new java.awt.Font("Castellar", 1, 24)); // NOI18N
        info.setText(" ");

        jLabel5.setText("Copyright 2025");

        information.setText("..");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(info, javax.swing.GroupLayout.PREFERRED_SIZE, 496, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(250, 250, 250)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ds)
                            .addComponent(propos))
                        .addContainerGap(567, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(information)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(583, 583, 583)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(info)
                .addGap(49, 49, 49)
                .addComponent(information)
                .addGap(349, 349, 349)
                .addComponent(jLabel5)
                .addGap(209, 209, 209)
                .addComponent(propos)
                .addGap(142, 142, 142)
                .addComponent(ds))
        );

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel1.setText("READ LYRICS");

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));

        jLabel2.setFont(new java.awt.Font("Dialog", 2, 12)); // NOI18N
        jLabel2.setText("Type The Title Of The Song ");

        serc.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        serc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/vvv.PNG"))); // NOI18N
        serc.setText("Search");
        serc.setEnabled(false);
        serc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sercActionPerformed(evt);
            }
        });

        base.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "Notes", "Worship", "Malagasy", "Latino", "Bollywood", "French", "English" }));
        base.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                baseActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(serc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sc)
                    .addComponent(base, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sc, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(base, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(serc, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(204, 204, 255));
        jPanel4.setFocusCycleRoot(true);
        jPanel4.setFocusable(false);

        table.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ARTIST", "TITRE"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setEnabled(false);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setResizable(false);
            table.getColumnModel().getColumn(1).setResizable(false);
        }

        exc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/ex.PNG"))); // NOI18N
        exc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                excActionPerformed(evt);
            }
        });

        exc1.setText("SHOW");
        exc1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exc1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 882, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(48, 48, 48)
                .addComponent(exc1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(exc, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 146, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(exc1)
                    .addComponent(exc))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel4.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N
        jLabel4.setText("<< BACK ");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout chargementLayout = new javax.swing.GroupLayout(chargement);
        chargement.setLayout(chargementLayout);
        chargementLayout.setHorizontalGroup(
            chargementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 610, Short.MAX_VALUE)
        );
        chargementLayout.setVerticalGroup(
            chargementLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 31, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(27, 27, 27)
                                .addComponent(jLabel4)
                                .addGap(549, 549, 549)
                                .addComponent(jLabel1))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(397, 397, 397)
                                .addComponent(chargement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(chargement, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void sercActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sercActionPerformed
            //RECUPERATION DE CHOIX DE LA LISTE DE GENRE 
    String database=(String) base.getSelectedItem();
    String url="jdbc:mysql://localhost:3306/"+database;
    System.out.println(url);
        try (
        Connection cnx = DriverManager.getConnection(url, "root", "");
        PreparedStatement pstmt = cnx.prepareStatement("SELECT * FROM datalyrics WHERE ttl LIKE ?");
    ) {
        String searchTerm = "%" + sc.getText() + "%";
        pstmt.setString(1, searchTerm);

        try (ResultSet res = pstmt.executeQuery()) {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            if(searchTerm.equals("")){
                  JOptionPane.showMessageDialog(rootPane, "Please enter some words");
            
           }
            else{
                while (res.next()) {
                // Récupération des données dans la base
                String id = res.getString("id");
                String tist = res.getString("sgr");
                String ttr = res.getString("ttl");
                String bum = res.getString("ajout");
                String str=res.getString("gnr");
                String au = res.getString("orgn");
                if(au.isEmpty()){
                   String tabData[]={id,tist,ttr,bum,str,"No"};
                   model.addRow(tabData); 
                }else{
                        String tabData[] = {id, tist, ttr, bum,str,"Yes"};
                        model.addRow(tabData);
                     } 
                
                System.out.println("Resultat affiché");
            } 
            }
        } catch (SQLException e) {
            // Gestion de l'exception lors de l'exécution de la requête
             JOptionPane.showMessageDialog(rootPane, "Not found");
        }
    } catch (SQLException e) {
        // Gestion de l'exception lors de la connexion à la base de données
        JOptionPane.showMessageDialog(rootPane, "No database selected");
    }
    }//GEN-LAST:event_sercActionPerformed

    private void jLabel4MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel4MouseClicked
        // TODO add your handling code here:
   
        new welcome().setVisible(true);
        
        
    }//GEN-LAST:event_jLabel4MouseClicked

    private void baseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_baseActionPerformed
       String targetDB=(String) base.getSelectedItem();
       if (targetDB.isEmpty()){
           serc.setEnabled(false);
       }else{
           serc.setEnabled(true); 
           table.setEnabled(true);
       }

       String url="jdbc:mysql://localhost:3306/"+targetDB;
       System.out.println(url);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT * FROM datalyrics ";
                    Statement stm=cnx.createStatement();
                    ResultSet res=stm.executeQuery(auth);
                    while(res.next()){
                        String id=res.getString("id");
                        System.out.print(id+",");
                        String tab[]={};
                        
                       
                    }
        }catch(ClassNotFoundException | SQLException e){
        }

    }//GEN-LAST:event_baseActionPerformed

    private void excActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_excActionPerformed
        // TODO add your handling code here:
        int choice=JOptionPane.showConfirmDialog(null,"This action will an excel fil contain. Do you want to continue ? " , "Confirmation", JOptionPane.YES_NO_OPTION);
           if(choice==JOptionPane.YES_OPTION){
               String database=(String) base.getSelectedItem();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        LocalDateTime now=LocalDateTime.now();
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd MMMM yyyy à HH'h'mm");
        DateTimeFormatter forma=DateTimeFormatter.ofPattern("dd/MMMM/yyyy à HH/h/m");
        String formattedDateTimeFrench=now.format(formatter);
        String nomDuFichier=database+" exporté le "+formattedDateTimeFrench;
        String filePath="D:\\Documents\\LYRICS.JAVA\\Excel Report";
        HSSFWorkbook workbook=new HSSFWorkbook();
        HSSFSheet sheet = workbook.createSheet(database);
        DefaultTableModel model=(DefaultTableModel) table.getModel();
        
        //En tete du fichier excel
        HSSFRow row=sheet.createRow(0);
        for(int i=0;i<table.getColumnCount();i++){
            row.createCell((short) i).setCellValue(table.getColumnName(i));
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
            JOptionPane.showMessageDialog(rootPane, "Exporté vers D:\\Documents\\LYRICS.JAVA\\Excel Report"+nomDuFichier+".xls");
        } catch (IOException ex) {
            Logger.getLogger(search.class.getName()).log(Level.SEVERE, null, ex);
        }
    } else{
               System.out.println("Excel Annulé");
           }
        
    }//GEN-LAST:event_excActionPerformed

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        // TODO add your handling code here:
        DefaultTableModel model=(DefaultTableModel) table.getModel();
        int selectedRow = table.getSelectedRow();
    }//GEN-LAST:event_tableMouseClicked

    private void exc1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exc1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_exc1ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> {
            new login().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> base;
    private javax.swing.JPanel chargement;
    private javax.swing.JLabel ds;
    private javax.swing.JButton exc;
    private javax.swing.JButton exc1;
    private javax.swing.JLabel info;
    private javax.swing.JLabel information;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel propos;
    private javax.swing.JTextField sc;
    private javax.swing.JButton serc;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}

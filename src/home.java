
import java.awt.HeadlessException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;


public class home extends javax.swing.JFrame {
    private JComboBox<String> comboBox;
    private Map<String,String> dbConnections=new HashMap<>();
    
    public home() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        field1 = new javax.swing.JTextField();
        field2 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        buttonsave = new javax.swing.JButton();
        search = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        choice = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        mp3 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        field7 = new javax.swing.JTextArea();
        jLabel9 = new javax.swing.JLabel();
        poc = new javax.swing.JTextField();

        setTitle("ADD LYRICS");
        setLocation(new java.awt.Point(0, 0));
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Gill Sans Ultra Bold Condensed", 1, 18)); // NOI18N
        jLabel4.setText("ADD LYRICS");

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel5.setText("SINGER ");

        jLabel6.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel6.setText("GENRE");

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jButton1.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/res.PNG"))); // NOI18N
        jButton1.setToolTipText("Reset");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        buttonsave.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        buttonsave.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/sav.PNG"))); // NOI18N
        buttonsave.setToolTipText("Save");
        buttonsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonsaveActionPerformed(evt);
            }
        });

        search.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        search.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/bb.PNG"))); // NOI18N
        search.setToolTipText("Library");
        search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(search)
                .addGap(374, 374, 374)
                .addComponent(buttonsave)
                .addGap(89, 89, 89))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buttonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(search, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        jButton2.setText("FROM EXCEL");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel7.setText("TITLE");

        choice.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "Latino", "Notes", "Worship", "Malagasy", "Bollywood", "French", "English" }));
        choice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                choiceActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel8.setText("AUDIO");

        field7.setColumns(20);
        field7.setRows(5);
        jScrollPane1.setViewportView(field7);

        jLabel9.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        jLabel9.setText("POCHETTE");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addComponent(jButton2))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(field1, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(111, 111, 111)
                                .addComponent(jLabel7)
                                .addGap(32, 32, 32)
                                .addComponent(field2, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(105, 105, 105)
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(choice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 362, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel1)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel9)
                                        .addGap(190, 190, 190)))))
                        .addGap(25, 25, 25)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(mp3, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(poc, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(275, 275, 275))))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(jButton2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jLabel4)))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(field1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel7)
                    .addComponent(field2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(poc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(choice, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(mp3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(29, 29, 29)
                .addComponent(jLabel1)
                .addGap(49, 49, 49)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 354, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buttonsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonsaveActionPerformed
    
    //CREATION DE LA DATE 
    SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
    LocalDateTime now=LocalDateTime.now();
    DateTimeFormatter formatter=DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
    String formattedDateTimeFrench=now.format(formatter);
    System.out.println(formattedDateTimeFrench);
    
    //RECUPERATION DE CHOIX DE LA LISTE DE GENRE 
    String database=(String) choice.getSelectedItem();
    String url="jdbc:mysql://localhost:3306/lyricsdatabase";
    System.out.println(url);
    try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection connect = DriverManager.getConnection(url, "root", "");
    System.out.println("Connected to LYRICS");

    Statement stm = connect.createStatement();

    // Use prepared statements to prevent SQL injection
    String sql = "INSERT INTO "+database+" VALUES (?,?, ?, ?, ?, ?, ?, ?,?)";
    PreparedStatement pstmt = connect.prepareStatement(sql);
    pstmt.setString(1, null);
    pstmt.setString(2, field1.getText());
    pstmt.setString(3, field2.getText());
    pstmt.setString(4, "New Add");
    String audio=mp3.getText();
    //ENLEVER LES GUILLEMET AU DEBUT ET A LA FIN DE LIEN 
    char first=audio.charAt(0);
    char last=audio.charAt(audio.length()-1);
    System.out.println("first : "+first);
    System.out.println("last :"+last);
    String mp31=audio.substring(1,audio.length()-1);
    System.out.println(mp31);
    pstmt.setString(5, mp31);
    pstmt.setString(6, formattedDateTimeFrench);
    pstmt.setString(7, field7.getText());
    pstmt.setString(8, "");
    pstmt.setString(9, "");
    if(field1.getText().equals("") ||field2.getText().equals("") ||field7.getText().equals("")||mp3.getText().equals("")){
        JOptionPane.showMessageDialog(rootPane, "Missing Information");
    } else {
        int rowsAffected = pstmt.executeUpdate();
        System.out.println("Lyrics added successfully to "+database);
        JOptionPane.showMessageDialog(rootPane, "Lyrics added succesfully to "+database);
        
    //CREATION DU MAIL
                   // CREATION D UN EMAIL 
           
           //CONFIGURATION DES PROPRIETES
           Properties props=new Properties();
           props.put("mail.smtp.host","smtp.gmail.com");
           props.put("mail.smtp.port","587");
           props.put("mail.smtp.auth","true");
           props.put("mail.smtp.starttls.enable","true");
           
           String myEmail="maheryelo2@gmail.com";
           String pwd="sqeh aofs toup hmmd";
           
           //CREATION DE LA SESSION
           Session session=Session.getInstance(props,new Authenticator(){
               protected PasswordAuthentication getPasswordAuthentication(){
                   return new PasswordAuthentication(myEmail,pwd);
                   
               }
           });
           
           try{
             
              //CREATION DE MESSAGE
             Message message=new MimeMessage(session);
             message.setFrom(new InternetAddress("maheryelo2@gmail.com"));
             message.setRecipients(Message.RecipientType.TO, new InternetAddress[]{
                 new InternetAddress("maheryelo2@gmail.com")
             });
             message.setSubject(field1.getText()+" - "+field2.getText());
             BodyPart messageBodyPart=new MimeBodyPart();
             //FANAMBOARANA ANLE TEXT MBA HIDINA ANDALANA REHEFA ANATY MAIL
             StringBuilder content= new StringBuilder();
             content.append("Hi,").append(System.getProperty("line.separator"));
             content.append("Below song has been add successfully to your playlist").append(System.getProperty("line.separator"));
             content.append("  - Singer : ").append(field1.getText()).append(System.getProperty("line.separator"));
             content.append("  - Tittle: ").append(field2.getText()).append(System.getProperty("line.separator"));
             content.append("  - Tittle: ").append(choice.getSelectedItem().toString()).append(System.getProperty("line.separator"));
             content.append("Best Regards").append(System.getProperty("line.separator"));
             content.append("Lyrics 1.0").append(System.getProperty("line.separator"));
             message.setText(content.toString());
             Transport.send(message); 
          
           }catch(MessagingException e){
               System.out.println(e.getMessage());
               JOptionPane.showMessageDialog(null,e.getMessage(),"ERROR",JOptionPane.WARNING_MESSAGE);
               session.setDebug(true);
           }
    }

    pstmt.close();
    connect.close();
         field1.setText("");
        field2.setText("");
        field7.setText("");
        mp3.setText("");
        choice.setSelectedItem("");
} catch (ClassNotFoundException | SQLException e) {
    e.printStackTrace();
    JOptionPane.showMessageDialog(rootPane, e);
}
    }//GEN-LAST:event_buttonsaveActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        field1.setText("");
        field2.setText("");
        field7.setText("");
    }//GEN-LAST:event_jButton1ActionPerformed

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed
        // TODO add your handling code here:
        home.super.dispose();
        new search().setVisible(true);
    }//GEN-LAST:event_searchActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        @SuppressWarnings("rawtypes")
        ArrayList<String> values = new ArrayList<String>();
        try{
           InputStream input= new FileInputStream("Classeur1.xls");
           POIFSFileSystem fs=new POIFSFileSystem((input));
           HSSFWorkbook wb= new HSSFWorkbook(fs);
           HSSFSheet sheet= wb.getSheetAt(0);
           Iterator rows=sheet.rowIterator();           
           while(rows.hasNext()){
               values.clear();
               HSSFRow row=(HSSFRow) rows.next();
               Iterator cells=row.cellIterator();
               while(cells.hasNext()){
                   HSSFCell cell=(HSSFCell) cells.next();
                   values.add(cell.getStringCellValue());
               }
               try{
                   Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection("jdbc:mysql://localhost/excel","root","");
                    System.out.println("Vous etes connecté");
                    String sql = "INSERT INTO io (id,artiste,titre,date) VALUES (?,?,?,?)";
                    PreparedStatement pstmt = cnx.prepareStatement(sql);
                    pstmt.setString(1, values.get(0));
                    pstmt.setString(2, values.get(1));
                    pstmt.setString(3, values.get(2));
                    pstmt.setString(4, values.get(3));
                    int count =pstmt.executeUpdate();
                    
               }catch(ClassNotFoundException | SQLException e){
               }
                JOptionPane.showMessageDialog(rootPane, "Importation terminé");
           }
           
        }catch(HeadlessException | IOException e){
        }
           
    }//GEN-LAST:event_jButton2ActionPerformed

    private void choiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_choiceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_choiceActionPerformed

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
    private javax.swing.JButton buttonsave;
    private javax.swing.JComboBox<String> choice;
    private javax.swing.JTextField field1;
    private javax.swing.JTextField field2;
    private javax.swing.JTextArea field7;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField mp3;
    private javax.swing.JTextField poc;
    private javax.swing.JButton search;
    // End of variables declaration//GEN-END:variables
}

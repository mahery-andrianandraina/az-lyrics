
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Properties;
import java.util.Random;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.swing.JOptionPane;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author BEST
 */
public class singup extends javax.swing.JFrame {
    //CREATION DE CODE DE VALIDATION
       Random random=new Random();
       int validationCode=random.nextInt(9000)+1000;
       
       
       
    public singup() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        principal = new javax.swing.JPanel();
        infoUser = new javax.swing.JPanel();
        next = new javax.swing.JButton();
        name = new javax.swing.JTextField();
        first = new javax.swing.JTextField();
        mailbox = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        gender = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        confpwd1 = new javax.swing.JPasswordField();
        newpwd1 = new javax.swing.JPasswordField();
        codeConfirm = new javax.swing.JPanel();
        code = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("CREATE ACCOUNT");
        setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        principal.setBackground(new java.awt.Color(204, 255, 255));
        principal.setLayout(new java.awt.CardLayout());

        infoUser.setBackground(new java.awt.Color(204, 204, 255));

        next.setText("NEXT");
        next.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nextActionPerformed(evt);
            }
        });

        jLabel1.setText("First Name");

        jLabel3.setText("Mail");

        jLabel4.setText("Last Name");

        jLabel5.setText("Gender");

        gender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "Male", "Female" }));
        gender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                genderActionPerformed(evt);
            }
        });

        jLabel6.setText("New Password");

        jLabel7.setText("Confirm Password");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel8.setText("PLEASE FILL ALL FORMS ");

        javax.swing.GroupLayout infoUserLayout = new javax.swing.GroupLayout(infoUser);
        infoUser.setLayout(infoUserLayout);
        infoUserLayout.setHorizontalGroup(
            infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(infoUserLayout.createSequentialGroup()
                .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(infoUserLayout.createSequentialGroup()
                        .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(infoUserLayout.createSequentialGroup()
                                .addGap(78, 78, 78)
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, infoUserLayout.createSequentialGroup()
                                .addContainerGap(90, Short.MAX_VALUE)
                                .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel5))
                                .addGap(41, 41, 41)))
                        .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(first)
                            .addComponent(gender, 0, 270, Short.MAX_VALUE)
                            .addComponent(name)
                            .addComponent(next, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(newpwd1)
                            .addComponent(confpwd1)))
                    .addGroup(infoUserLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(mailbox, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(95, 95, 95))
            .addGroup(infoUserLayout.createSequentialGroup()
                .addGap(200, 200, 200)
                .addComponent(jLabel8)
                .addContainerGap(205, Short.MAX_VALUE))
        );
        infoUserLayout.setVerticalGroup(
            infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, infoUserLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(name, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(29, 29, 29)
                .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(first, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(32, 32, 32)
                .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(mailbox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(newpwd1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 27, Short.MAX_VALUE)
                .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(confpwd1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(infoUserLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(60, 60, 60)
                .addComponent(next)
                .addGap(49, 49, 49))
        );

        principal.add(infoUser, "card2");

        codeConfirm.setBackground(new java.awt.Color(204, 204, 255));

        jLabel2.setText("Confirmation Code");

        jButton2.setText("FINALIZE");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout codeConfirmLayout = new javax.swing.GroupLayout(codeConfirm);
        codeConfirm.setLayout(codeConfirmLayout);
        codeConfirmLayout.setHorizontalGroup(
            codeConfirmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, codeConfirmLayout.createSequentialGroup()
                .addContainerGap(139, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(codeConfirmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, 132, Short.MAX_VALUE)
                    .addComponent(code))
                .addGap(204, 204, 204))
        );
        codeConfirmLayout.setVerticalGroup(
            codeConfirmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(codeConfirmLayout.createSequentialGroup()
                .addGap(196, 196, 196)
                .addGroup(codeConfirmLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(code, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(60, 60, 60)
                .addComponent(jButton2)
                .addContainerGap(144, Short.MAX_VALUE))
        );

        principal.add(codeConfirm, "card3");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 602, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(principal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 465, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(principal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void nextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nextActionPerformed
       
      //RECUPERATION DES DONNEES   
      String nom=name.getText();
      String prenom=first.getText();
      String mail=mailbox.getText();
      String genre=gender.getSelectedItem().toString();
      System.out.println(validationCode);
      if(nom.equals("") ||prenom.equals("") ||mail.equals("")||genre.equals("")||newpwd1.getText().equals("")||confpwd1.getText().equals("")){
        JOptionPane.showMessageDialog(rootPane, "Please fill all forms");
      }else if(confpwd1.getText() == null ? newpwd1.getText() != null : !confpwd1.getText().equals(newpwd1.getText())){
         JOptionPane.showMessageDialog(null,"Password Not Same","Mail",JOptionPane.ERROR_MESSAGE); 
      }else{
         
       //CONFIGURATION DES PROPRIETES
           Properties props=new Properties();
           props.put("mail.smtp.host","smtp.gmail.com");
           props.put("mail.smtp.port","587");
           props.put("mail.smtp.auth","true");
           props.put("mail.smtp.starttls.enable","true");
           
           String myEmail="noreplylyrics@gmail.com";
           String pwd="psbh aocp kucj mlao";
           
           //CREATION DE LA SESSION
           Session session=Session.getInstance(props,new Authenticator(){
               protected PasswordAuthentication getPasswordAuthentication(){
                   return new PasswordAuthentication(myEmail,pwd);
                   
               }
           });
           
           try{
             
              //CREATION DE MESSAGE
             Message message=new MimeMessage(session);
             message.setFrom(new InternetAddress("noreplylyrics@gmail.com"));
             message.setRecipients(Message.RecipientType.TO, new InternetAddress[]{
                 new InternetAddress(mail)
             });
             message.setSubject("LYRICS : Validation Code");
             message.setText(validationCode+" is your validation code");
 
            Transport.send(message);
          //ENVOIE DU MESSAGE
          System.out.println("Mail sent successfully to "+mail);
          JOptionPane.showMessageDialog(null,"A Validation Code Has Been Sent to "+mail,"Mail",JOptionPane.INFORMATION_MESSAGE);
           
          
          // AFFICHAGE DU PANEL SUIVANT
     
          principal.removeAll();
          principal.add(codeConfirm);
          principal.repaint();
          principal.revalidate();
          

           }catch(MessagingException e){
               System.out.println(e.getMessage());
               JOptionPane.showMessageDialog(null,e,"Mail",JOptionPane.WARNING_MESSAGE);
                System.out.println("Mail not sent");
               session.setDebug(true);
           }  
      }

    }//GEN-LAST:event_nextActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
                  //ENTREE DU CODE DE VALIDATION
          
          if(Integer.parseInt(code.getText())==validationCode){
              //CREATION DU NOM D'UTILISATEUR
              String username="@"+name.getText().toLowerCase().substring(0, 4)+"."+first.getText().toLowerCase().substring(0,4)+"."+validationCode;
              
              //AJOUT DES INFORMATION DANS LA BASE DE DONNEES
              try{
                  Class.forName("com.mysql.cj.jdbc.Driver");
                  Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/lyricsdatabase", "root", "");
                  System.out.println("Connected to lyricsdatabase");
                  // Use prepared statements to prevent SQL injection
                  String sql = "INSERT INTO userinfo VALUES (?,?,?,?,?,?,?)";
                  PreparedStatement pstmt = connect.prepareStatement(sql);
                  pstmt.setString(1, null);
                  pstmt.setString(2, name.getText());
                  pstmt.setString(3, first.getText());
                  pstmt.setString(4, mailbox.getText());
                  pstmt.setString(5, confpwd1.getText());
                  pstmt.setString(6, gender.getSelectedItem().toString());
                  pstmt.setString(7, username);
                  pstmt.executeUpdate();
                  
               //ENVOIE DES INFORMATION PAR MAIL 
              //CONFIGURATION DES PROPRIETES
           Properties props=new Properties();
           props.put("mail.smtp.host","smtp.gmail.com");
           props.put("mail.smtp.port","587");
           props.put("mail.smtp.auth","true");
           props.put("mail.smtp.starttls.enable","true");
           
           String myEmail="noreplylyrics@gmail.com";
           String pwd="psbh aocp kucj mlao";
           
           //CREATION DE LA SESSION
           Session session=Session.getInstance(props,new Authenticator(){
               protected PasswordAuthentication getPasswordAuthentication(){
                   return new PasswordAuthentication(myEmail,pwd);
                   
               }
           });
             try{
             
              //CREATION DE MESSAGE
             Message message=new MimeMessage(session);
             message.setFrom(new InternetAddress("noreplylyrics@gmail.com"));
             message.setRecipients(Message.RecipientType.TO, new InternetAddress[]{
                 new InternetAddress(mailbox.getText())
             });
             message.setSubject("Account Information");
             BodyPart messageBodyPart=new MimeBodyPart();
             
             //FANAMBOARANA ANLE TEXT MBA HIDINA ANDALANA REHEFA ANATY MAIL
             StringBuilder content= new StringBuilder();
             content.append("Hi ").append(first.getText()).append(System.getProperty("line.separator"));
             content.append("Please be informed that your account has been created succesfully").append(System.getProperty("line.separator"));
             content.append("  - Username : ").append(username).append(System.getProperty("line.separator"));
             content.append("  - Password : ").append(confpwd1.getText()).append(System.getProperty("line.separator"));
             content.append("Best Regards").append(System.getProperty("line.separator"));
             content.append("Lyrics 1.0").append(System.getProperty("line.separator"));
             
             messageBodyPart.setText(content.toString());
             Multipart multipart=new MimeMultipart();
             multipart.addBodyPart(messageBodyPart);
             message.setContent(multipart);
             Transport.send(message);
             System.out.println("Mail sent successfully to "+mailbox.getText());
             JOptionPane.showMessageDialog(null,"Account Created Successfully. Your Account Information Has Been Sent To Your Mail","Account Creation",JOptionPane.INFORMATION_MESSAGE);
           }catch(MessagingException e){
               System.out.println(e.getMessage());
               JOptionPane.showMessageDialog(null,e,"Mail",JOptionPane.WARNING_MESSAGE);
                System.out.println("Mail not sent");
               session.setDebug(true);
           }     
               }
              catch(Exception e){
                 JOptionPane.showMessageDialog(null,e,"Error",JOptionPane.WARNING_MESSAGE);
              }
              
              
           //
          } else{
             JOptionPane.showMessageDialog(null,"Code not valide","Message",JOptionPane.ERROR_MESSAGE); 
          }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void genderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_genderActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_genderActionPerformed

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
            java.util.logging.Logger.getLogger(singup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(singup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(singup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(singup.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new singup().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField code;
    private javax.swing.JPanel codeConfirm;
    private javax.swing.JPasswordField confpwd1;
    private javax.swing.JTextField first;
    private javax.swing.JComboBox<String> gender;
    private javax.swing.JPanel infoUser;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField mailbox;
    private javax.swing.JTextField name;
    private javax.swing.JPasswordField newpwd1;
    private javax.swing.JButton next;
    private javax.swing.JPanel principal;
    // End of variables declaration//GEN-END:variables
}

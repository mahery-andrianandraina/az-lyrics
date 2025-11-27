
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class corbeille extends javax.swing.JFrame {
    JTextArea area;
    JTextField ts, tl;
    JComboBox db;
    private JComboBox<String> comboBox;
    private Map<String,String> dbConnections=new HashMap<>();
    public corbeille() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lyrics Version 26 Sept 2024");
        setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        setLocation(new java.awt.Point(0, 0));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel1.setText("RESTORE LYRICS");

        jPanel4.setBackground(new java.awt.Color(204, 204, 255));
        jPanel4.setFocusCycleRoot(true);
        jPanel4.setFocusable(false);

        table1.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "ARTIST", "TITRE", "CATEGORY", "DELETED ON", "AUDIO"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                table1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table1);
        if (table1.getColumnModel().getColumnCount() > 0) {
            table1.getColumnModel().getColumn(0).setResizable(false);
            table1.getColumnModel().getColumn(1).setResizable(false);
            table1.getColumnModel().getColumn(2).setResizable(false);
            table1.getColumnModel().getColumn(3).setResizable(false);
            table1.getColumnModel().getColumn(4).setResizable(false);
            table1.getColumnModel().getColumn(5).setResizable(false);
        }

        jButton1.setText("RESTORE");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("SHOW");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("DELETE");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1334, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addComponent(jButton2)
                .addGap(176, 176, 176)
                .addComponent(jButton1)
                .addGap(174, 174, 174)
                .addComponent(jButton3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton3))
                .addContainerGap(90, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(636, 636, 636)
                .addComponent(jLabel1)
                .addContainerGap(579, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(404, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void table1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table1MouseClicked
        // TODO add your handling code here:

    }//GEN-LAST:event_table1MouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
       try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection("jdbc:mysql://localhost:3306/lyricsdatabase","root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT *FROM corbeille" ;
                    Statement stm=cnx.createStatement();
                    ResultSet res=stm.executeQuery(auth);
                    DefaultTableModel model=(DefaultTableModel) table1.getModel();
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
                        String tab[]={id,tist,ttr,str,bum,audio};
                    model.addRow(tab);
                    }else{
                        String audio="Yes";
                        String tab[]={id,tist,ttr,str,bum,audio};
                        model.addRow(tab);
                    }
                    }
        }catch(ClassNotFoundException | SQLException e){
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int selectedRow = table1.getSelectedRow();
        
        int choice=JOptionPane.showConfirmDialog(null,"Do you want to restore this lyrics ? " , "Confirmation", JOptionPane.YES_NO_OPTION);
         if (choice==JOptionPane.YES_OPTION){
             try {
                 Class.forName("com.mysql.cj.jdbc.Driver");
             } catch (ClassNotFoundException ex) {
                 Logger.getLogger(corbeille.class.getName()).log(Level.SEVERE, null, ex);
             }
               System.out.println("driver");
              try {              
                 Connection cnx=DriverManager.getConnection("jdbc:mysql://localhost:3306/corbeille","root","");
             } catch (SQLException ex) {
                 Logger.getLogger(corbeille.class.getName()).log(Level.SEVERE, null, ex);
             }
               System.out.println("Vous etes connecté"); 

               String sql="DELETE FROM datalyrics WHERE id=?";
         }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        DefaultTableModel model=(DefaultTableModel) table1.getModel();
        int selectedRow = table1.getSelectedRow();
        //Vérifie si une ligne est sélectionnée
                if (selectedRow != -1) {
            // Obtient l'objet associé à la ligne sélectionnée
              int modelRow = table1.convertRowIndexToModel(selectedRow);
              String idToDelete=table1.getValueAt(modelRow,3).toString();
              try{
               Class.forName("com.mysql.cj.jdbc.Driver");
               System.out.println("driver");
               Connection cnx=DriverManager.getConnection("jdbc:mysql://localhost:3306/idToDelete","root","");              
               System.out.println("Vous etes connecté"); 

               String sql="DELETE FROM datalyrics WHERE id=?";
               PreparedStatement stm=cnx.prepareStatement(sql);
               stm.setString(1, idToDelete);
               int choice=JOptionPane.showConfirmDialog(null,"Are you sure to delete this lyrics ?" , "Confirmation", JOptionPane.YES_NO_OPTION);
             
               if (choice==JOptionPane.YES_OPTION){
                  stm.executeUpdate();
               System.out.println("Deleted Successfully ");
               model.removeRow(selectedRow);
               JOptionPane.showMessageDialog(null,"Deleted Successfully ","Message",JOptionPane.INFORMATION_MESSAGE); 
               }
               else{
                   System.out.println("Cancel delete");
               }
             }catch(HeadlessException | ClassNotFoundException | SQLException e){
                 JOptionPane.showMessageDialog(null,e , "ERROR",JOptionPane.ERROR_MESSAGE);
             }
        }else{
            JOptionPane.showMessageDialog(null,"Sélectionnez une ligne à supprimer.","Aucune ligne sélectionnée",JOptionPane.WARNING_MESSAGE);
        }   
    }//GEN-LAST:event_jButton3ActionPerformed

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
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    public static javax.swing.JTable table1;
    // End of variables declaration//GEN-END:variables
}

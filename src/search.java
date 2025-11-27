import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import java.awt.Desktop;
import java.awt.HeadlessException;
import java.awt.print.PrinterException;
import java.io.FileOutputStream;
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
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.property.TextAlignment;
import java.awt.Color;
import java.awt.Graphics;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import javax.swing.JPanel;
//IMPORT POUR JAVA MAIL
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
//IMPORT POUR DEFILEMENT DE TEXTE
import java.time.format.FormatStyle;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import org.apache.poi.hssf.usermodel.HSSFFont;
//IMPORT PDFBOX
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import java.io.File;
import java.io.IOException;
import org.apache.pdfbox.Loader;


public class search extends javax.swing.JFrame {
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
    String mailaka;
    private JComboBox<String> comboBox;
    private final Map<String,String> dbConnections=new HashMap<>();
    public search() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        corp = new javax.swing.JTextArea();
        propos = new javax.swing.JLabel();
        ds = new javax.swing.JLabel();
        info = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        information = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        cancel = new javax.swing.JButton();
        mod = new javax.swing.JButton();
        save = new javax.swing.JButton();
        pd = new javax.swing.JButton();
        defil = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        sc = new javax.swing.JTextField();
        serc = new javax.swing.JButton();
        base = new javax.swing.JComboBox<>();
        searchByRadio = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        txt = new javax.swing.JButton();
        transfer = new javax.swing.JButton();
        play = new javax.swing.JButton();
        exc = new javax.swing.JButton();
        pdf = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        pdf1 = new javax.swing.JButton();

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

        corp.setColumns(20);
        corp.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        corp.setRows(5);
        corp.setToolTipText("Lyrics ");
        corp.setAutoscrolls(false);
        corp.setEnabled(false);
        jScrollPane2.setViewportView(corp);

        propos.setFont(new java.awt.Font("Gabriola", 1, 24)); // NOI18N
        propos.setText("    ");

        ds.setFont(new java.awt.Font("Dialog", 2, 14)); // NOI18N
        ds.setText("    ");

        info.setFont(new java.awt.Font("Castellar", 1, 24)); // NOI18N
        info.setText(" ");

        jLabel3.setFont(new java.awt.Font("Georgia", 1, 24)); // NOI18N
        jLabel3.setText("About the Singer");

        jLabel5.setText("Copyright 2025");

        information.setText("..");

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        cancel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/f.PNG"))); // NOI18N
        cancel.setToolTipText("Annuler la modification");
        cancel.setEnabled(false);
        cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelActionPerformed(evt);
            }
        });

        mod.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/mpd.PNG"))); // NOI18N
        mod.setToolTipText("Modifier");
        mod.setEnabled(false);
        mod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modActionPerformed(evt);
            }
        });

        save.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/g.PNG"))); // NOI18N
        save.setToolTipText("Sauvegarder");
        save.setEnabled(false);
        save.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                saveMouseClicked(evt);
            }
        });
        save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveActionPerformed(evt);
            }
        });

        pd.setIcon(new javax.swing.ImageIcon("C:\\Users\\BEST\\lyrics\\src\\icone\\PDF.PNG")); // NOI18N
        pd.setToolTipText("Exporter en PDF");
        pd.setEnabled(false);
        pd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pdActionPerformed(evt);
            }
        });

        defil.setIcon(new javax.swing.ImageIcon("C:\\Users\\BEST\\lyrics\\src\\icone\\defil.PNG")); // NOI18N
        defil.setToolTipText("Defiler la parole");
        defil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                defilActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(87, 87, 87)
                .addComponent(mod, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(92, 92, 92)
                .addComponent(save, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addComponent(defil, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pd, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(mod, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap(13, Short.MAX_VALUE)
                        .addComponent(pd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(save, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(defil, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cancel, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 775, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(info, javax.swing.GroupLayout.PREFERRED_SIZE, 746, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, 223, Short.MAX_VALUE)
                        .addComponent(jLabel3)
                        .addGap(158, 158, 158))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(information)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ds)
                            .addComponent(propos))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(606, 606, 606)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(info)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(jLabel3)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(41, 41, 41)
                        .addComponent(information)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 359, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addGap(231, 231, 231)
                .addComponent(propos)
                .addGap(142, 142, 142)
                .addComponent(ds))
        );

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel1.setText("READ LYRICS");

        jPanel2.setBackground(new java.awt.Color(153, 153, 153));

        jLabel2.setFont(new java.awt.Font("Dialog", 2, 12)); // NOI18N
        jLabel2.setText("Keyword");

        serc.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        serc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/vvv.PNG"))); // NOI18N
        serc.setToolTipText("Rechercher");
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

        searchByRadio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "", "ID", "ARTIST", "TITLE" }));
        searchByRadio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchByRadioActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Dialog", 2, 12)); // NOI18N
        jLabel6.setText("Category");

        jLabel7.setFont(new java.awt.Font("Dialog", 2, 12)); // NOI18N
        jLabel7.setText("Search By");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(base, 0, 161, Short.MAX_VALUE)
                    .addComponent(searchByRadio, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(sc, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGap(62, 62, 62)
                        .addComponent(serc, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(33, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(49, 49, 49))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(56, 56, 56))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(sc, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(searchByRadio, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel6)
                .addGap(1, 1, 1)
                .addComponent(base, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(serc, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(204, 204, 255));
        jPanel4.setFocusCycleRoot(true);
        jPanel4.setFocusable(false);

        table.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "ARTIST", "TITRE", "ADD ON", "STORY", "AUDIO"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setEnabled(false);
        table.getTableHeader().setReorderingAllowed(false);
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(table);
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setResizable(false);
            table.getColumnModel().getColumn(1).setResizable(false);
            table.getColumnModel().getColumn(2).setResizable(false);
            table.getColumnModel().getColumn(3).setResizable(false);
            table.getColumnModel().getColumn(4).setResizable(false);
            table.getColumnModel().getColumn(5).setResizable(false);
        }

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 146, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel4.setFont(new java.awt.Font("Georgia", 1, 12)); // NOI18N
        jLabel4.setText("<< BACK ");
        jLabel4.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel4MouseClicked(evt);
            }
        });

        txt.setFont(new java.awt.Font("Dialog", 2, 12)); // NOI18N
        txt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/tct.PNG"))); // NOI18N
        txt.setToolTipText("Afficher Les Paroles ");
        txt.setEnabled(false);
        txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtActionPerformed(evt);
            }
        });

        transfer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/tra.PNG"))); // NOI18N
        transfer.setToolTipText("Transferer");
        transfer.setEnabled(false);
        transfer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                transferActionPerformed(evt);
            }
        });

        play.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/play.PNG"))); // NOI18N
        play.setToolTipText("Lire Audio");
        play.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                playActionPerformed(evt);
            }
        });

        exc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/ex.PNG"))); // NOI18N
        exc.setToolTipText("Exporter en Excel");
        exc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                excActionPerformed(evt);
            }
        });

        pdf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/j.PNG"))); // NOI18N
        pdf.setToolTipText("Imprimer");
        pdf.setEnabled(false);
        pdf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pdfActionPerformed(evt);
            }
        });

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/del.PNG"))); // NOI18N
        jButton4.setToolTipText("Supprimer");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        pdf1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icone/j.PNG"))); // NOI18N
        pdf1.setToolTipText("Imprimer");
        pdf1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pdf1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel4)
                        .addGap(549, 549, 549)
                        .addComponent(jLabel1)
                        .addGap(0, 606, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(txt, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(105, 105, 105)
                                .addComponent(transfer, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(play, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(124, 124, 124)
                                .addComponent(exc, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(121, 121, 121)
                                .addComponent(pdf, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(149, 149, 149)
                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(162, 162, 162)
                                .addComponent(pdf1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20)))))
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(4, 4, 4))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(transfer)
                            .addComponent(txt, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(play, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(exc, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(pdf, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(pdf1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton4))))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 455, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtActionPerformed
       int choice=JOptionPane.showConfirmDialog(null,"Do you want to play the audio?" , "Confirmation", JOptionPane.YES_NO_OPTION);
           if(choice==JOptionPane.YES_OPTION){
               //RECUPERATION DU LISTE SELECTION DANS LE TABLEAU
         String database=(String) base.getSelectedItem();
         String url="jdbc:mysql://localhost:3306/lyricsdatabase";
         System.out.println(url);
         DefaultTableModel model=(DefaultTableModel) table.getModel();
         int selectedRow = table.getSelectedRow();
        //Vérifie si une ligne est sélectionnée
         if (selectedRow != -1) {
            int modelRow = table.convertRowIndexToModel(selectedRow);
             String idToRead=table.getValueAt(selectedRow,0).toString();
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String sql = "SELECT orgn FROM "+database+" WHERE ID=?";
                    PreparedStatement pstmt = cnx.prepareStatement(sql);
                    pstmt.setString(1, idToRead); // assuming ID is an integer
                    ResultSet res = pstmt.executeQuery();
                    if(res.next()){
                        String dds=res.getString("orgn");
                        System.out.println(dds);
                        //LIRE LE FICHIER
                        try{
                            File fichier=new File(dds);
                            Desktop desktop=Desktop.getDesktop();
                            if (desktop.isSupported(Desktop.Action.OPEN)){
                                desktop.open(fichier);
                            }else{
                                 JOptionPane.showMessageDialog(null,"Pas supporté","Message",JOptionPane.WARNING_MESSAGE);
                            }
                        }catch(HeadlessException | IOException e){
                            JOptionPane.showMessageDialog(null,e,"Message",JOptionPane.WARNING_MESSAGE);
                        }
                    }else{
                         JOptionPane.showMessageDialog(null,"Sélectionnez une ligne à supprimer.","Aucune ligne sélectionnée",JOptionPane.WARNING_MESSAGE);
                    }
            } catch(HeadlessException | ClassNotFoundException | SQLException e){
            }
        } else{
            JOptionPane.showMessageDialog(null,"Sélectionnez un titre.","Aucune titre sélectionnée",JOptionPane.WARNING_MESSAGE);
        } 
           }else{
               
           }
       String database=(String) base.getSelectedItem();
       String url="jdbc:mysql://localhost:3306/lyricsdatabase";
       System.out.println(url);
        DefaultTableModel model=(DefaultTableModel) table.getModel();
        int selectedRow = table.getSelectedRow();
        //Vérifie si une ligne est sélectionnée
        if (selectedRow != -1) {
            int modelRow = table.convertRowIndexToModel(selectedRow);
             String idtoread=table.getValueAt(selectedRow,0).toString();
             txt.setEnabled(true);
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté à la base "+database);
                    String sql = "SELECT hira,sgr,ttl,gnr,propos,orgn,ajout,pic FROM "+database+" WHERE ID=?";
                    PreparedStatement pstmt = cnx.prepareStatement(sql);
                    pstmt.setString(1, idtoread); // assuming ID is an integer
                    ResultSet res = pstmt.executeQuery();
                    if(res.next()){
                        String corps = res.getString("hira");
                        String singer = res.getString("sgr");
                        String title = res.getString("ttl");
                        String pps=res.getString("propos");
                        String dds=res.getString("orgn");
                        String genre=res.getString("gnr");
                        String ntn=res.getString("ajout");
                        String rt=res.getString("pic");
                        String ligne="<html>" + pps.replaceAll("\n", "<br>") + "</html>";
                        //METS A LA LIGNE LE PARAGRAPH  String ligne="<html>" + pps.replaceAll("\n", "<br>") + "</html>";
                         System.out.println(corps);
                         System.out.println(singer);
                          System.out.println(title);
                          System.out.println(dds);
                          System.out.println(ntn);
                          System.out.println(rt);
                        //AJOUT DES DONNEES DANS LE FRAME JAVA
                         info.setText(title+ " - "+ singer);
                         corp.setText(corps);
                         information.setText(ligne);
                         corp.getParent().repaint();
                         mod.setEnabled(true);
                         pdf.setEnabled(true);
                         pd.setEnabled(true);
                        //AJOUT DU FOND D ECRAN DANS LE PANEL NOMMEE FOND
                        String path="D:\\Sary\\IMG_20240401_130350_320.jpg";
                   
                        
                    }else{
                         JOptionPane.showMessageDialog(null,"Sélectionnez une ligne à supprimer.","Aucune ligne sélectionnée",JOptionPane.WARNING_MESSAGE);
                    }
                    //COMPTEUR DE LECTURE
                    
            } catch(HeadlessException | ClassNotFoundException | SQLException e){
            }
        } else{
            JOptionPane.showMessageDialog(null,"Sélectionnez un titre.","Aucune titre sélectionnée",JOptionPane.WARNING_MESSAGE);
        }
     
    }//GEN-LAST:event_txtActionPerformed

    private void sercActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sercActionPerformed
            //RECUPERATION DE CHOIX DE LA LISTE DE GENRE 
    String database=(String) base.getSelectedItem();
    String url="jdbc:mysql://localhost:3306/lyricsdatabase";
    String searchBy=(String) searchByRadio.getSelectedItem();
    String filter="";
    if(searchBy.equals("ID")){
        filter="ID";
    }else if(searchBy.equals("ARTIST")){
        filter="sgr";
    }else if(searchBy.equals("TITLE")){
        filter="ttl";
    }
    System.out.println(url);
        try (
        Connection cnx = DriverManager.getConnection(url, "root", "");
        PreparedStatement pstmt = cnx.prepareStatement("SELECT * FROM "+database+" WHERE "+filter+" LIKE ?");
    ) {
        String searchTerm = "%" + sc.getText() + "%";
        pstmt.setString(1, searchTerm);

        try (ResultSet res = pstmt.executeQuery()) {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0);
            if(searchTerm.equals(null)){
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
        search.super.dispose();
        new welcome().setVisible(true);
        
        
    }//GEN-LAST:event_jLabel4MouseClicked

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
       String database=(String) base.getSelectedItem();
       String url="jdbc:mysql://localhost:3306/lyricsdatabase";
       System.out.println(url);
        DefaultTableModel model=(DefaultTableModel) table.getModel();
        int selectedRow = table.getSelectedRow();
        //Vérifie si une ligne est sélectionnée
                if (selectedRow != -1) {
            // Obtient l'objet associé à la ligne sélectionnée
            int modelRow = table.convertRowIndexToModel(selectedRow);
             String idToDelete=table.getValueAt(selectedRow,0).toString();
             try{
               Class.forName("com.mysql.cj.jdbc.Driver");
               System.out.println("driver");
               Connection cnx=DriverManager.getConnection(url,"root","");              
               System.out.println("Vous etes connecté"); 

               String sql="DELETE FROM "+database+" WHERE id=?";
               PreparedStatement stm=cnx.prepareStatement(sql);
               stm.setString(1, idToDelete);
               int choice=JOptionPane.showConfirmDialog(null,"Delete definitively ?" , "Confirmation", JOptionPane.YES_NO_OPTION);
             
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
                 JOptionPane.showMessageDialog(null,"Connexion failed" , "ERROR",JOptionPane.ERROR_MESSAGE);
             }
        }else{
            JOptionPane.showMessageDialog(null,"Sélectionnez une ligne à supprimer.","Aucune ligne sélectionnée",JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void transferActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_transferActionPerformed
        
        DefaultTableModel model=(DefaultTableModel) table.getModel();
        int selectedRow = table.getSelectedRow();
        //Vérifie si une ligne est sélectionnée
        if (selectedRow != -1) {
            int modelRow = table.convertRowIndexToModel(selectedRow);
             String id=table.getValueAt(selectedRow,0).toString();
             String arti=table.getValueAt(selectedRow,1).toString();
             String ttrs=table.getValueAt(selectedRow,2).toString();
             String database=(String) base.getSelectedItem();
             String url="jdbc:mysql://localhost:3306/"+database;
             search.super.dispose();
             String lyrics=corp.getText();
             
             System.out.println(url);
             new transfert(database,id,arti,ttrs,lyrics).setVisible(true);
            
        } else{
            JOptionPane.showMessageDialog(null,"Sélectionnez un titre.","Aucune titre sélectionnée",JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_transferActionPerformed

    private void modActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modActionPerformed
            corp.setEnabled(true);
            save.setEnabled(true);
            cancel.setEnabled(true);
            pdf.setEnabled(false);
    }//GEN-LAST:event_modActionPerformed

    private void saveMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_saveMouseClicked
        
    }//GEN-LAST:event_saveMouseClicked

    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
        corp.setEnabled(false);
        cancel.setEnabled(false);
        save.setEnabled(false);
        pdf.setEnabled(true);
     int choice=JOptionPane.showConfirmDialog(null,"Do you want to save changes ? " , "Confirmation", JOptionPane.YES_NO_OPTION);
           if(choice==JOptionPane.YES_OPTION){
               SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
    LocalDateTime now=LocalDateTime.now();
    DateTimeFormatter formatter=DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
    System.out.println("Formatter : "+formatter);
    String formattedDateTimeFrench=now.format(formatter);
    System.out.println(formattedDateTimeFrench);
    //RECUPERATION DES DONNEES DU JTABLE
    DefaultTableModel model=(DefaultTableModel) table.getModel();
        int selectedRow = table.getSelectedRow();
        int modelRow = table.convertRowIndexToModel(selectedRow);
        String artis=table.getValueAt(selectedRow,1).toString();
        String ti=table.getValueAt(selectedRow,2).toString();
        String id=table.getValueAt(selectedRow,0).toString();
    //RECUPERATION DE CHOIX DE LA LISTE DE GENRE 
    String database=(String) base.getSelectedItem();
    String url="jdbc:mysql://localhost:3306/lyricsdatabase";
    System.out.println(url);
    try {
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con=DriverManager.getConnection(url,"root","");
    System.out.println("Connecté à la base "+database);
    Statement stt=con.createStatement();
    //RECUPERATION DES INFO QUI N EST PAS AFFICHE DANS LE TABLEAU
    //AUDIO

    String sql="DELETE FROM "+database+" WHERE id=?";
    PreparedStatement stm=con.prepareStatement(sql);
               stm.setString(1, id);
               stm.executeUpdate();
               model.removeRow(selectedRow);
               model.fireTableDataChanged();
    String sql1="INSERT INTO "+database+" VALUES (?,?, ?, ?, ?, ?, ?, ?,?)";
    PreparedStatement prep = con.prepareStatement(sql1);
            prep.setString(1,id);
            prep.setString(2,artis);
            prep.setString(3, ti);
            prep.setString(4, "Modified on "+formattedDateTimeFrench);
            prep.setString(5, "");
            prep.setString(6, formattedDateTimeFrench);
            prep.setString(7, corp.getText());
            prep.setString(8, "");
            prep.setString(9, "");
            prep.executeUpdate();
            JOptionPane.showMessageDialog(rootPane, "Saved but audio removed. Contact your organization to restore the audio"); 
            
    //REFRESH DU TABLEAU
    String targetDB=(String) base.getSelectedItem();
    String url1="jdbc:mysql://localhost:3306/lyricsdatabase";
       System.out.println(url);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT *FROM "+targetDB ;
                    Statement stm1=cnx.createStatement();
                    ResultSet res=stm.executeQuery(auth);
                    DefaultTableModel model1=(DefaultTableModel) table.getModel();
                    model.setRowCount(0);
                    while(res.next()){
                    //RECUPERATION DES DONNES DANS LA BASE 
                    String id1=res.getString("id");
                    String tist=res.getString("sgr");
                    String ttr=res.getString("ttl");
                    String bum=res.getString("ajout");
                    String str=res.getString("gnr");
                    String mp=res.getString("orgn");
                    if(mp.isEmpty()){
                        String tab[]={id,tist,ttr,bum,str,"No"};
                        model.addRow(tab);
                        if(table.getSelectionModel().isSelectionEmpty()){
                        exc.setEnabled(true);
                        }else{
                        exc.setEnabled(true);
                        play.setEnabled(true);
                    }
                    } else{
                        String tab[]={id,tist,ttr,bum,str,"Yes"};
                        model.addRow(tab);
                    }
                    
                    }
        }catch(ClassNotFoundException | SQLException e){
        }
    
    
    
    } catch (ClassNotFoundException | SQLException e) {
    JOptionPane.showMessageDialog(rootPane, e);
}

           }
   
    }//GEN-LAST:event_saveActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed
        // TODO add your handling code here:
        save.setEnabled(false);
        corp.setEnabled(false);
        cancel.setEnabled(false);
        pdf.setEnabled(true);
    }//GEN-LAST:event_cancelActionPerformed

    private void pdfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pdfActionPerformed
     
        try{
            boolean print=corp.print();
            if(!print){
                JOptionPane.showMessageDialog(null,"Cancelled by user","Message",JOptionPane.WARNING_MESSAGE);
            }
        }catch(HeadlessException | PrinterException e){
            JOptionPane.showMessageDialog(null,e.getMessage(),"Message",JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_pdfActionPerformed

    private void baseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_baseActionPerformed
       String targetDB=(String) base.getSelectedItem();
       if (targetDB.isEmpty()){
           serc.setEnabled(false);
       }else{
           serc.setEnabled(true); 
           table.setEnabled(true);
       }

       String url="jdbc:mysql://localhost:3306/lyricsdatabase";
       System.out.println(url);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT *FROM "+targetDB ;
                    Statement stm=cnx.createStatement();
                    ResultSet res=stm.executeQuery(auth);
                    DefaultTableModel model=(DefaultTableModel) table.getModel();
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
                        String tab[]={id,tist,ttr,bum,str,"No"};
                        model.addRow(tab);
                        if(table.getSelectionModel().isSelectionEmpty()){
                        exc.setEnabled(true);
                        }else{
                        exc.setEnabled(true);
                        play.setEnabled(true);
                    }
                    } else{
                        String tab[]={id,tist,ttr,bum,str,"Yes"};
                        model.addRow(tab);
                    }
                    
                    }
        }catch(ClassNotFoundException | SQLException e){
        }

    }//GEN-LAST:event_baseActionPerformed

    private void playActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_playActionPerformed
        //RECUPERATION DU LISTE SELECTION DANS LE TABLEAU
         String database=(String) base.getSelectedItem();
         String url="jdbc:mysql://localhost:3306/lyricsdatabase";
         System.out.println(url);
         DefaultTableModel model=(DefaultTableModel) table.getModel();
         int selectedRow = table.getSelectedRow();
        //Vérifie si une ligne est sélectionnée
         if (selectedRow != -1) {
            int modelRow = table.convertRowIndexToModel(selectedRow);
             String idToRead=table.getValueAt(selectedRow,0).toString();
            try{
                Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String sql = "SELECT orgn FROM "+database+" WHERE ID=?";
                    PreparedStatement pstmt = cnx.prepareStatement(sql);
                    pstmt.setString(1, idToRead); // assuming ID is an integer
                    ResultSet res = pstmt.executeQuery();
                    if(res.next()){
                        String dds=res.getString("orgn");
                        System.out.println(dds);
                        //LIRE LE FICHIER
                        try{
                            File fichier=new File(dds);
                            Desktop desktop=Desktop.getDesktop();
                            if (desktop.isSupported(Desktop.Action.OPEN)){
                                desktop.open(fichier);
                            }else{
                                 JOptionPane.showMessageDialog(null,"Pas supporté","Message",JOptionPane.WARNING_MESSAGE);
                            }
                        }catch(HeadlessException | IOException e){
                            JOptionPane.showMessageDialog(null,e,"Message",JOptionPane.WARNING_MESSAGE);
                        }
                    }else{
                         JOptionPane.showMessageDialog(null,"Sélectionnez une ligne à supprimer.","Aucune ligne sélectionnée",JOptionPane.WARNING_MESSAGE);
                    }
            } catch(HeadlessException | ClassNotFoundException | SQLException e){
            }
        } else{
            JOptionPane.showMessageDialog(null,"Sélectionnez un titre.","Aucune titre sélectionnée",JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_playActionPerformed

    private void excActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_excActionPerformed
        // TODO add your handling code here:
        int choice=JOptionPane.showConfirmDialog(null,"This action will export the list to an excel file. Do you want to continue ? " , "Confirmation", JOptionPane.YES_NO_OPTION);
           if(choice==JOptionPane.YES_OPTION){
               String database=(String) base.getSelectedItem();
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        LocalDateTime now=LocalDateTime.now();
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd MMMM yyyy à HH'h'mm");
        DateTimeFormatter forma=DateTimeFormatter.ofPattern("dd/MMMM/yyyy à HH/h/m");
        String formattedDateTimeFrench=now.format(formatter);
        String nomDuFichier=database+" exporté le "+formattedDateTimeFrench;
        String filePath="D:\\Documents\\DataLyrics\\Excel Report";
        String fullPath=filePath+"\\"+nomDuFichier;
        HSSFWorkbook workbook=new HSSFWorkbook();
        HSSFSheet sheet = workbook.createSheet(database);
        DefaultTableModel model=(DefaultTableModel) table.getModel();
        
        //En tete du fichier excel
        HSSFRow row=sheet.createRow(0);
        HSSFCellStyle headerStyle=workbook.createCellStyle();
        HSSFFont font=workbook.createFont();
        font.getUnderline();
        for(int i=0;i<table.getColumnCount();i++){
            row.createCell((short) i).setCellValue(table.getColumnName(i));
        }
        // Créer un style pour les cellules de données
       HSSFCellStyle dataCellStyle = workbook.createCellStyle();
       dataCellStyle.setWrapText(true);
       dataCellStyle.setFont(font);
       
        //ECRIRE LES DONEES DANS EXCEL 
        for(int i=0;i<model.getRowCount();i++){
            row=sheet.createRow(i+1);
            for(int j=0;j<model.getColumnCount();j++){
                row.createCell((short) j).setCellValue(model.getValueAt(i,j).toString());
            }
        }
        try(FileOutputStream outputStream=new FileOutputStream(fullPath+".xls")){
          
            workbook.write(outputStream);
            //JOptionPane.showMessageDialog(rootPane, "Exporté vers "+fullPath+".xls");
            int open=JOptionPane.showConfirmDialog(null,"Do you want to open the excel ?" , "Confirmation", JOptionPane.YES_NO_OPTION);
                if(open==JOptionPane.YES_OPTION){
                   //LIRE LE FICHIER EXCEL EXPORTE
                   
                   File fichier=new File(fullPath+".xls");
                   if(fichier.exists()){
                       Desktop.getDesktop().open(fichier);
                   }
                }else{
                    
                }
        } catch (IOException ex) {
            Logger.getLogger(search.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(rootPane,ex);
        }
    } else{
               
               System.out.println("Excel Annulé");
           }
        
    }//GEN-LAST:event_excActionPerformed

    private void tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableMouseClicked
        // TODO add your handling code here:
        DefaultTableModel model=(DefaultTableModel) table.getModel();
        int selectedRow = table.getSelectedRow();
        txt.setEnabled(true);
        transfer.setEnabled(true);
    }//GEN-LAST:event_tableMouseClicked

    private void pdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pdActionPerformed
           
           int choice=JOptionPane.showConfirmDialog(null,"This action will create a PDF in directory. Do you want to continue ?" , "Confirmation", JOptionPane.YES_NO_OPTION);
           if(choice==JOptionPane.YES_OPTION){
          
             try {                                   
            //CREATION D'UN PDF AVEC ITEXT CORE 7
            String artiste=info.getText();
            
            String path="D:\\Documents\\DataLyrics\\Pdf Report\\"+artiste+".pdf";
            String mark1="C:\\Users\\BEST\\lyrics\\src\\images\\mahery.PNG";
            //"C:\Users\BEST\lyrics\src\images\mahery.PNG"
            String mark2="C:\\Users\\BEST\\lyrics\\src\\icone\\tononkira.PNG";
            ImageData ImageData1=ImageDataFactory.create(mark1);
            ImageData ImageData2=ImageDataFactory.create(mark2);
            Image image1=new Image(ImageData1);
            Image image2=new Image(ImageData2);
            
            image1.setOpacity(0.1f); //0.3f by default
            image2.setOpacity(0.1f);
            PdfWriter pdfWriter = null;
            try {
                pdfWriter = new PdfWriter(path);
            } catch (FileNotFoundException ex) {
                Logger.getLogger(search.class.getName()).log(Level.SEVERE, null, ex);
            }
            PdfDocument pdfDocument=new PdfDocument(pdfWriter);
            pdfDocument.addNewPage();
            Document document=new Document(pdfDocument);
            //RECUPERATION DES DONNEES DANS JTABLE
            DefaultTableModel model=(DefaultTableModel) table.getModel();
            int selectedRow = table.getSelectedRow();
            //Vérifie si une ligne est sélectionnée
            if (selectedRow != -1) {
                int modelRow = table.convertRowIndexToModel(selectedRow);
                String cate=base.getSelectedItem().toString();
                String artist=table.getValueAt(selectedRow,1).toString();
                String title=table.getValueAt(selectedRow,2).toString();
                String ID=table.getValueAt(selectedRow,0).toString();
                String add=table.getValueAt(selectedRow,3).toString();
                String mp3=table.getValueAt(selectedRow,5).toString();
                
                document.add(new Paragraph(" ")).setTextAlignment(TextAlignment.CENTER);
                document.add(new Paragraph(""+artist+" - "+title)).setTextAlignment(TextAlignment.CENTER).setBold();
                document.add(new Paragraph("--------------------------------------------------------")).setTextAlignment(TextAlignment.CENTER);
                document.add(new Paragraph(corp.getText())).setTextAlignment(TextAlignment.CENTER);
               
            
                document.add(image1);
                
           // CREATION D UN EMAIL 
           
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
                 new InternetAddress("maheryelo2@gmail.com")
             });
             message.setSubject("LYRICS : SAVE TO PDF");
             message.setText(" Categorie :"+base.getSelectedItem());
             message.setText(" Song Info :"+info.getText());
          
            //CREATION DE LA PARTIE DU CORPS DU MESSAGE
            BodyPart messageBodyPart=new MimeBodyPart();
            messageBodyPart.setText("Please find in attached the lyrics in version pdf");
            
            BodyPart message1=new MimeBodyPart();
            message1.setText("Best Regards");
            
            BodyPart message2=new MimeBodyPart();
            message2.setText("Mahery ANDRIANANDRAINA");
            
            //CREATION DE LA PARTIE DU PICES JOINTE
            MimeBodyPart attach=new MimeBodyPart();
            String fileName=path;
            DataSource source = new FileDataSource(fileName);
            attach.setDataHandler(new DataHandler(source));
            
            //RECUPARATION DU NOM DU FICHIER UNIQUEMENT
            java.io.File file=new java.io.File(fileName);
            String attachementName=file.getName();
            
            //DEFINITION DU TYPE DE L'ATTACH
            attach.setHeader("Content-Type", "application/pdf");
            attach.setFileName(attachementName);
            
            //CREATION DE L'OBJET MIMEMULTIPART ET AJOUT DES PARTIES
            Multipart multipart=new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);
            multipart.addBodyPart(attach);
            multipart.addBodyPart(message1);
            multipart.addBodyPart(message2);
            //DEFINITION DU CONTENU DU MESSAGE
            message.setContent(multipart);
          //ENVOIE DU MESSAGE
          Transport.send(message); 
          System.out.println("Mail sent successfully to : mcformation1@gmail.com");
          //JOptionPane.showMessageDialog(null,"Mail Sent Successfull to : mcformation1@gmail.com","Mail",JOptionPane.INFORMATION_MESSAGE);
          
           }catch(MessagingException e){
               System.out.println(e.getMessage());
               //JOptionPane.showMessageDialog(null,e.getMessage(),"Mail",JOptionPane.WARNING_MESSAGE);
               System.out.println("Mail not sent");
               session.setDebug(true);
           }
                
                System.out.println("Pdf Created");
                pdfDocument.close();
                //JOptionPane.showMessageDialog(rootPane, "Exporté vers D:\\Documents\\DataLyrics\\Pdf Report\\"+artiste+".pdf");
                int open=JOptionPane.showConfirmDialog(null,"Do you want to open the pdf ?" , "Confirmation", JOptionPane.YES_NO_OPTION);
                if(open==JOptionPane.YES_OPTION){
                    //LIRE LE FICHIER PDF EXPORTE
                    try{
                    File fichier = new File("D:\\Documents\\DataLyrics\\Pdf Report\\"+artiste+".pdf");
                    if(fichier.exists()){
                        Desktop.getDesktop().open(fichier);
                    }else{
                        
                    }}catch(IOException e){
                        JOptionPane.showMessageDialog(null,e,"Mail",JOptionPane.WARNING_MESSAGE);
                    }
                     
                }else{
                    
                }
            }
            
        } catch (MalformedURLException ex) {
            Logger.getLogger(search.class.getName()).log(Level.SEVERE, null, ex);
        }      catch (IOException ex) {
                   Logger.getLogger(search.class.getName()).log(Level.SEVERE, null, ex);
               }
       }else{
               System.out.println("Cancelled by user");
           }

       
    }//GEN-LAST:event_pdActionPerformed

    private void defilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_defilActionPerformed
     
    }//GEN-LAST:event_defilActionPerformed

    private void pdf1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pdf1ActionPerformed
        // TODO add your handling code here:
        String targetDB=(String) base.getSelectedItem();
        String url="jdbc:mysql://localhost:3306/"+sc.getText();
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
                    Connection cnx=DriverManager.getConnection(url,"root","");
                    System.out.println("Vous etes connecté");
                    String auth="SELECT *FROM datalyrics" ;
                    Statement stm=cnx.createStatement();
                    ResultSet res=stm.executeQuery(auth);
                    DefaultTableModel model=(DefaultTableModel) table.getModel();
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
                        String tab[]={id,tist,ttr,bum,str,"No"};
                        model.addRow(tab);
                        if(table.getSelectionModel().isSelectionEmpty()){
                        exc.setEnabled(true);
                        }else{
                        exc.setEnabled(true);
                        play.setEnabled(true);
                    }
                    } else{
                        String tab[]={id,tist,ttr,bum,str,"Yes"};
                        model.addRow(tab);
                    }
                    
                    }
        }catch(ClassNotFoundException | SQLException e){
        }

    }//GEN-LAST:event_pdf1ActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        setLocationRelativeTo(null);
    }//GEN-LAST:event_formWindowOpened

    private void searchByRadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchByRadioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchByRadioActionPerformed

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
    private javax.swing.JButton cancel;
    private javax.swing.JTextArea corp;
    private javax.swing.JButton defil;
    private javax.swing.JLabel ds;
    private javax.swing.JButton exc;
    private javax.swing.JLabel info;
    private javax.swing.JLabel information;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JButton mod;
    private javax.swing.JButton pd;
    private javax.swing.JButton pdf;
    private javax.swing.JButton pdf1;
    private javax.swing.JButton play;
    private javax.swing.JLabel propos;
    private javax.swing.JButton save;
    private javax.swing.JTextField sc;
    private javax.swing.JComboBox<String> searchByRadio;
    private javax.swing.JButton serc;
    private javax.swing.JTable table;
    private javax.swing.JButton transfer;
    private javax.swing.JButton txt;
    // End of variables declaration//GEN-END:variables
}

package Vistas;

import Controladores.*;
import Modelos.*;
import Vistas.*;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.swing.JOptionPane;

public class JD_Alta_Categorias extends javax.swing.JDialog {

    private EntityManagerFactory emf;
    private EntityManager em;
    private Ctrl_Categorias ctrl_c;
    private JD_Categorias jdc;

    public JD_Alta_Categorias(java.awt.Frame parent, boolean modal, Ctrl_Categorias ctrlc, JD_Categorias jdc) {
        super(parent, modal);
        initComponents();
        this.ctrl_c = ctrlc; 
        this.jdc = jdc;     
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jb_dardealta = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txt_nombre = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jb_dardealta.setBackground(new java.awt.Color(102, 255, 102));
        jb_dardealta.setText("Dar de Alta");
        jb_dardealta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jb_dardealtaActionPerformed(evt);
            }
        });

        jLabel1.setText("NUEVA CATEGORIA:");

        jLabel2.setText("Nombre de la nueva categoría/género");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(46, 46, 46)
                .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
            .addGroup(layout.createSequentialGroup()
                .addGap(128, 128, 128)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jb_dardealta)
                    .addComponent(jLabel1))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel1)
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_nombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(37, 37, 37)
                .addComponent(jb_dardealta)
                .addContainerGap(44, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jb_dardealtaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jb_dardealtaActionPerformed
        try{
        Categoria c = new Categoria();
        c.setNomCategoria(txt_nombre.getText());
        ctrl_c.alta(c);
        jdc.rellenarjtcategorias();
        this.dispose();
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, "Ya hay una categoria con ese nombre","ERROR",JOptionPane.ERROR_MESSAGE);
        }
        this.dispose();
    }//GEN-LAST:event_jb_dardealtaActionPerformed
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JButton jb_dardealta;
    private javax.swing.JTextField txt_nombre;
    // End of variables declaration//GEN-END:variables
}

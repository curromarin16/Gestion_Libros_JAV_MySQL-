package Vistas;

import Controladores.Ctrl_Libros;
import Modelos.*;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class JD_Libros extends javax.swing.JDialog {

    private DefaultTableModel dtmlibros;
    private EntityManagerFactory emf;
    private EntityManager em;
    private Ctrl_Libros ctrl_l;
    private List<Libro> listaLibro;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public JD_Libros(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        emf = Persistence.createEntityManagerFactory("Unidad_bd_jpa_ej_01");
        ctrl_l = new Ctrl_Libros(emf);
        dtmlibros = (DefaultTableModel) jtLibros.getModel();
        rellenarjtlibros();
    }

    public void rellenarjtlibros() {
        dtmlibros.setRowCount(0);
        for (Libro l : ctrl_l.lista()) {
            String fechaformateada = sdf.format(l.getFechaPublicacion().getTime());

            dtmlibros.addRow(new Object[]{
                l.getIdLibros(), l.getTitulo(), fechaformateada, l.getPrecio(), l.getAutor().getNomAutor()});
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jtLibros = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jm_alta = new javax.swing.JMenu();
        jm_baja = new javax.swing.JMenu();
        jm_modificar = new javax.swing.JMenu();
        jm_buscar = new javax.swing.JMenu();
        jm_refrescar = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jtLibros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Titulo", "Fecha de Publicacion", "Precio", "Autor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jtLibros);
        if (jtLibros.getColumnModel().getColumnCount() > 0) {
            jtLibros.getColumnModel().getColumn(0).setMinWidth(0);
            jtLibros.getColumnModel().getColumn(0).setPreferredWidth(0);
            jtLibros.getColumnModel().getColumn(0).setMaxWidth(0);
            jtLibros.getColumnModel().getColumn(1).setPreferredWidth(0);
        }

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Lista de Libros:");

        jm_alta.setText("ALTA");
        jm_alta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jm_altaMouseClicked(evt);
            }
        });
        jMenuBar1.add(jm_alta);

        jm_baja.setText("BAJA");
        jm_baja.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jm_bajaMouseClicked(evt);
            }
        });
        jMenuBar1.add(jm_baja);

        jm_modificar.setText("MODIFICAR");
        jm_modificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jm_modificarMouseClicked(evt);
            }
        });
        jMenuBar1.add(jm_modificar);

        jm_buscar.setText("BUSCAR POR TITULO");
        jm_buscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jm_buscarMouseClicked(evt);
            }
        });
        jMenuBar1.add(jm_buscar);

        jm_refrescar.setText("REFRESCAR");
        jm_refrescar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jm_refrescarMouseClicked(evt);
            }
        });
        jMenuBar1.add(jm_refrescar);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 977, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jm_altaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_altaMouseClicked
        JD_Alta_Libros jdaltalibros = new JD_Alta_Libros(null, true,this);
        jdaltalibros.setVisible(true);

    }//GEN-LAST:event_jm_altaMouseClicked

    private void jm_bajaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_bajaMouseClicked
        int filaseleccionada = jtLibros.getSelectedRow();
        if (filaseleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Primero, selecciona un libro para eliminar.");
            return;
        }

        int idLibro = (int) dtmlibros.getValueAt(filaseleccionada, 0);
        int baja = ctrl_l.baja(idLibro);

        if (baja == -1) {
            JOptionPane.showMessageDialog(this, "El libro no se encontró en la base de datos.");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de que deseas eliminar el libro?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
        rellenarjtlibros();
    }//GEN-LAST:event_jm_bajaMouseClicked

    private void jm_buscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_buscarMouseClicked
        String nombre = JOptionPane.showInputDialog(this, "Introduce el nombre del libro a buscar:");

        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, introduce un nombre válido.");
            return;
        }

        dtmlibros.setRowCount(0);

        List<Libro> librosEncontrados = ctrl_l.buscarPorTitulounaLista("%" + nombre + "%"); 

        if (librosEncontrados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se encontraron libros con ese nombre.");
            return;
        }

        for (Libro l : librosEncontrados) {
            String fechaformateada = sdf.format(l.getFechaPublicacion().getTime());

            dtmlibros.addRow(new Object[]{
                l.getIdLibros(), l.getTitulo(), fechaformateada, l.getPrecio(), l.getAutor().getNomAutor()
            });
        }

    }//GEN-LAST:event_jm_buscarMouseClicked

    private void jm_refrescarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_refrescarMouseClicked
        rellenarjtlibros();
    }//GEN-LAST:event_jm_refrescarMouseClicked

    private void jm_modificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_modificarMouseClicked
        int filaseleccionada = jtLibros.getSelectedRow();
        if (filaseleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Primero, selecciona un libro para modificar.");
            return;
        }
        int idlibro = (int) jtLibros.getValueAt(filaseleccionada, 0);
        String tituloactual = (String) jtLibros.getValueAt(filaseleccionada, 1);
        double precioactual = (double) jtLibros.getValueAt(filaseleccionada, 3);

        String nuevoTitulo = JOptionPane.showInputDialog(this, "Modificar titulo de:", tituloactual);

        if (nuevoTitulo == null) {
            JOptionPane.showMessageDialog(this, "Elige un titulo");
            return;
        }
        if (nuevoTitulo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, introduce el título del libro.");
            return;
        }
        for (int i = 0; i < jtLibros.getRowCount(); i++) {
            if (i != filaseleccionada) {
                String nombreExistente = (String) jtLibros.getValueAt(i, 1);
                if (nuevoTitulo.equalsIgnoreCase(nombreExistente)) { 
                    JOptionPane.showMessageDialog(this, "El nombre ya existe. Intenta con otro.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        }


        String nuevoPreciostr = JOptionPane.showInputDialog(this, "Modificar precio de:", nuevoTitulo);
        double nuevoPrecio; 
        try {
            nuevoPrecio = Double.parseDouble(nuevoPreciostr); 

            if (nuevoPrecio <= 0) {
                JOptionPane.showMessageDialog(this, "El precio debe ser un número mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        ctrl_l.modificarTituloyPrecio(idlibro, nuevoTitulo, nuevoPrecio);
        jtLibros.setValueAt(nuevoTitulo, filaseleccionada, 1);
        jtLibros.setValueAt(nuevoPrecio, filaseleccionada, 3);

    }//GEN-LAST:event_jm_modificarMouseClicked

 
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
            java.util.logging.Logger.getLogger(JD_Libros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JD_Libros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JD_Libros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JD_Libros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                JD_Libros dialog = new JD_Libros(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenu jm_alta;
    private javax.swing.JMenu jm_baja;
    private javax.swing.JMenu jm_buscar;
    private javax.swing.JMenu jm_modificar;
    private javax.swing.JMenu jm_refrescar;
    private javax.swing.JTable jtLibros;
    // End of variables declaration//GEN-END:variables
}

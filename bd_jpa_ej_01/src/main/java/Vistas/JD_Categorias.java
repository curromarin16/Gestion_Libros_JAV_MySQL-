package Vistas;

import Controladores.*;
import Modelos.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class JD_Categorias extends javax.swing.JDialog {

    private DefaultTableModel dtmcategorias;
    private DefaultTableModel dtmlibros;
    private EntityManagerFactory emf;
    private EntityManager em;
    private Ctrl_Categorias ctrl_c;
    private Ctrl_Libros ctrl_l;
    private List<Libro> listalibros;
    private List<Categoria> listaCategorias;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public JD_Categorias(java.awt.Frame parent, boolean modal, Ctrl_Categorias ctrl) {
        super(parent, modal);
        initComponents();
        emf = Persistence.createEntityManagerFactory("Unidad_bd_jpa_ej_01");
        ctrl_c = new Ctrl_Categorias(emf);
        ctrl_l = new Ctrl_Libros(emf);
        dtmcategorias = (DefaultTableModel) jtCategorias.getModel();
        dtmlibros = (DefaultTableModel) jtLibros.getModel();
        rellenarjtcategorias();
        //listener de categroias para ver sus libros
        jtCategorias.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                int filaseleccionada = jtCategorias.getSelectedRow();

                rellenarjtblibros(filaseleccionada);
            }
        });
    }

    public void rellenarjtcategorias() {
        dtmcategorias.setRowCount(0);
        for (Categoria c : ctrl_c.listar()) {
            dtmcategorias.addRow(new Object[]{
                c.getIdCategoria(), c.getNomCategoria()});
        }
    }

    private void rellenarjtblibros(int filaseleccionada) {
        dtmlibros.setRowCount(0);
        String nombre = String.valueOf(dtmcategorias.getValueAt(filaseleccionada, 1));
        listalibros = ctrl_l.buscarporcategoria(nombre);
        for (Libro l : listalibros) {
            String fechaformateada = sdf.format(l.getFechaPublicacion().getTime());

            dtmlibros.addRow(new Object[]{
                l.getTitulo(),
                fechaformateada,
                l.getPrecio(),
                l.getAutor().getNomAutor()
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtCategorias = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtLibros = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jm_alta = new javax.swing.JMenu();
        jm_baja = new javax.swing.JMenu();
        jm_modificar = new javax.swing.JMenu();
        jm_consultar = new javax.swing.JMenu();
        jm_refrescar = new javax.swing.JMenu();

        jMenuItem1.setText("jMenuItem1");

        jMenu1.setText("jMenu1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jtCategorias.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "ID", "Nombre"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jtCategorias);
        if (jtCategorias.getColumnModel().getColumnCount() > 0) {
            jtCategorias.getColumnModel().getColumn(1).setResizable(false);
        }

        jLabel1.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel1.setText("Categorias:");

        jtLibros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Titulo", "Fecha de publicacion", "Precio", "Autor"
            }
        ));
        jScrollPane2.setViewportView(jtLibros);

        jLabel2.setText("Libros de esa categoria:");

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

        jm_consultar.setText("BUSCAR POR NOMBRE");
        jm_consultar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jm_consultarMouseClicked(evt);
            }
        });
        jMenuBar1.add(jm_consultar);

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
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 52, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 474, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(24, 24, 24))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(88, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(191, 191, 191))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jm_altaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_altaMouseClicked
        JD_Alta_Categorias jd_alta_categoria = new JD_Alta_Categorias(null, true, ctrl_c, this);
        jd_alta_categoria.setVisible(true);

    }//GEN-LAST:event_jm_altaMouseClicked

    private void jm_bajaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_bajaMouseClicked
        int filaseleccionada = jtCategorias.getSelectedRow();
        if (filaseleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Primero, selecciona una categoría para eliminar.");
            return;
        }
        String nomCategoria = (String) dtmcategorias.getValueAt(filaseleccionada, 1);
        Categoria c = ctrl_c.buscarcategoriaPorNombre(nomCategoria);

        if (!c.getListaLibros().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se puede eliminar la categoría porque tiene libros asociados.");
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de que deseas eliminar la categoría \"" + nomCategoria + "\"?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            ctrl_c.baja(c);
            JOptionPane.showMessageDialog(this, "Categoría eliminada con éxito(refresque la aplicación).");
            rellenarjtcategorias();
        } catch (Exception e) {
        }

    }//GEN-LAST:event_jm_bajaMouseClicked

    private void jm_refrescarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_refrescarMouseClicked
        rellenarjtcategorias();
    }//GEN-LAST:event_jm_refrescarMouseClicked

    private void jm_consultarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_consultarMouseClicked
        String nombre = JOptionPane.showInputDialog(this, "Introduce el nombre de la categoria a buscar:");
        dtmcategorias.setRowCount(0);
        listaCategorias = ctrl_c.buscarPorNombre(nombre);
        for (Categoria c : listaCategorias) {
            dtmcategorias.addRow(new Object[]{
                c.getIdCategoria(), c.getNomCategoria()});
        }

    }//GEN-LAST:event_jm_consultarMouseClicked

    private void jm_modificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_modificarMouseClicked
        int filaseleccionada = jtCategorias.getSelectedRow();
        if (filaseleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Primero, selecciona una categoría para modificar.");
            return;
        }

        int idCategoria = (int) jtCategorias.getValueAt(filaseleccionada, 0);
        String nombreactual = (String) jtCategorias.getValueAt(filaseleccionada, 1);

        String nombrenuevo = JOptionPane.showInputDialog(this, "Modificar nombre de:", nombreactual);

        if (nombrenuevo == null) {
            JOptionPane.showMessageDialog(this, "Elige un nombre");
            return;
        }
        if (!nombrenuevo.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            JOptionPane.showMessageDialog(this, "El nuevo nombre solo puede tener letras y espacios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (ctrl_c.existeCategoriaConNombre(nombrenuevo)) {
            JOptionPane.showMessageDialog(this, "Ese nombre ya existe para otra categoria.", "Error", JOptionPane.ERROR_MESSAGE);

            return;
        }

        ctrl_c.modificarNombreCategoria(idCategoria, nombrenuevo);
        jtCategorias.setValueAt(nombrenuevo, filaseleccionada, 1);


    }//GEN-LAST:event_jm_modificarMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JMenu jm_alta;
    private javax.swing.JMenu jm_baja;
    private javax.swing.JMenu jm_consultar;
    private javax.swing.JMenu jm_modificar;
    private javax.swing.JMenu jm_refrescar;
    private javax.swing.JTable jtCategorias;
    private javax.swing.JTable jtLibros;
    // End of variables declaration//GEN-END:variables

}

package Vistas;

import Controladores.*;
import Modelos.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.*;
import javax.swing.JOptionPane;

import javax.swing.table.DefaultTableModel;

public class JD_Autores extends javax.swing.JDialog {

    private DefaultTableModel dtmautores;
    private DefaultTableModel dtmlibros;
    private EntityManagerFactory emf;
    private EntityManager em;
    private Ctrl_Autores ctrl_a;
    private Ctrl_Libros ctrl_l;
    private Ctrl_Categorias ctrl_c;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    private List<Categoria> listaCategoria;
    private List<Autor> listaAutores;

    public JD_Autores(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        emf = Persistence.createEntityManagerFactory("Unidad_bd_jpa_ej_01");
        ctrl_a = new Ctrl_Autores(emf);
        ctrl_l = new Ctrl_Libros(emf);
        ctrl_c = new Ctrl_Categorias(emf);
        dtmlibros = (DefaultTableModel) jtLibros.getModel();
        dtmautores = (DefaultTableModel) jtAutores.getModel();
        ctrl_a.actualizarListaAutores();
        rellenarjtautores();
        rellenarcombobox();
        //listener de autores para ver sus libros
        jtAutores.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                rellenarjtlibros();
            }
        });
        //listener de libros para ver su generos
        jtLibros.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                actualizarcategorias();
            }
        });

    }

    public void rellenarjtautores() {
        dtmautores.setRowCount(0);
        for (Autor a : ctrl_a.lista()) {
            dtmautores.addRow(new Object[]{
                a.getIdAutor(), a.getNomAutor()}
            );

        }
    }

    private void rellenarjtlibros() {
        em = emf.createEntityManager();
        int filaseleccionada = jtAutores.getSelectedRow();
        if (filaseleccionada != -1) {
            int idAutor = Integer.parseInt(jtAutores.getValueAt(filaseleccionada, 0).toString());
            Autor autor = ctrl_a.buscarPorId(idAutor);
            if (autor != null) {
                actualizarjtlibros(autor.getLibroList());
            }
        }
    }

    private void actualizarjtlibros(List<Libro> libroList) {
        DefaultTableModel dtmLibros = (DefaultTableModel) jtLibros.getModel();
        dtmLibros.setRowCount(0);
        for (Libro l : libroList) {
            String fechaformateada = sdf.format(l.getFechaPublicacion().getTime());
            dtmLibros.addRow(new Object[]{
                l.getIdLibros(),
                l.getTitulo(),
                fechaformateada,
                l.getPrecio()
            });
        }
    }

    private void actualizarcategorias() {
        JL_generos.setListData(new String[0]);
        int filaseleccionada = jtLibros.getSelectedRow();
        if (filaseleccionada != -1) {
            int idlibro = Integer.parseInt(jtLibros.getValueAt(filaseleccionada, 0).toString());
            Libro l = ctrl_l.buscarPorId(idlibro);
            if (l != null && l.getListaCategorias() != null) {
                List<Categoria> categorias = l.getListaCategorias();
                List<String> nombresgeneros = new ArrayList<>();
                for (Categoria c : categorias) {
                    nombresgeneros.add(c.getNomCategoria());
                }
                JL_generos.setListData(nombresgeneros.toArray(new String[0]));
            }
        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtAutores = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtLibros = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        JL_generos = new javax.swing.JList<>();
        jLabel3 = new javax.swing.JLabel();
        jcFiltroCat = new javax.swing.JComboBox<>();
        jMenuBar1 = new javax.swing.JMenuBar();
        jm_alta = new javax.swing.JMenu();
        jm_baja = new javax.swing.JMenu();
        jm_modificar = new javax.swing.JMenu();
        jm_consltar = new javax.swing.JMenu();
        jm_refrescar = new javax.swing.JMenu();
        jbFiltroCat = new javax.swing.JMenu();

        jMenuItem1.setText("jMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 0, 0));

        jtAutores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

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
        jScrollPane1.setViewportView(jtAutores);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jLabel1.setText("Autores:");

        jLabel2.setText("Autores con libros de la categoria:");

        jtLibros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Titulo", "Fecha de Publicacion", "Precio"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jtLibros);
        if (jtLibros.getColumnModel().getColumnCount() > 0) {
            jtLibros.getColumnModel().getColumn(0).setMinWidth(0);
            jtLibros.getColumnModel().getColumn(0).setPreferredWidth(0);
            jtLibros.getColumnModel().getColumn(0).setMaxWidth(0);
        }

        jScrollPane3.setViewportView(JL_generos);

        jLabel3.setText("Categorias del libro seleccionado:");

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

        jm_consltar.setText("BUSCAR POR NOMBRE");
        jm_consltar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jm_consltarMouseClicked(evt);
            }
        });
        jMenuBar1.add(jm_consltar);

        jm_refrescar.setText("REFRESCAR");
        jm_refrescar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jm_refrescarMouseClicked(evt);
            }
        });
        jMenuBar1.add(jm_refrescar);

        jbFiltroCat.setText("FILTRAR POR CATEGORIA");
        jbFiltroCat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jbFiltroCatMouseClicked(evt);
            }
        });
        jMenuBar1.add(jbFiltroCat);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(76, 76, 76)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(75, 75, 75)
                                .addComponent(jcFiltroCat, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 458, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel3))))
                                .addGap(14, 14, 14))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(jLabel1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jcFiltroCat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3)
                        .addGap(13, 13, 13)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(109, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jm_altaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_altaMouseClicked
        JOptionPane.showMessageDialog(this, "Para dar de alta un autor, ve al apartado de libros y al crear uno, asignalo a tu nuevo autor siguiendo las indicaciones :)");
    }//GEN-LAST:event_jm_altaMouseClicked

    private void jm_bajaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_bajaMouseClicked
        int filaseleccionada = jtAutores.getSelectedRow();
        if (filaseleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona un autor para eliminar.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de que desea eliminar este autor?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int idAutor = Integer.parseInt(jtAutores.getValueAt(filaseleccionada, 0).toString());

            Autor autorSeleccionado = ctrl_a.buscarPorId(idAutor);
            if (autorSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "El autor no se encontró en la base de datos.");
                return;
            }

            int resultado = ctrl_a.baja(autorSeleccionado);
            if (resultado == 1) {
                JOptionPane.showMessageDialog(this, "Autor eliminado con éxito.");
                rellenarjtautores(); 
            } else if (resultado == -1) {
                JOptionPane.showMessageDialog(this, "El autor tiene libros asociados. No se puede eliminar.");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo eliminar el autor.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar el autor: " + e.getMessage());
            e.printStackTrace();
        }

    }//GEN-LAST:event_jm_bajaMouseClicked

    private void jm_refrescarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_refrescarMouseClicked
        rellenarjtautores();
        rellenarjtlibros();
        actualizarcategorias();
    }//GEN-LAST:event_jm_refrescarMouseClicked

    private void jbFiltroCatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jbFiltroCatMouseClicked
        List<Autor> lista = ctrl_a.buscarPorCategoria((Categoria) jcFiltroCat.getSelectedItem());
        dtmautores.setRowCount(0);
        for (Autor a : lista) {
            dtmautores.addRow(new Object[]{
                a.getIdAutor(), a.getNomAutor()
            });
        }


    }//GEN-LAST:event_jbFiltroCatMouseClicked

    private void jm_consltarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_consltarMouseClicked
        String nombre = JOptionPane.showInputDialog(this, "Introduce el nombre del autor a buscar:");
        dtmautores.setRowCount(0);
        listaAutores = ctrl_a.buscarPorNombre(nombre);
        for (Autor a : listaAutores) {
            dtmautores.addRow(new Object[]{
                a.getIdAutor(), a.getNomAutor()});
        }


    }//GEN-LAST:event_jm_consltarMouseClicked

    private void jm_modificarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jm_modificarMouseClicked
        int filaseleccionada = jtAutores.getSelectedRow();
        if (filaseleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona un autor para modificar.");
            return;
        }

        int idAutor = (int) jtAutores.getValueAt(filaseleccionada, 0);
        String nombreActual = (String) jtAutores.getValueAt(filaseleccionada, 1);

        String nombrenuevo = JOptionPane.showInputDialog(this, "Modificar nombre de:", nombreActual);
        Autor autorSeleccionado = ctrl_a.buscarPorNombre(nombreActual).stream().findFirst().orElse(null);

        if (nombrenuevo == null) {
            JOptionPane.showMessageDialog(this, "Elige un nombre");
            return;
        }

        for (int i = 0; i < jtAutores.getRowCount(); i++) {
            if (i != filaseleccionada) {
                String nombreExistente = (String) jtAutores.getValueAt(i, 1);
                if (nombrenuevo.equalsIgnoreCase(nombreExistente)) { 
                    JOptionPane.showMessageDialog(this, "El nombre ya existe. Intenta con otro.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        }

        if (!nombrenuevo.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            JOptionPane.showMessageDialog(this, "El nuevo nombre solo puede tener letras y espacios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ctrl_a.modificar(idAutor, nombrenuevo);
        jtAutores.setValueAt(nombrenuevo, filaseleccionada, 1);

    }//GEN-LAST:event_jm_modificarMouseClicked

    //RELLENAR CB
    public void rellenarcombobox() {
        listaCategoria = ctrl_c.listar();
        for (Categoria c : listaCategoria) {
            jcFiltroCat.addItem(c);
        }
    }

   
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
            java.util.logging.Logger.getLogger(JD_Autores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JD_Autores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JD_Autores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JD_Autores.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                JD_Autores dialog = new JD_Autores(new javax.swing.JFrame(), true);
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
    private javax.swing.JList<String> JL_generos;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JMenu jbFiltroCat;
    private javax.swing.JComboBox<Categoria> jcFiltroCat;
    private javax.swing.JMenu jm_alta;
    private javax.swing.JMenu jm_baja;
    private javax.swing.JMenu jm_consltar;
    private javax.swing.JMenu jm_modificar;
    private javax.swing.JMenu jm_refrescar;
    private javax.swing.JTable jtAutores;
    private javax.swing.JTable jtLibros;
    // End of variables declaration//GEN-END:variables

}

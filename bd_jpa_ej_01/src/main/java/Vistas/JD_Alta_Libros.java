package Vistas;

import Controladores.*;
import Modelos.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class JD_Alta_Libros extends javax.swing.JDialog {

    private DefaultTableModel dtmcategorias;
    private DefaultTableModel dtmcategoriasseleccionadas;
    private EntityManagerFactory emf;
    private EntityManager em;
    private Ctrl_Categorias ctrl_c;
    private Ctrl_Autores ctrl_a;
    private Ctrl_Libros ctrl_l;
    private List<Categoria> listaCategorias;
    private List<Libro> listalibros;
    private List<Autor> listaAutores;
    private ButtonGroup grupoOpciones;
    private JD_Autores jdautores;
    private JD_Libros jdlibros;

    public JD_Alta_Libros(java.awt.Frame parent, boolean modal, JD_Libros dialog) {
        super(parent, modal);
        initComponents();
        jdlibros = dialog;

        emf = Persistence.createEntityManagerFactory("Unidad_bd_jpa_ej_01");
        ctrl_c = new Ctrl_Categorias(emf);
        ctrl_a = new Ctrl_Autores(emf);
        ctrl_l = new Ctrl_Libros(emf);
        dtmcategorias = (DefaultTableModel) jtCategorias.getModel();
        dtmcategoriasseleccionadas = (DefaultTableModel) jtCategoriasseleccionadas.getModel();
        listaAutores = new ArrayList<Autor>();
        listalibros = new ArrayList<Libro>();
        jdautores = new JD_Autores(null, modal);
        jdc_fecha.getDateEditor().setEnabled(false);
        rellenarjtcategorias();
        rellenarcombobox();
        lbl_nuevoautpr.setVisible(false);
        txt_nombreautor.setVisible(false);
        jcAutores.setVisible(false);
        grupoOpciones = new ButtonGroup();
        grupoOpciones.add(rdbutton_existente);
        grupoOpciones.add(rdbutton_nuevoautor);

        rdbutton_existente.addActionListener(evt -> rdbutton_existenteActionPerformed(evt));
        rdbutton_nuevoautor.addActionListener(evt -> rdbutton_nuevoautorActionPerformed(evt));

    }

    public void rellenarjtcategorias() {
        dtmcategorias.setRowCount(0);
        for (Categoria c : ctrl_c.listar()) {
            dtmcategorias.addRow(new Object[]{c});
        }
    }

    public void rellenarcombobox() {
        listaAutores = ctrl_a.lista();
        for (Autor a : listaAutores) {
            jcAutores.addItem(a);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txt_precio = new javax.swing.JTextField();
        txt_titulo = new javax.swing.JTextField();
        jdc_fecha = new com.toedter.calendar.JDateChooser();
        jcAutores = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtCategorias = new javax.swing.JTable();
        bnt_dardealta = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jtCategoriasseleccionadas = new javax.swing.JTable();
        btn_pasar = new javax.swing.JButton();
        btn_devolver = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        txt_nombreautor = new javax.swing.JTextField();
        lbl_nuevoautpr = new javax.swing.JLabel();
        rdbutton_existente = new javax.swing.JRadioButton();
        rdbutton_nuevoautor = new javax.swing.JRadioButton();
        lbl_confirmacion = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Datos del nuevo libro:");

        jLabel2.setText("Titulo:");

        jLabel3.setText("Fecha de Publicacion:");

        jLabel4.setText("Precio:");

        jLabel5.setText("Selecciona un autor(o crea uno):");

        jLabel6.setText("Selecciona a que categoria(s)pertenece:");

        jtCategorias.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nombre"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jtCategorias);

        bnt_dardealta.setBackground(new java.awt.Color(102, 255, 102));
        bnt_dardealta.setText("DAR DE ALTA");
        bnt_dardealta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bnt_dardealtaActionPerformed(evt);
            }
        });

        jtCategoriasseleccionadas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nombre"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(jtCategoriasseleccionadas);

        btn_pasar.setText(">");
        btn_pasar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_pasarActionPerformed(evt);
            }
        });

        btn_devolver.setText("<");
        btn_devolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_devolverActionPerformed(evt);
            }
        });

        lbl_nuevoautpr.setText("Introduce el nombre del nuevo autor:");

        rdbutton_existente.setText("Seleccionar uno existente:");
        rdbutton_existente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbutton_existenteActionPerformed(evt);
            }
        });

        rdbutton_nuevoautor.setText("Crear uno nuevo:");
        rdbutton_nuevoautor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdbutton_nuevoautorActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(rdbutton_existente)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(rdbutton_nuevoautor)
                                .addGap(58, 58, 58)
                                .addComponent(lbl_nuevoautpr)
                                .addGap(18, 18, 18)
                                .addComponent(txt_nombreautor, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(99, 99, 99))
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jcAutores, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbl_confirmacion, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(119, 119, 119))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 167, Short.MAX_VALUE)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 643, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(24, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(178, 178, 178)
                                .addComponent(bnt_dardealta))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addComponent(txt_titulo, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(jdc_fecha, javax.swing.GroupLayout.PREFERRED_SIZE, 184, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(txt_precio, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btn_pasar, javax.swing.GroupLayout.DEFAULT_SIZE, 62, Short.MAX_VALUE)
                            .addComponent(btn_devolver, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(jLabel1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txt_titulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jdc_fecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel4)
                                .addComponent(txt_precio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(3, 3, 3)))
                .addGap(34, 34, 34)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rdbutton_existente)
                            .addComponent(rdbutton_nuevoautor))
                        .addGap(17, 17, 17)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jcAutores, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_confirmacion))
                        .addGap(18, 18, 18)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btn_pasar)
                                .addGap(62, 62, 62)
                                .addComponent(btn_devolver)
                                .addGap(77, 77, 77)))
                        .addComponent(bnt_dardealta)
                        .addGap(67, 67, 67))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbl_nuevoautpr)
                            .addComponent(txt_nombreautor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void bnt_dardealtaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bnt_dardealtaActionPerformed
        Autor autorSeleccionado = null;

        // Ver si es autor existente o nuevo
        if (rdbutton_existente.isSelected()) {
            autorSeleccionado = (Autor) jcAutores.getSelectedItem();
            if (autorSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Por favor, selecciona un autor existente.");
                return;
            }
        } else if (rdbutton_nuevoautor.isSelected()) {
            String nombreAutor = txt_nombreautor.getText().trim();
            if (nombreAutor.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Introduce un nombre para el nuevo autor.");
                return;
            }

            Autor autorExistente = ctrl_a.buscarPorNombredevuelveAutor(nombreAutor);
            if (autorExistente != null) {
                JOptionPane.showMessageDialog(this, "Ya existe un autor con este nombre. Introduce un nombre diferente.");
                return;
            }

            // Crear autor desde el combobox
            autorSeleccionado = new Autor();
            autorSeleccionado.setNomAutor(nombreAutor);
            autorSeleccionado.setLibroList(new ArrayList<>());
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona una opción: autor existente o nuevo autor.");
            return;
        }

        // validaciones
        String tituloLibro = txt_titulo.getText().trim();
        if (tituloLibro.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, introduce el título del libro.");
            return;
        }

        double precioLibro;
        try {
            precioLibro = Double.parseDouble(txt_precio.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor, introduce un precio válido para el libro.");
            return;
        }

        if (jdc_fecha.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona una fecha de publicación.");
            return;
        }

        // Crear  libro
        Libro nuevoLibro = new Libro();
        nuevoLibro.setTitulo(tituloLibro);
        nuevoLibro.setPrecio(precioLibro);
        nuevoLibro.setFechaPublicacion(jdc_fecha.getCalendar());

        int numerofilas = dtmcategoriasseleccionadas.getRowCount();
        if (numerofilas == 0) {
            JOptionPane.showMessageDialog(this, "Porfavor asocia al menos 1 categoría al nuevo libro.");
            return;
        }
        List<Categoria> categoriasSeleccionadas = new ArrayList<>();
        for (int i = 0; i < numerofilas; i++) {
            Categoria c = (Categoria) dtmcategoriasseleccionadas.getValueAt(i, 0);
            categoriasSeleccionadas.add(c);
        }
        nuevoLibro.setListaCategorias(categoriasSeleccionadas);

        nuevoLibro.setAutor(autorSeleccionado);
        autorSeleccionado.getLibroList().add(nuevoLibro);

        // Persistir
        if (rdbutton_nuevoautor.isSelected()) {

            // nuevo autor
            int resultadoAlta = ctrl_a.alta(autorSeleccionado.getNomAutor(), autorSeleccionado.getLibroList());
            if (resultadoAlta != 0) {
                JOptionPane.showMessageDialog(this, "Error al guardar el nuevo autor con el libro en la base de datos.");
                return;
            }

            JOptionPane.showMessageDialog(this, "Nuevo autor y libro creados exitosamente.");
            jdlibros.rellenarjtlibros();
            this.dispose();
        } else {
            //  libro y autor existente
            int resultadoAltaLibro = ctrl_l.alta(nuevoLibro);
            if (resultadoAltaLibro != 1) {
                JOptionPane.showMessageDialog(this, "Error al guardar el libro en la base de datos.");
                return;
            }
            JOptionPane.showMessageDialog(this, "Libro añadido exitosamente al autor existente(refresque el apartado 'Autores')");
            jdlibros.rellenarjtlibros();
            ctrl_a.actualizarListaAutores();

            this.dispose();
        }

    }//GEN-LAST:event_bnt_dardealtaActionPerformed

    private void btn_pasarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_pasarActionPerformed
        moveraldestino();
    }//GEN-LAST:event_btn_pasarActionPerformed

    private void rdbutton_existenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbutton_existenteActionPerformed
        jcAutores.setVisible(true);
        jcAutores.setEnabled(true);
        txt_nombreautor.setEnabled(false);
    }//GEN-LAST:event_rdbutton_existenteActionPerformed

    private void rdbutton_nuevoautorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdbutton_nuevoautorActionPerformed
        jcAutores.setEnabled(false);
        txt_nombreautor.setVisible(true);
        lbl_nuevoautpr.setVisible(true);
        txt_nombreautor.setEnabled(true);
    }//GEN-LAST:event_rdbutton_nuevoautorActionPerformed

    private void btn_devolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_devolverActionPerformed
        moveralorigen();
    }//GEN-LAST:event_btn_devolverActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bnt_dardealta;
    private javax.swing.JButton btn_devolver;
    private javax.swing.JButton btn_pasar;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JComboBox<Autor> jcAutores;
    private com.toedter.calendar.JDateChooser jdc_fecha;
    private javax.swing.JTable jtCategorias;
    private javax.swing.JTable jtCategoriasseleccionadas;
    private javax.swing.JLabel lbl_confirmacion;
    private javax.swing.JLabel lbl_nuevoautpr;
    private javax.swing.JRadioButton rdbutton_existente;
    private javax.swing.JRadioButton rdbutton_nuevoautor;
    private javax.swing.JTextField txt_nombreautor;
    private javax.swing.JTextField txt_precio;
    private javax.swing.JTextField txt_titulo;
    // End of variables declaration//GEN-END:variables

    private void moveraldestino() {
        movercampo(jtCategorias, jtCategoriasseleccionadas);
    }

    private void movercampo(javax.swing.JTable origen, javax.swing.JTable destino) {
        int fila = origen.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Por favor, selecciona una fila.");
            return;
        }

        dtmcategorias = (DefaultTableModel) origen.getModel();
        dtmcategoriasseleccionadas = (DefaultTableModel) destino.getModel();

        Categoria categoria = (Categoria) dtmcategorias.getValueAt(fila, 0);
        dtmcategoriasseleccionadas.addRow(new Object[]{categoria});
        dtmcategorias.removeRow(fila);
    }

    private void moveralorigen() {
        movercampo(jtCategoriasseleccionadas, jtCategorias);
    }
}

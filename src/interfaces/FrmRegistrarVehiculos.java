package interfaces;

import clases.AlmacenVehiculos;
import clases.Vehiculo;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FrmRegistrarVehiculos extends javax.swing.JDialog {
   DefaultTableModel modelo;
    

    public FrmRegistrarVehiculos(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        modelo = new DefaultTableModel();
        modelo.addColumn("Codigo Unico");
        modelo.addColumn("Marca");
        modelo.addColumn("Modelo");
        modelo.addColumn("Color");
        modelo.addColumn("Año de fabricacion");
        modelo.addColumn("Tipo");
        modelo.addColumn("Precio Base");
        modelo.addColumn("Estado");
        tblVehiculos.setModel(modelo);
        cargarDatosTabla();
        
    }

    public FrmRegistrarVehiculos() {
        this(null, true);
    }
    

    private void limpiarCampos() {
        txtcodigounico.setText("");
        txtmarca.setText("");
        txtmodelo.setText("");
        txtcolor.setText("");
        txtanioFabricacion.setText("");
        txttipo.setText("");
        txtprecioBase.setText("");
        txtestado.setText("");
        txtcodigounico.requestFocus(); 
    }


    private void cargarDatosTabla() {

        modelo.setRowCount(0);
        for (Vehiculo v : AlmacenVehiculos.vehiculos) {
            modelo.addRow(new Object[]{
                v.getCodigoUnico(),      
                v.getMarca(),
                v.getModelo(),
                v.getColor(),    
                v.getAnioFabricacion(),  
                v.getTipo(),
                v.getPrecioBase(),
                v.getEstado()
            });
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblGestiondeVehiculos = new javax.swing.JLabel();
        lblcodigo = new javax.swing.JLabel();
        lblmarca = new javax.swing.JLabel();
        lblmodelo = new javax.swing.JLabel();
        lblcolor = new javax.swing.JLabel();
        lblanioFabricacion = new javax.swing.JLabel();
        lbltipo = new javax.swing.JLabel();
        lblprecioBase = new javax.swing.JLabel();
        lblestado = new javax.swing.JLabel();
        txtcodigounico = new javax.swing.JTextField();
        txtmarca = new javax.swing.JTextField();
        txtmodelo = new javax.swing.JTextField();
        txtcolor = new javax.swing.JTextField();
        txtanioFabricacion = new javax.swing.JTextField();
        txttipo = new javax.swing.JTextField();
        txtprecioBase = new javax.swing.JTextField();
        txtestado = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblVehiculos = new javax.swing.JTable();
        btnCrear = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lblGestiondeVehiculos.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblGestiondeVehiculos.setText("REGISTRAR VEHÍCULOS");

        lblcodigo.setText("Codigo Unico");

        lblmarca.setText("Marca");

        lblmodelo.setText("Modelo");

        lblcolor.setText("Color");

        lblanioFabricacion.setText("año de fabricacion");

        lbltipo.setText("Tipo");

        lblprecioBase.setText("Precio Base");

        lblestado.setText("Estado");

        txtcodigounico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcodigounicoActionPerformed(evt);
            }
        });

        tblVehiculos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane2.setViewportView(tblVehiculos);

        btnCrear.setText("Crear");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnRegresar.setText("<--- Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnCrear)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnModificar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEliminar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblestado)
                                    .addGap(113, 113, 113)
                                    .addComponent(txtestado))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblmarca)
                                    .addGap(115, 115, 115)
                                    .addComponent(txtmarca, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(lblcolor)
                                        .addComponent(lbltipo))
                                    .addGap(119, 119, 119)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtcolor, javax.swing.GroupLayout.DEFAULT_SIZE, 179, Short.MAX_VALUE)
                                        .addComponent(txttipo)))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblanioFabricacion)
                                    .addGap(50, 50, 50)
                                    .addComponent(txtanioFabricacion, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(lblprecioBase)
                                    .addGap(88, 88, 88)
                                    .addComponent(txtprecioBase, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblcodigo)
                                    .addComponent(lblmodelo))
                                .addGap(75, 75, 75)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtcodigounico, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtmodelo, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 888, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(461, 461, 461)
                        .addComponent(lblGestiondeVehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(238, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblGestiondeVehiculos)
                    .addComponent(btnRegresar))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblcodigo)
                            .addComponent(txtcodigounico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblmarca)
                            .addComponent(txtmarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblmodelo)
                            .addComponent(txtmodelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblcolor)
                            .addComponent(txtcolor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblanioFabricacion)
                            .addComponent(txtanioFabricacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbltipo)
                            .addComponent(txttipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblprecioBase)
                            .addComponent(txtprecioBase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblestado)
                            .addComponent(txtestado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCrear)
                    .addComponent(btnModificar)
                    .addComponent(btnEliminar))
                .addContainerGap(141, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtcodigounicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcodigounicoActionPerformed

    }//GEN-LAST:event_txtcodigounicoActionPerformed

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        String codigo = txtcodigounico.getText();
        String marca = txtmarca.getText();
        String modeloStr = txtmodelo.getText();
        String color = txtcolor.getText();
        String anioStr = txtanioFabricacion.getText();
        String tipo = txttipo.getText();
        String precioStr = txtprecioBase.getText();
        String estado = txtestado.getText();
        if (codigo.isEmpty() || marca.isEmpty() || modeloStr.isEmpty() || color.isEmpty() || 
            anioStr.isEmpty() || tipo.isEmpty() || precioStr.isEmpty() || estado.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe completar todos los campos.", "Error de Creación", JOptionPane.ERROR_MESSAGE);
            return; 
        }

        try {
            int anio = Integer.parseInt(anioStr);
            double precio = Double.parseDouble(precioStr);
            Vehiculo nuevoVehiculo = new Vehiculo(codigo, marca, modeloStr, color, anio, tipo, precio, estado);
            AlmacenVehiculos.vehiculos.add(nuevoVehiculo);
            cargarDatosTabla();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Vehículo creado con éxito.", "Creación Exitosa", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, 
                "Error de formato: El Año debe ser un número entero y el Precio Base debe ser un número válido.", 
                "Error de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        int filaSeleccionada = tblVehiculos.getSelectedRow();
    
    if (filaSeleccionada == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Seleccione una fila para modificar.", "Error de Modificación", javax.swing.JOptionPane.ERROR_MESSAGE);
        return;
    }

    String codigo = txtcodigounico.getText();
    String marca = txtmarca.getText();
    String modeloStr = txtmodelo.getText();
    String color = txtcolor.getText();
    String anioStr = txtanioFabricacion.getText();
    String tipo = txttipo.getText();
    String precioStr = txtprecioBase.getText();
    String estado = txtestado.getText();
    
    if (codigo.isEmpty() || marca.isEmpty() || modeloStr.isEmpty() || color.isEmpty() || 
        anioStr.isEmpty() || tipo.isEmpty() || precioStr.isEmpty() || estado.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Debe completar todos los campos.", "Error de Modificación", javax.swing.JOptionPane.ERROR_MESSAGE);
        return; 
    }

    try {
        int anio = Integer.parseInt(anioStr);
        double precio = Double.parseDouble(precioStr);
        Vehiculo vehiculoAModificar = AlmacenVehiculos.vehiculos.get(filaSeleccionada);
        vehiculoAModificar.setCodigoUnico(codigo);
        vehiculoAModificar.setMarca(marca);
        vehiculoAModificar.setModelo(modeloStr);
        vehiculoAModificar.setColor(color);
        vehiculoAModificar.setAnioFabricacion(anio); 
        vehiculoAModificar.setTipo(tipo);
        vehiculoAModificar.setPrecioBase(precio);
        vehiculoAModificar.setEstado(estado);
        cargarDatosTabla();
        limpiarCampos();
        javax.swing.JOptionPane.showMessageDialog(this, "Vehículo modificado con éxito.", "Modificación Exitosa", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    
    } catch (NumberFormatException e) {
        javax.swing.JOptionPane.showMessageDialog(this, 
            "Error de formato: El Año debe ser un número entero y el Precio Base debe ser un número válido.", 
            "Error de Datos", javax.swing.JOptionPane.ERROR_MESSAGE);
    } catch (IndexOutOfBoundsException ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error al acceder a los datos del vehículo.", "Error Interno", javax.swing.JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
       int filaSeleccionada = tblVehiculos.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila para eliminar.", "Error de Eliminación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar el vehículo seleccionado?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            AlmacenVehiculos.vehiculos.remove(filaSeleccionada);
            cargarDatosTabla();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Vehículo eliminado con éxito.", "Eliminación Exitosa", JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        PanelAdministrador panelAdmin = new PanelAdministrador();
        panelAdmin.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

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
            java.util.logging.Logger.getLogger(FrmRegistrarVehiculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmRegistrarVehiculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmRegistrarVehiculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmRegistrarVehiculos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FrmRegistrarVehiculos dialog = new FrmRegistrarVehiculos(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblGestiondeVehiculos;
    private javax.swing.JLabel lblanioFabricacion;
    private javax.swing.JLabel lblcodigo;
    private javax.swing.JLabel lblcolor;
    private javax.swing.JLabel lblestado;
    private javax.swing.JLabel lblmarca;
    private javax.swing.JLabel lblmodelo;
    private javax.swing.JLabel lblprecioBase;
    private javax.swing.JLabel lbltipo;
    private javax.swing.JTable tblVehiculos;
    private javax.swing.JTextField txtanioFabricacion;
    private javax.swing.JTextField txtcodigounico;
    private javax.swing.JTextField txtcolor;
    private javax.swing.JTextField txtestado;
    private javax.swing.JTextField txtmarca;
    private javax.swing.JTextField txtmodelo;
    private javax.swing.JTextField txtprecioBase;
    private javax.swing.JTextField txttipo;
    // End of variables declaration//GEN-END:variables
}

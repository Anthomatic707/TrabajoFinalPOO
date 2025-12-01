package interfaces;

import clases.*; 
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class FrmCrearCotizacion extends javax.swing.JFrame {
    private Clientes clienteSeleccionado = null;
    private Vehiculo vehiculoSeleccionado = null;
    private Promocion promocionSeleccionada = null;
    private String nombreVendedor;

    public FrmCrearCotizacion(String nombreVendedor) {
        this.nombreVendedor = nombreVendedor;
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("Crear Nueva Cotización");

        txtCotizacion.setEditable(false); 
        txtCotizacion.setText("Esperando datos...");
    }

    public FrmCrearCotizacion() {
        this("Vendedor Turno");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCotiz = new javax.swing.JLabel();
        btnBuscarCliente = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        btnGenerarAction = new javax.swing.JButton();
        btnSelecvehiculo = new javax.swing.JButton();
        btnSelecpromo = new javax.swing.JButton();
        txtCotizacion = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblCotiz.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblCotiz.setText("      Cotizacion");

        btnBuscarCliente.setText("Buscar cliente");
        btnBuscarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarClienteActionPerformed(evt);
            }
        });

        btnRegresar.setText("<--- Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        btnGenerarAction.setText("Generar");
        btnGenerarAction.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionActionPerformed(evt);
            }
        });

        btnSelecvehiculo.setText("Selecciona el carro");
        btnSelecvehiculo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSelecvehiculoActionPerformed(evt);
            }
        });

        btnSelecpromo.setText("Selecciona la promocion");
        btnSelecpromo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSelecpromoActionPerformed(evt);
            }
        });

        txtCotizacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCotizacionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(btnRegresar)
                        .addGap(167, 167, 167)
                        .addComponent(lblCotiz, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 16, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnSelecpromo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnSelecvehiculo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnBuscarCliente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(245, 245, 245)
                                .addComponent(btnGenerarAction, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(214, 214, 214))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCotizacion, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(37, 37, 37))))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(btnRegresar)
                        .addGap(19, 19, 19))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblCotiz, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(txtCotizacion, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(btnBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addComponent(btnSelecvehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(btnGenerarAction, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(btnSelecpromo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarClienteActionPerformed
    String dni = JOptionPane.showInputDialog(this, "Ingrese el DNI del cliente:");
        
        if (dni != null && !dni.isEmpty()) {
            boolean encontrado = false;
            for (Clientes c : AlmacenClientes.clientes) {
                if (c.getDNI().equals(dni)) {
                    clienteSeleccionado = c;
                    txtCotizacion.setText("Cliente seleccionado: " + c.getNombres() + " " + c.getApellidos());
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) {
                JOptionPane.showMessageDialog(this, "Cliente no encontrado. Regístrelo primero.");
                clienteSeleccionado = null;
                txtCotizacion.setText("Cliente no encontrado.");
            }
        }
    }//GEN-LAST:event_btnBuscarClienteActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        PanelVendedor panel = new PanelVendedor();
        panel.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnGenerarActionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionActionPerformed
    if (clienteSeleccionado == null || vehiculoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "⚠️ Faltan datos: Asegúrese de seleccionar Cliente y Vehículo.");
            return;
        }
        String codigo = "COT-" + System.currentTimeMillis(); 
        Cotizacion nuevaCotizacion = new Cotizacion(codigo, clienteSeleccionado, vehiculoSeleccionado, promocionSeleccionada, nombreVendedor);
        AlmacenCotizaciones.listaCotizaciones.add(nuevaCotizacion); 
        JOptionPane.showMessageDialog(this, new javax.swing.JTextArea(nuevaCotizacion.generarResumen()));
        clienteSeleccionado = null;
        vehiculoSeleccionado = null;
        promocionSeleccionada = null;
        txtCotizacion.setText("Cotización generada exitosamente.");
    }//GEN-LAST:event_btnGenerarActionActionPerformed

    private void btnSelecvehiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelecvehiculoActionPerformed
    ArrayList<Vehiculo> disponibles = new ArrayList<>();
    
        System.out.println("Cantidad total de vehículos en memoria: " + AlmacenVehiculos.vehiculos.size());
        
        for (Vehiculo v : AlmacenVehiculos.vehiculos) {
            System.out.println("Revisando: " + v.getMarca() + " | Estado: [" + v.getEstado() + "]");
            if (v.getEstado() != null && v.getEstado().trim().equalsIgnoreCase("Disponible")) {
                disponibles.add(v);
            }
        }       
        if (disponibles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se encontraron vehículos con estado 'Disponible'.\nRevisa haberlos registrado en esta misma sesión.");
            return;
        }
        
        Object[] opciones = disponibles.toArray();
        Vehiculo seleccion = (Vehiculo) JOptionPane.showInputDialog(
                this, 
                "Seleccione un vehículo:", 
                "Catálogo Disponible", 
                JOptionPane.PLAIN_MESSAGE, 
                null, 
                opciones, 
                opciones[0]);

        if (seleccion != null) {
            vehiculoSeleccionado = seleccion;
            txtCotizacion.setText(txtCotizacion.getText() + " | Vehículo: " + vehiculoSeleccionado.getModelo());
        }
    }//GEN-LAST:event_btnSelecvehiculoActionPerformed

    private void btnSelecpromoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSelecpromoActionPerformed
    ArrayList<Promocion> activas = new ArrayList<>();
        for (Promocion p : AlmacenPromociones.listaPromociones) {
            if (p.isActiva()) {
                activas.add(p);
            }
        }
        String[] opciones = new String[activas.size() + 1];
        opciones[0] = "Sin Promoción"; 
        
        for (int i = 0; i < activas.size(); i++) {
            opciones[i+1] = activas.get(i).getNombre() + " (" + activas.get(i).getTipo() + ")";
        }

        String seleccion = (String) JOptionPane.showInputDialog(
                this, "Seleccione promoción:", "Promociones", 
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        if (seleccion != null) {
            if (seleccion.equals("Sin Promoción")) {
                promocionSeleccionada = null;
                txtCotizacion.setText(txtCotizacion.getText() + " | Sin Promo");
            } else {
                for (int i = 0; i < activas.size(); i++) {
                    if (opciones[i+1].equals(seleccion)) {
                        promocionSeleccionada = activas.get(i);
                        txtCotizacion.setText(txtCotizacion.getText() + " | Promo: " + promocionSeleccionada.getNombre());
                        break;
                    }
                }
            }
        }
    }//GEN-LAST:event_btnSelecpromoActionPerformed

    private void txtCotizacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCotizacionActionPerformed

    }//GEN-LAST:event_txtCotizacionActionPerformed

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
            java.util.logging.Logger.getLogger(FrmCrearCotizacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmCrearCotizacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmCrearCotizacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmCrearCotizacion.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmCrearCotizacion().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarCliente;
    private javax.swing.JButton btnGenerarAction;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnSelecpromo;
    private javax.swing.JButton btnSelecvehiculo;
    private javax.swing.JLabel lblCotiz;
    private javax.swing.JTextField txtCotizacion;
    // End of variables declaration//GEN-END:variables
}

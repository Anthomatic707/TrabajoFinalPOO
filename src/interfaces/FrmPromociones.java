package interfaces;

import clases.AlmacenPromociones; 
import clases.Promocion;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FrmPromociones extends javax.swing.JFrame {

    DefaultTableModel modelo3;   
    
    public FrmPromociones() {
        initComponents();
        this.setLocationRelativeTo(null); 
        this.setTitle("Gestión de Promociones");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        inicializarTabla();
        cargarTabla();
        configurarFechasPorDefecto();
    }

    private void inicializarTabla() {
        String[] titulos = {"Nombre", "Tipo", "Monto", "Fecha inicio", "Fecha final", "Estado"};
        modelo3 = new DefaultTableModel(null, titulos) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        tblPromociones.setModel(modelo3);
    }

    private void cargarTabla() {
        modelo3.setRowCount(0);
        
        for (Promocion p : AlmacenPromociones.listaPromociones) {
            Object[] fila = {
                p.getNombre(),
                p.getTipo(),
                String.format("S/ %.2f", p.getMonto()),
                p.getFechaInicio().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                p.getFechaFin().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                p.isActiva() ? "✅ SÍ" : "❌ NO"
            };
            modelo3.addRow(fila);
        }
    }
    
    private void configurarFechasPorDefecto() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate hoy = LocalDate.now();
        LocalDate fin = hoy.plusDays(30);
        txtFechaInicio.setText(hoy.format(fmt));
        txtFechaFinal.setText(fin.format(fmt));
    }

    private boolean validarDatos() {
        if (txtNombreprom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ INGRESE EL NOMBRE");
            return false;
        }
        if (txtTipoprom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ INGRESE EL TIPO");
            return false;
        }
        if (txtMontoprom.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ INGRESE EL MONTO");
            return false;
        }
        return true;
    }

    private void limpiarFormulario() {
        txtNombreprom.setText("");
        txtTipoprom.setText("");
        txtMontoprom.setText("");
        txtNombreprom.requestFocus();
        tblPromociones.clearSelection();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        lblNombprom = new javax.swing.JLabel();
        lbltipoProm = new javax.swing.JLabel();
        lblMontoProm = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPromociones = new javax.swing.JTable();
        lblFechaInicio = new javax.swing.JLabel();
        txtNombreprom = new javax.swing.JTextField();
        txtTipoprom = new javax.swing.JTextField();
        txtMontoprom = new javax.swing.JTextField();
        txtFechaInicio = new javax.swing.JTextField();
        btnCrearProm = new javax.swing.JButton();
        btnModificarProm = new javax.swing.JButton();
        btnEliminarprom = new javax.swing.JButton();
        lblFechFinal = new javax.swing.JLabel();
        txtFechaFinal = new javax.swing.JTextField();
        btnRegresar = new javax.swing.JButton();

        jList1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(jList1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Promociones");

        lblNombprom.setText("Nombre");

        lbltipoProm.setText("Tipo");

        lblMontoProm.setText("Monto");

        tblPromociones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Nombre", "Tipo", "Monto", "Fecha inicio ", "Fecha final"
            }
        ));
        jScrollPane2.setViewportView(tblPromociones);

        lblFechaInicio.setText("Fecha inicio");

        txtTipoprom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTipopromActionPerformed(evt);
            }
        });

        txtMontoprom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMontopromActionPerformed(evt);
            }
        });

        btnCrearProm.setText("Crear");
        btnCrearProm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearPromActionPerformed(evt);
            }
        });

        btnModificarProm.setText("Modificar");
        btnModificarProm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarPromActionPerformed(evt);
            }
        });

        btnEliminarprom.setText("Eliminar");
        btnEliminarprom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarpromActionPerformed(evt);
            }
        });

        lblFechFinal.setText("Fecha final");

        txtFechaFinal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFechaFinalActionPerformed(evt);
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
                .addContainerGap()
                .addComponent(btnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(1003, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(124, 124, 124)
                                .addComponent(jLabel1))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(30, 30, 30)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(48, 48, 48)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(txtFechaFinal, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtFechaInicio, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(lblMontoProm, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lbltipoProm, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblNombprom, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(72, 72, 72)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtTipoprom, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtMontoprom, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtNombreprom, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addComponent(lblFechFinal, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(135, 135, 135))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(142, 142, 142)
                                .addComponent(btnModificarProm, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnCrearProm, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(57, 57, 57)
                        .addComponent(btnEliminarprom, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addComponent(jScrollPane2)
                .addGap(19, 19, 19))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(btnRegresar)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1)
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombreprom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNombprom))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbltipoProm)
                            .addComponent(txtTipoprom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblMontoProm)
                            .addComponent(txtMontoprom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblFechaInicio)
                            .addComponent(txtFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFechFinal)
                            .addComponent(txtFechaFinal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(45, 45, 45)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnCrearProm)
                            .addComponent(btnModificarProm)
                            .addComponent(btnEliminarprom)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 468, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(91, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTipopromActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTipopromActionPerformed
        String texto = txtTipoprom.getText().trim().toUpperCase();
        if (!texto.equals("PORCENTAJE") && !texto.equals("MONTO_FIJO")) {
            txtTipoprom.setText("");
        }
    }//GEN-LAST:event_txtTipopromActionPerformed

    private void txtMontopromActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMontopromActionPerformed
        txtFechaInicio.requestFocus();
    }//GEN-LAST:event_txtMontopromActionPerformed

    private void btnCrearPromActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearPromActionPerformed
    if (!validarDatos()) return;
        
        try {
            String nombre = txtNombreprom.getText().trim();
            String tipo = txtTipoprom.getText().trim(); 
            double monto = Double.parseDouble(txtMontoprom.getText());
            LocalDate fechaInicio = LocalDate.parse(txtFechaInicio.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            LocalDate fechaFinal = LocalDate.parse(txtFechaFinal.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            
            if (fechaInicio.isAfter(fechaFinal)) {
                JOptionPane.showMessageDialog(this, "❌ FECHA INICIO > FECHA FINAL");
                return;
            }

            Promocion nuevaProm = new Promocion(nombre, tipo, monto, fechaInicio, fechaFinal, true);
            AlmacenPromociones.listaPromociones.add(nuevaProm);
            
            JOptionPane.showMessageDialog(this, "✅ PROMOCIÓN CREADA EXITOSAMENTE");
            limpiarFormulario();
            cargarTabla();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "❌ ERROR: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnCrearPromActionPerformed

    private void txtFechaFinalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFechaFinalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtFechaFinalActionPerformed

    private void btnModificarPromActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarPromActionPerformed
    int fila = tblPromociones.getSelectedRow();
        if (fila >= 0) {
            try {
                Promocion promo = AlmacenPromociones.listaPromociones.get(fila);
                
                promo.setNombre(txtNombreprom.getText().trim());
                promo.setTipo(txtTipoprom.getText().trim());
                promo.setMonto(Double.parseDouble(txtMontoprom.getText()));
                promo.setFechaInicio(LocalDate.parse(txtFechaInicio.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                promo.setFechaFin(LocalDate.parse(txtFechaFinal.getText(), DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                
                cargarTabla();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this, "✅ MODIFICADO");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una fila");
        }                                                

    }//GEN-LAST:event_btnModificarPromActionPerformed

    private void btnEliminarpromActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarpromActionPerformed
        int fila = tblPromociones.getSelectedRow();
        if (fila >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                AlmacenPromociones.listaPromociones.remove(fila);
                cargarTabla();
                limpiarFormulario();
            }
        }
    }//GEN-LAST:event_btnEliminarpromActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        PanelAdministrador panel = new PanelAdministrador();
        panel.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed
private void tblPromocionesMouseClicked(java.awt.event.MouseEvent evt) {                                            
        int fila = tblPromociones.getSelectedRow();
        if (fila >= 0) {
            Promocion p = AlmacenPromociones.listaPromociones.get(fila);
            txtNombreprom.setText(p.getNombre());
            txtTipoprom.setText(p.getTipo());
            txtMontoprom.setText(String.valueOf(p.getMonto()));
            txtFechaInicio.setText(p.getFechaInicio().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
            txtFechaFinal.setText(p.getFechaFin().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }
    }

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
            java.util.logging.Logger.getLogger(FrmPromociones.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmPromociones.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmPromociones.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmPromociones.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmPromociones().setVisible(true);
            }
        });
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCrearProm;
    private javax.swing.JButton btnEliminarprom;
    private javax.swing.JButton btnModificarProm;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JList<String> jList1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblFechFinal;
    private javax.swing.JLabel lblFechaInicio;
    private javax.swing.JLabel lblMontoProm;
    private javax.swing.JLabel lblNombprom;
    private javax.swing.JLabel lbltipoProm;
    private javax.swing.JTable tblPromociones;
    private javax.swing.JTextField txtFechaFinal;
    private javax.swing.JTextField txtFechaInicio;
    private javax.swing.JTextField txtMontoprom;
    private javax.swing.JTextField txtNombreprom;
    private javax.swing.JTextField txtTipoprom;
    // End of variables declaration//GEN-END:variables
}

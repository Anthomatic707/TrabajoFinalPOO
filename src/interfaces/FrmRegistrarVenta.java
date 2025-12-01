package interfaces;

import clases.AlmacenCotizaciones;
import clases.AlmacenVentas; 
import clases.Cotizacion;
import clases.Venta;         
import clases.Vehiculo;
import clases.Pago;
import clases.Venta;
import clases.AlmacenVentas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.util.ArrayList;

public class FrmRegistrarVenta extends javax.swing.JFrame {
    DefaultTableModel modelo;
    private String textoUltimaBoleta = "";
    public FrmRegistrarVenta() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("Caja - Registrar Venta");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        configurarTabla();
        cargarCotizacionesPendientes();
    }
    private void configurarTabla() {
        modelo = new DefaultTableModel();
        modelo.addColumn("Cod. Cotización");
        modelo.addColumn("Cliente");
        modelo.addColumn("Vehículo");
        modelo.addColumn("Total (S/)");
        tblCotizaciones.setModel(modelo);
    }
    
    private void cargarCotizacionesPendientes() {
        modelo.setRowCount(0);
        
        for (Cotizacion c : AlmacenCotizaciones.listaCotizaciones) {
            if (c.getVehiculo() != null) {
                if (c.getVehiculo().getEstado().equalsIgnoreCase("Disponible")) {
                    
                    modelo.addRow(new Object[]{
                        c.getCodigoCotizacion(),
                        c.getCliente().getNombres() + " " + c.getCliente().getApellidos(),
                        c.getVehiculo().getMarca() + " " + c.getVehiculo().getModelo(), 
                        String.format("%.2f", c.getPrecioFinal())
                    });
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblGestiondeVehiculos = new javax.swing.JLabel();
        btnFinalizarVenta = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCotizaciones = new javax.swing.JTable();
        btnAbonarCuota = new javax.swing.JButton();
        btnVerReporte = new javax.swing.JButton();
        btnImprimir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblGestiondeVehiculos.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblGestiondeVehiculos.setText("REGISTRAR VENTAS");

        btnFinalizarVenta.setText("Finalizar Venta");
        btnFinalizarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFinalizarVentaActionPerformed(evt);
            }
        });

        btnRegresar.setText("<--- Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        tblCotizaciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "", "", "", ""
            }
        ));
        jScrollPane1.setViewportView(tblCotizaciones);

        btnAbonarCuota.setText("Abonar Cuota");
        btnAbonarCuota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAbonarCuotaActionPerformed(evt);
            }
        });

        btnVerReporte.setText("Ver Reporte");
        btnVerReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerReporteActionPerformed(evt);
            }
        });

        btnImprimir.setText("Imprimir ultima boleta");
        btnImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(btnRegresar)
                .addGap(153, 153, 153)
                .addComponent(lblGestiondeVehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(64, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnImprimir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnVerReporte)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnAbonarCuota)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnFinalizarVenta))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 688, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblGestiondeVehiculos)
                    .addComponent(btnRegresar))
                .addGap(36, 36, 36)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnFinalizarVenta)
                    .addComponent(btnAbonarCuota)
                    .addComponent(btnVerReporte)
                    .addComponent(btnImprimir))
                .addContainerGap(62, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
    PanelVendedor panel = new PanelVendedor("Vendedor", "Activo");
        panel.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnFinalizarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarVentaActionPerformed
        int fila = tblCotizaciones.getSelectedRow();
        
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "⚠️ Seleccione una cotización primero.");
            return;
        }

        String codigoCot = modelo.getValueAt(fila, 0).toString();
        Cotizacion cotizacionElegida = null;
        
        for(Cotizacion c : AlmacenCotizaciones.listaCotizaciones){
            if(c.getCodigoCotizacion().equals(codigoCot)){
                cotizacionElegida = c;
                break;
            }
        }

        if (cotizacionElegida == null) return;
        
        String[] medios = {"Efectivo", "Tarjeta de Crédito/Débito", "Transferencia Bancaria"};
        String metodo = (String) JOptionPane.showInputDialog(this, 
                "Monto a pagar: S/ " + cotizacionElegida.getPrecioFinal() + "\nSeleccione método de pago:",
                "Procesar Pago",
                JOptionPane.QUESTION_MESSAGE,
                null,
                medios,
                medios[0]);

        if (metodo == null) return; 

        cotizacionElegida.getVehiculo().setEstado("Vendido");

        String codigoVenta = "VEN-" + System.currentTimeMillis();
        Venta nuevaVenta = new Venta(codigoVenta, cotizacionElegida);
        
        nuevaVenta.registrarPago(cotizacionElegida.getPrecioFinal(), metodo); 
        
        AlmacenVentas.listaVentas.add(nuevaVenta);

        textoUltimaBoleta = nuevaVenta.generarBoleta(); 

        JTextArea area = new JTextArea(textoUltimaBoleta);
        area.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Comprobante de Venta", JOptionPane.INFORMATION_MESSAGE);

        cargarCotizacionesPendientes();
        JOptionPane.showMessageDialog(this, "¡Venta registrada con éxito!");
    }//GEN-LAST:event_btnFinalizarVentaActionPerformed

    private void btnAbonarCuotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAbonarCuotaActionPerformed
    ArrayList<Venta> deudores = new ArrayList<>();
        for (Venta v : AlmacenVentas.listaVentas) {
            if (!v.estaPagadaTotalmente()) {
                deudores.add(v);
            }
        }

        if (deudores.isEmpty()) {
            JOptionPane.showMessageDialog(this, "¡Excelente! No hay clientes con deuda pendiente.");
            return;
        }

        Object[] opciones = deudores.toArray();
        Venta seleccion = (Venta) JOptionPane.showInputDialog(this, "Seleccione Venta con Deuda:", "Abonar Cuota", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        if (seleccion != null) {
            try {
                double pendiente = seleccion.getSaldoPendiente();
                String montoStr = JOptionPane.showInputDialog("Cliente: " + seleccion.getCotizacion().getCliente().getNombres() + "\nDeuda Pendiente: S/ " + pendiente + "\n\nIngrese monto a abonar:");
                if (montoStr == null) return;
                
                double monto = Double.parseDouble(montoStr);
                
                if (monto > pendiente) {
                    JOptionPane.showMessageDialog(this, "El monto excede la deuda.");
                    return;
                }
                seleccion.registrarPago(monto, "Pago Cuota");
                JOptionPane.showMessageDialog(this, "¡Abono registrado correctamente!\nNuevo Saldo: S/ " + seleccion.getSaldoPendiente());

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Monto inválido.");
            }
        }
    }//GEN-LAST:event_btnAbonarCuotaActionPerformed

    private void btnVerReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerReporteActionPerformed
    String reporte = "--- HISTORIAL DE VENTAS ---\n\n";
        for (Venta v : AlmacenVentas.listaVentas) {
            reporte += v.getCodigoVenta() + " | Cliente: " + v.getCotizacion().getCliente().getNombres() + "\n";
            reporte += "Estado: " + (v.estaPagadaTotalmente() ? "PAGADO" : "DEUDA (S/ " + v.getSaldoPendiente() + ")") + "\n";
            reporte += "---------------------------------\n";
        }
        JTextArea area = new JTextArea(reporte);
        JOptionPane.showMessageDialog(this, new JScrollPane(area), "Reporte Rápido", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_btnVerReporteActionPerformed

    private void btnImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirActionPerformed
    if (textoUltimaBoleta.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay ninguna venta reciente para imprimir.");
            return;
        }
        JTextArea areaImpresion = new JTextArea(textoUltimaBoleta);

        try {

            boolean completo = areaImpresion.print(); 
            
            if (completo) {
                JOptionPane.showMessageDialog(this, "¡Impresión Completada!");
            } else {
                JOptionPane.showMessageDialog(this, "Impresión Cancelada");
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al imprimir: " + e.getMessage());
        }
    }//GEN-LAST:event_btnImprimirActionPerformed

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
            java.util.logging.Logger.getLogger(FrmRegistrarVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmRegistrarVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmRegistrarVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmRegistrarVenta.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmRegistrarVenta().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAbonarCuota;
    private javax.swing.JButton btnFinalizarVenta;
    private javax.swing.JButton btnImprimir;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnVerReporte;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblGestiondeVehiculos;
    private javax.swing.JTable tblCotizaciones;
    // End of variables declaration//GEN-END:variables
}

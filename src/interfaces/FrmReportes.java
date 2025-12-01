package interfaces;

import clases.*;
import javax.swing.*;
import java.util.HashMap;
import java.util.Map;
public class FrmReportes extends javax.swing.JFrame {
    
    public FrmReportes() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("Reportes de Gestión");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        txtPantalla.setEditable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblGestiondeVehiculos = new javax.swing.JLabel();
        btnRepVentas = new javax.swing.JButton();
        btnRepIngresos = new javax.swing.JButton();
        btnRepClientes = new javax.swing.JButton();
        btnRepVehiculos = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtPantalla = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblGestiondeVehiculos.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblGestiondeVehiculos.setText("Reportes");

        btnRepVentas.setText("Reporte Ventas");
        btnRepVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRepVentasActionPerformed(evt);
            }
        });

        btnRepIngresos.setText("Reporte Ingresos");
        btnRepIngresos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRepIngresosActionPerformed(evt);
            }
        });

        btnRepClientes.setText("Reporte Clientes");
        btnRepClientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRepClientesActionPerformed(evt);
            }
        });

        btnRepVehiculos.setText("Reporte Vehiculos");
        btnRepVehiculos.setToolTipText("");
        btnRepVehiculos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRepVehiculosActionPerformed(evt);
            }
        });

        btnRegresar.setText("<-- Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        txtPantalla.setColumns(20);
        txtPantalla.setRows(5);
        jScrollPane1.setViewportView(txtPantalla);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(btnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(155, 155, 155)
                        .addComponent(lblGestiondeVehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(66, 66, 66)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnRepVehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnRepVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnRepIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnRepClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblGestiondeVehiculos)
                    .addComponent(btnRegresar))
                .addGap(27, 27, 27)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 264, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRepVehiculos, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRepVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRepIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRepClientes, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRepVehiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepVehiculosActionPerformed
    int disponibles = 0;
        int vendidos = 0;
        StringBuilder sb = new StringBuilder();
        
        sb.append("=== ESTADO DE FLOTA VEHICULAR ===\n\n");
        sb.append(String.format("%-15s %-15s %-15s %-10s\n", "MARCA", "MODELO", "PRECIO", "ESTADO"));
        sb.append("----------------------------------------------------------\n");
        
        for (Vehiculo v : AlmacenVehiculos.vehiculos) {
            sb.append(String.format("%-15s %-15s S/%-14.2f %-10s\n", 
                    v.getMarca(), v.getModelo(), v.getPrecioBase(), v.getEstado()));
            
            if (v.getEstado().equalsIgnoreCase("Disponible")) disponibles++;
            if (v.getEstado().equalsIgnoreCase("Vendido")) vendidos++;
        }
        
        sb.append("\n---------------- RESUMEN ----------------\n");
        sb.append("TOTAL VEHÍCULOS: ").append(AlmacenVehiculos.vehiculos.size()).append("\n");
        sb.append("DISPONIBLES:     ").append(disponibles).append("\n");
        sb.append("VENDIDOS:        ").append(vendidos).append("\n");
        
        txtPantalla.setText(sb.toString());
    }//GEN-LAST:event_btnRepVehiculosActionPerformed

    private void btnRepVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepVentasActionPerformed
        HashMap<String, Double> ventasPorVendedor = new HashMap<>();
        
        for (Venta v : AlmacenVentas.listaVentas) {
            String vendedor = v.getCotizacion().getNombreVendedor();
            double monto = v.getCotizacion().getPrecioFinal();
            
            ventasPorVendedor.put(vendedor, ventasPorVendedor.getOrDefault(vendedor, 0.0) + monto);
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== RENDIMIENTO DE VENDEDORES ===\n\n");
        
        for (Map.Entry<String, Double> entry : ventasPorVendedor.entrySet()) {
            sb.append("VENDEDOR: ").append(entry.getKey()).append("\n");
            sb.append("TOTAL VENDIDO: S/ ").append(String.format("%.2f", entry.getValue())).append("\n");
            sb.append("---------------------------------\n");
        }
        
        if (ventasPorVendedor.isEmpty()) sb.append("No hay ventas registradas aún.");
        txtPantalla.setText(sb.toString());
    }//GEN-LAST:event_btnRepVentasActionPerformed

    private void btnRepIngresosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepIngresosActionPerformed
        double totalIngresos = 0;
        double totalDescuentos = 0;
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE FINANCIERO ===\n\n");
        
        for (Venta v : AlmacenVentas.listaVentas) {
            double precioBase = v.getCotizacion().getVehiculo().getPrecioBase();
            double precioFinal = v.getCotizacion().getPrecioFinal();
            double descuento = precioBase - precioFinal;
            
            totalIngresos += precioFinal;
            totalDescuentos += descuento;
            
            sb.append("VENTA: ").append(v.getCodigoVenta()).append("\n");
            sb.append(" - Precio Base: S/ ").append(String.format("%.2f", precioBase)).append("\n");
            sb.append(" - Descuento:   S/ ").append(String.format("%.2f", descuento)).append("\n");
            sb.append(" - Final:       S/ ").append(String.format("%.2f", precioFinal)).append("\n\n");
        }
        
        sb.append("=================================\n");
        sb.append("INGRESOS TOTALES:    S/ ").append(String.format("%.2f", totalIngresos)).append("\n");
        sb.append("DESCUENTOS OTORGADOS: S/ ").append(String.format("%.2f", totalDescuentos)).append("\n");
        
        txtPantalla.setText(sb.toString());
    }//GEN-LAST:event_btnRepIngresosActionPerformed

    private void btnRepClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRepClientesActionPerformed
    HashMap<String, Integer> comprasCliente = new HashMap<>();
        
        for (Venta v : AlmacenVentas.listaVentas) {
            String cliente = v.getCotizacion().getCliente().getNombres() + " " + v.getCotizacion().getCliente().getApellidos();
            comprasCliente.put(cliente, comprasCliente.getOrDefault(cliente, 0) + 1);
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("=== CLIENTES FRECUENTES ===\n\n");
        
        for (Map.Entry<String, Integer> entry : comprasCliente.entrySet()) {
            sb.append("CLIENTE: ").append(entry.getKey()).append("\n");
            sb.append("CANTIDAD DE COMPRAS: ").append(entry.getValue()).append("\n");
            sb.append("----------------------------\n");
        }
        txtPantalla.setText(sb.toString());    
    }//GEN-LAST:event_btnRepClientesActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        PanelAdministrador panelAdmin = new PanelAdministrador();
        panelAdmin.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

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
            java.util.logging.Logger.getLogger(FrmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmReportes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmReportes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegresar;
    private javax.swing.JButton btnRepClientes;
    private javax.swing.JButton btnRepIngresos;
    private javax.swing.JButton btnRepVehiculos;
    private javax.swing.JButton btnRepVentas;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblGestiondeVehiculos;
    private javax.swing.JTextArea txtPantalla;
    // End of variables declaration//GEN-END:variables
}

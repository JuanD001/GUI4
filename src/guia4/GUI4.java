
package guia4;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;
import javax.swing.JOptionPane;


public class GUI4 extends javax.swing.JFrame {

   
    public GUI4() {
        initComponents();
    }

    
    int i = 0;
    int vehiculoSeleccionado = -1;
    long tiempoInicio = 0;
    boolean carreraTerminada = false;
    long[] tiemposFinalizacion = new long[10];
    boolean[] vehiculosTerminados = new boolean[10];
    
    Timer tiempo = new Timer (50, new ActionListener ()
    {
    public void actionPerformed(ActionEvent e)
    {
    metodo();
    }
    });   

    
    int n1 = (int)(Math.random()*10)+2;
    int n2 = (int)(Math.random()*10)+2;
    int n3 = (int)(Math.random()*10)+2;
    int n4 = (int)(Math.random()*10)+2;
    int n5 = (int)(Math.random()*10)+2;
    int n6 = (int)(Math.random()*10)+2;
    int n7 = (int)(Math.random()*10)+2;
    int n8 = (int)(Math.random()*10)+2;
    int n9 = (int)(Math.random()*10)+2;
    int n10 = (int)(Math.random()*10)+2;
    
    public void metodo(){
        i++;
        panel42.x=i*n1;
        panel42.x2=i*n2;
        panel42.x3=i*n3;
        panel42.x4=i*n4;
        panel42.x5=i*n5;
        panel42.x6=i*n6;
        panel42.x7=i*n7;
        panel42.x8=i*n8;
        panel42.x9=i*n9;
        panel42.x0=i*n10;
        
        if (panel42.x >= 600 && !vehiculosTerminados[0]) { vehiculosTerminados[0] = true; tiemposFinalizacion[0] = System.currentTimeMillis() - tiempoInicio; }
        if (panel42.x2 >= 600 && !vehiculosTerminados[1]) { vehiculosTerminados[1] = true; tiemposFinalizacion[1] = System.currentTimeMillis() - tiempoInicio; }
        if (panel42.x3 >= 600 && !vehiculosTerminados[2]) { vehiculosTerminados[2] = true; tiemposFinalizacion[2] = System.currentTimeMillis() - tiempoInicio; }
        if (panel42.x4 >= 600 && !vehiculosTerminados[3]) { vehiculosTerminados[3] = true; tiemposFinalizacion[3] = System.currentTimeMillis() - tiempoInicio; }
        if (panel42.x5 >= 600 && !vehiculosTerminados[4]) { vehiculosTerminados[4] = true; tiemposFinalizacion[4] = System.currentTimeMillis() - tiempoInicio; }
        if (panel42.x6 >= 600 && !vehiculosTerminados[5]) { vehiculosTerminados[5] = true; tiemposFinalizacion[5] = System.currentTimeMillis() - tiempoInicio; }
        if (panel42.x7 >= 600 && !vehiculosTerminados[6]) { vehiculosTerminados[6] = true; tiemposFinalizacion[6] = System.currentTimeMillis() - tiempoInicio; }
        if (panel42.x8 >= 600 && !vehiculosTerminados[7]) { vehiculosTerminados[7] = true; tiemposFinalizacion[7] = System.currentTimeMillis() - tiempoInicio; }
        if (panel42.x9 >= 600 && !vehiculosTerminados[8]) { vehiculosTerminados[8] = true; tiemposFinalizacion[8] = System.currentTimeMillis() - tiempoInicio; }
        if (panel42.x0 >= 600 && !vehiculosTerminados[9]) { vehiculosTerminados[9] = true; tiemposFinalizacion[9] = System.currentTimeMillis() - tiempoInicio; }
        
        
        panel42.repaint();
        if (panel42.x >= 600 && panel42.x2 >= 600 && panel42.x3 >= 600 && panel42.x4 >= 600 
            && panel42.x5 >= 600 && panel42.x6 >= 600 && panel42.x7 >= 600 && panel42.x8 >= 600 
            && panel42.x9 >= 600 && panel42.x0 >= 600) {
            tiempo.stop();
            carreraTerminada = true;
            mostrarResultados();
        }

    }
    
    
        private void mostrarResultados() {
        // Crear array con tiempos de finalización
        long[] tiempos = tiemposFinalizacion.clone();
        
        // Crear array de índices para ordenar
        Integer[] indices = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        
        // Ordenar por tiempo (menor tiempo = llegó primero)
        for (int j = 0; j < indices.length; j++) {
            for (int k = j + 1; k < indices.length; k++) {
                if (tiempos[indices[k]] < tiempos[indices[j]]) {
                    int temp = indices[j];
                    indices[j] = indices[k];
                    indices[k] = temp;
                }
            }
        }
        
        // Crear tabla de resultados
        String[] columnas = {"Posición", "Vehículo", "Tiempo (s)"};
        Object[][] datos = new Object[10][3];
        
        for (int j = 0; j < 10; j++) {
            int idx = indices[j];
            double tiempoSegundos = tiempos[idx] / 1000.0;
            datos[j][0] = (j + 1) + "º";
            datos[j][1] = "Vehículo " + (idx + 1);
            datos[j][2] = String.format("%.2f s", tiempoSegundos);
        }
        
        javax.swing.JTable tabla = new javax.swing.JTable(datos, columnas);
        tabla.setEnabled(false);
        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(tabla);
        
        javax.swing.JPanel panelResultados = new javax.swing.JPanel();
        panelResultados.setLayout(new java.awt.BorderLayout());
        panelResultados.add(scrollPane, java.awt.BorderLayout.CENTER);
        
        if (vehiculoSeleccionado != -1) {
            int ganador = indices[0] + 1;
            String mensaje;
            if (ganador == vehiculoSeleccionado) {
                mensaje = "¡¡GANASTE LA APUESTA!!";
            } else {
                mensaje = "Perdiste la apuesta. Ganó el Vehículo " + ganador;
            }
            
            javax.swing.JLabel labelMensaje = new javax.swing.JLabel(mensaje);
            labelMensaje.setHorizontalAlignment(javax.swing.JLabel.CENTER);
            labelMensaje.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 14));
            panelResultados.add(labelMensaje, java.awt.BorderLayout.SOUTH);
        }
        
        JOptionPane.showMessageDialog(this, panelResultados, 
                                     "Fin de la Carrera", JOptionPane.INFORMATION_MESSAGE);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel42 = new guia4.Panel4();
        jComboBox1 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jSlider1 = new javax.swing.JSlider();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout panel42Layout = new javax.swing.GroupLayout(panel42);
        panel42.setLayout(panel42Layout);
        panel42Layout.setHorizontalGroup(
            panel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
        );
        panel42Layout.setVerticalGroup(
            panel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 696, Short.MAX_VALUE)
        );

        jComboBox1.setFont(new java.awt.Font("Adobe Gothic Std B", 1, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Verde-Amarillo", "Gris", "Azul", "Naranja", "Verde", "Amarillo", "Morado", "Rosa", "Cyan", "Rojo" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jButton1.setText("INICIAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("REINICIAR");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jSlider1.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                jSlider1StateChanged(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panel42, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, 91, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jSlider1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panel42, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(jButton2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jSlider1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        int index = jComboBox1.getSelectedIndex();
        vehiculoSeleccionado = index + 1;
        JOptionPane.showMessageDialog(this, "Apostaste por el Vehículo " + vehiculoSeleccionado);
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        iniciarCarrera();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        reiniciarCarrera();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jSlider1StateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jSlider1StateChanged
        tiempo.setDelay(jSlider1.getValue()*5);
    }//GEN-LAST:event_jSlider1StateChanged

   
        private void iniciarCarrera() {
        if (!tiempo.isRunning() && !carreraTerminada) {
            i = 0;
            tiempoInicio = System.currentTimeMillis();
            tiempo.start();
        }
    }

    private void reiniciarCarrera() {
        tiempo.stop();
        i = 0;
        carreraTerminada = false;
        vehiculoSeleccionado = -1;
        
        n1 = (int)(Math.random() * 10) + 2;
        n2 = (int)(Math.random() * 10) + 2;
        n3 = (int)(Math.random() * 10) + 2;
        n4 = (int)(Math.random() * 10) + 2;
        n5 = (int)(Math.random() * 10) + 2;
        n6 = (int)(Math.random() * 10) + 2;
        n7 = (int)(Math.random() * 10) + 2;
        n8 = (int)(Math.random() * 10) + 2;
        n9 = (int)(Math.random() * 10) + 2;
        n10 = (int)(Math.random() * 10) + 2;
        
        panel42.x = 0; panel42.x2 = 0; panel42.x3 = 0; panel42.x4 = 0; panel42.x5 = 0;
        panel42.x6 = 0; panel42.x7 = 0; panel42.x8 = 0; panel42.x9 = 0; panel42.x0 = 0;
        
        tiemposFinalizacion = new long[10];
        vehiculosTerminados = new boolean[10];
        
        jComboBox1.setSelectedIndex(0);
        panel42.repaint();
    }
    
    
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(GUI4.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GUI4().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JSlider jSlider1;
    private guia4.Panel4 panel42;
    // End of variables declaration//GEN-END:variables
}

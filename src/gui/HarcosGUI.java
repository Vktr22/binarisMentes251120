package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HarcosGUI extends javax.swing.JFrame {

    private JLabel harcosLabel;
    private JLabel varazsloLabel;
    private int harcosX = 50;
    private int varazsloX = 250;

    public HarcosGUI() {
        //initComponents();

        setTitle("Karakterek Pályán");
        setSize(400, 200);
        setLayout(null);

        // Karakterek megjelenítése
        harcosLabel = new JLabel("🤺 Harcos");
        harcosLabel.setBounds(harcosX, 50, 80, 30);
        add(harcosLabel);

        varazsloLabel = new JLabel("🧙 Varázsló");
        varazsloLabel.setBounds(varazsloX, 100, 80, 30);
        add(varazsloLabel);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnHarcos = new javax.swing.JButton();
        btnVarazslo = new javax.swing.JButton();
        lblHarcos = new javax.swing.JLabel();
        lblVarazslo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnHarcos.setText("Harcos lép");
        btnHarcos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHarcosActionPerformed(evt);
            }
        });

        btnVarazslo.setText("Varázsló lép");
        btnVarazslo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVarazsloActionPerformed(evt);
            }
        });

        lblHarcos.setText("🤺 Harcos");

        lblVarazslo.setText("🧙 Varázsló");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(btnHarcos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 84, Short.MAX_VALUE)
                .addComponent(btnVarazslo)
                .addGap(101, 101, 101))
            .addGroup(layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addComponent(lblHarcos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblVarazslo)
                .addGap(84, 84, 84))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(82, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblVarazslo)
                        .addGap(76, 76, 76))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lblHarcos)
                        .addGap(68, 68, 68)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnVarazslo)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnHarcos)))
                .addGap(85, 85, 85))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    private void btnVarazsloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVarazsloActionPerformed
        
        varazsloX -= 10; // hátra lép
        lblVarazslo.setLocation(varazsloX, lblVarazslo.getY());

    }//GEN-LAST:event_btnVarazsloActionPerformed

    private void btnHarcosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHarcosActionPerformed

   

    }//GEN-LAST:event_btnHarcosActionPerformed
    
    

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
            java.util.logging.Logger.getLogger(HarcosGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HarcosGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HarcosGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HarcosGUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HarcosGUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHarcos;
    private javax.swing.JButton btnVarazslo;
    private javax.swing.JLabel lblHarcos;
    private javax.swing.JLabel lblVarazslo;
    // End of variables declaration//GEN-END:variables
}

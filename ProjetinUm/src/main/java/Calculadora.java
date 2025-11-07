
import javax.swing.JOptionPane;

public class Calculadora extends javax.swing.JFrame {

    public Calculadora() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblVal1 = new javax.swing.JLabel();
        cxVal1 = new javax.swing.JTextField();
        btnSair = new javax.swing.JButton();
        lblVal2 = new javax.swing.JLabel();
        cxVal2 = new javax.swing.JTextField();
        btnSomar = new javax.swing.JButton();
        btnSubtrair = new javax.swing.JButton();
        btnMult = new javax.swing.JButton();
        btnDivis = new javax.swing.JButton();
        btnRaiz = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Calculadora");

        lblVal1.setFont(new java.awt.Font("Arial", 3, 14)); // NOI18N
        lblVal1.setText("Val1");

        cxVal1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cxVal1ActionPerformed(evt);
            }
        });

        btnSair.setText("Sair");
        btnSair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSairActionPerformed(evt);
            }
        });

        lblVal2.setFont(new java.awt.Font("Arial", 3, 14)); // NOI18N
        lblVal2.setText("Val2");

        cxVal2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cxVal2ActionPerformed(evt);
            }
        });

        btnSomar.setText("Somar");
        btnSomar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSomarActionPerformed(evt);
            }
        });

        btnSubtrair.setText("Subtrair");
        btnSubtrair.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubtrairActionPerformed(evt);
            }
        });

        btnMult.setText("Mult.");
        btnMult.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMultActionPerformed(evt);
            }
        });

        btnDivis.setText("Divis.");
        btnDivis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDivisActionPerformed(evt);
            }
        });

        btnRaiz.setText("Raiz Quadrada");
        btnRaiz.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRaizActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSomar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSubtrair)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnMult)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnDivis))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblVal1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxVal1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnSair)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblVal2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cxVal2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnRaiz))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblVal1)
                    .addComponent(cxVal1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblVal2)
                    .addComponent(cxVal2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSomar)
                    .addComponent(btnSubtrair)
                    .addComponent(btnMult)
                    .addComponent(btnDivis))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRaiz)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnSair)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cxVal1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cxVal1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cxVal1ActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        sair();
    }//GEN-LAST:event_btnSairActionPerformed

    private void cxVal2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cxVal2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cxVal2ActionPerformed

    public void somar() {

        try {
            int a = Integer.parseInt(cxVal1.getText());
            int b = Integer.parseInt(cxVal2.getText());
            int c = a + b;
            JOptionPane.showMessageDialog(
                    null,
                    ("resultado soma de "+a+" e "+b+" é igual a: "+c),
                    "soma",
                    1
            );
        } catch (NumberFormatException nfe) {
            erro();
        }
    }

    public void subtrair() {

        try {
            int a = Integer.parseInt(cxVal1.getText());
            int b = Integer.parseInt(cxVal2.getText());
            int c = a - b;
            JOptionPane.showMessageDialog(
                    null,
                    ("resultado subtração de "+a+" e "+b+" é igual a: "+c),
                    "subtrair",
                    1
            );
        } catch (NumberFormatException nfe) {
            erro();
        }
    }

    public void mult() {

        try {
            int a = Integer.parseInt(cxVal1.getText());
            int b = Integer.parseInt(cxVal2.getText());
            int c = a * b;
            JOptionPane.showMessageDialog(
                    null,
                    ("resultado multiplicação de "+a+" e "+b+" é igual a: "+c),
                    "mult",
                    1
            );
        } catch (NumberFormatException nfe) {
            erro();
        }

    }

    public void divis() {

        try {
            int a = Integer.parseInt(cxVal1.getText());
            int b = Integer.parseInt(cxVal2.getText());
            int c = a / b;
            JOptionPane.showMessageDialog(
                    null,
                    ("resultado divisão de "+a+" e "+b+" é igual a: "+c),
                    "divisao",
                    1
            );
        } catch (NumberFormatException nfe) {
            erro();
        }
    }

    public void raiz() {

        try {
            int a = Integer.parseInt(cxVal1.getText());

            double c = Math.sqrt(a);
            JOptionPane.showMessageDialog(
                    null,
                    ("resultado raíz de "+a+" é igual a: "+c),
                    "raiz",
                    1
            );
        } catch (NumberFormatException nfe) {
            erro();
        }
    }
    
    public void erro(){
        JOptionPane.showMessageDialog(
            null,
            "Os valores devem ser inteiros",
            "Erro de dados",
            JOptionPane.ERROR_MESSAGE
        );
        cxVal1.setText("");
        cxVal2.setText("");
        cxVal1.requestFocus();
    }

    private void btnSomarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSomarActionPerformed
        somar();
    }//GEN-LAST:event_btnSomarActionPerformed

    private void btnSubtrairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubtrairActionPerformed
        subtrair();
    }//GEN-LAST:event_btnSubtrairActionPerformed

    private void btnMultActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMultActionPerformed
        mult();
    }//GEN-LAST:event_btnMultActionPerformed

    private void btnDivisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDivisActionPerformed
        divis();
    }//GEN-LAST:event_btnDivisActionPerformed

    private void btnRaizActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRaizActionPerformed
        raiz();
    }//GEN-LAST:event_btnRaizActionPerformed

    public void sair() {
        int resp = JOptionPane.showConfirmDialog(
                null,
                "deseja sair?",
                "saida",
                JOptionPane.YES_NO_OPTION
        );
        if (resp == 0) {
            dispose();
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
            java.util.logging.Logger.getLogger(Calculadora.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Calculadora.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Calculadora.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Calculadora.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Calculadora().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDivis;
    private javax.swing.JButton btnMult;
    private javax.swing.JButton btnRaiz;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnSomar;
    private javax.swing.JButton btnSubtrair;
    private javax.swing.JTextField cxVal1;
    private javax.swing.JTextField cxVal2;
    private javax.swing.JLabel lblVal1;
    private javax.swing.JLabel lblVal2;
    // End of variables declaration//GEN-END:variables
}


package excursaoTelas;


public class TelaInicial extends javax.swing.JFrame {
 private excursao.responsavel usuarioLogado;
    
    public TelaInicial() {
        initComponents();
    }
  public TelaInicial(excursao.responsavel usuarioLogado){
      initComponents();
      this.usuarioLogado = usuarioLogado;
  }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        ButtonExcursao = new javax.swing.JButton();
        ButtonPassageiro = new javax.swing.JButton();
        ButtonPagamento = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 51, 153));
        jLabel1.setText("BEM-VINDO!");

        ButtonExcursao.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        ButtonExcursao.setMnemonic('E');
        ButtonExcursao.setText("CADASTRAR EXCURSÃO");
        ButtonExcursao.setToolTipText("ALT+E");
        ButtonExcursao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonExcursaoActionPerformed(evt);
            }
        });

        ButtonPassageiro.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        ButtonPassageiro.setMnemonic('C');
        ButtonPassageiro.setText("CADASTRAR PASSAGEIRO");
        ButtonPassageiro.setToolTipText("ALT+C");
        ButtonPassageiro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonPassageiroActionPerformed(evt);
            }
        });

        ButtonPagamento.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        ButtonPagamento.setMnemonic('P');
        ButtonPagamento.setText("PLANILHA PAGAMENTO");
        ButtonPagamento.setToolTipText("ALT+P");
        ButtonPagamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonPagamentoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(85, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(ButtonExcursao, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ButtonPassageiro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ButtonPagamento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(78, 78, 78))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(137, 137, 137))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)
                .addComponent(ButtonPagamento, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(ButtonExcursao, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(ButtonPassageiro, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ButtonExcursaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonExcursaoActionPerformed
        
        Excursao excursao = new Excursao(this);
        excursao.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_ButtonExcursaoActionPerformed

    private void ButtonPagamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonPagamentoActionPerformed
        
        planilha Planilha = new planilha();
        Planilha.setVisible(true);
    }//GEN-LAST:event_ButtonPagamentoActionPerformed

    private void ButtonPassageiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonPassageiroActionPerformed
        
        Passageiro passageiro = new Passageiro(this);
        passageiro.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_ButtonPassageiroActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaInicial().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonExcursao;
    private javax.swing.JButton ButtonPagamento;
    private javax.swing.JButton ButtonPassageiro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}

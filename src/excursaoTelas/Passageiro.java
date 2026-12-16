

        
package excursaoTelas;

import excursao.pagamento;

import javax.swing.JOptionPane;





public class Passageiro extends javax.swing.JFrame {
  
    private TelaInicial telaInicial;
    
    public Passageiro() {
        initComponents();
        carregarExcursoes();
      
        
        
    }
    
    public Passageiro(TelaInicial telaInicial){
            initComponents();
            this.telaInicial = telaInicial;
        }
    private void carregarExcursoes(){
        cmbExcursao.removeAllItems();
        dao.ExcursaoDao daoExcursao = new dao.ExcursaoDao();
        for(excursao.Excursao ex : daoExcursao.listarAtivas()){
            cmbExcursao.addItem(ex);
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        LabelNome = new javax.swing.JLabel();
        LabelCpf = new javax.swing.JLabel();
        LabelTelefone = new javax.swing.JLabel();
        txtNomeP = new javax.swing.JTextField();
        txtCpf = new javax.swing.JTextField();
        txtTelefone = new javax.swing.JTextField();
        ButtonSalvar = new javax.swing.JButton();
        LabelPagamento = new javax.swing.JLabel();
        txtForma = new javax.swing.JTextField();
        ButtonVoltar = new javax.swing.JButton();
        cmbExcursao = new javax.swing.JComboBox<>();
        LabelExcursao = new javax.swing.JLabel();
        CheckBoxPagamento = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        LabelNome.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelNome.setText("NOME:");

        LabelCpf.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelCpf.setText("CPF:");

        LabelTelefone.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelTelefone.setText("TELEFONE:");

        txtTelefone.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefoneActionPerformed(evt);
            }
        });

        ButtonSalvar.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        ButtonSalvar.setMnemonic('S');
        ButtonSalvar.setText("SALVAR");
        ButtonSalvar.setToolTipText("ALT+S");
        ButtonSalvar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonSalvarActionPerformed(evt);
            }
        });

        LabelPagamento.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelPagamento.setText("FORMA DE PAGAMENTO:");

        txtForma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFormaActionPerformed(evt);
            }
        });

        ButtonVoltar.setText("<VOLTAR");
        ButtonVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonVoltarActionPerformed(evt);
            }
        });

        cmbExcursao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbExcursaoActionPerformed(evt);
            }
        });

        LabelExcursao.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelExcursao.setText("EXCURSÃO:");

        CheckBoxPagamento.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        CheckBoxPagamento.setText("PAGO");
        CheckBoxPagamento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckBoxPagamentoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LabelPagamento)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtForma, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(CheckBoxPagamento))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(ButtonVoltar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(LabelTelefone)
                            .addComponent(LabelCpf)
                            .addComponent(LabelNome)
                            .addComponent(LabelExcursao, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbExcursao, 0, 110, Short.MAX_VALUE)
                            .addComponent(txtNomeP)
                            .addComponent(txtCpf)
                            .addComponent(txtTelefone)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(149, 149, 149)
                        .addComponent(ButtonSalvar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNomeP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LabelNome)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LabelCpf))))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTelefone, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LabelTelefone))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbExcursao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LabelExcursao, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelPagamento)
                    .addComponent(txtForma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CheckBoxPagamento))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addComponent(ButtonSalvar)
                .addGap(9, 9, 9)
                .addComponent(ButtonVoltar)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtTelefoneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefoneActionPerformed
        
    }//GEN-LAST:event_txtTelefoneActionPerformed

    private void ButtonSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonSalvarActionPerformed
        
        String nome = txtNomeP.getText().trim();
        String Cpf = txtCpf.getText().trim();
        String Telefone = txtTelefone.getText().trim();
        excursao.Excursao excursaoSelecionada = (excursao.Excursao) cmbExcursao.getSelectedItem();
        if(excursaoSelecionada == null){
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma excursão");
            cmbExcursao.requestFocus();
            return;
        }
        int idExcursao = excursaoSelecionada.getId();
        String excursaoDigitada = excursaoSelecionada.getNome();
        
        if(nome.isEmpty()){
           javax.swing.JOptionPane.showMessageDialog(this,"Preencha o nome do pssageiro");
           txtNomeP.requestFocus();
           return;
        }
        String cpfLimpo = Cpf.replaceAll("[^0-9]","");
        if(cpfLimpo.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this,"Preencha o CPF.");
            txtCpf.requestFocus();
            return;
        }
        if(cpfLimpo.length()!=11){
            javax.swing.JOptionPane.showMessageDialog(this,"O CPF deve ter 11 digitos");
           txtCpf.requestFocus();
            return; 
       
        }
        if(Telefone.isEmpty()){
           javax.swing.JOptionPane.showMessageDialog(this,"Preencha o telefone");
           txtTelefone.requestFocus();
           return;
        }
        excursao.passageiro p = new excursao.passageiro(nome, Cpf, Telefone, excursaoDigitada);
        
        String formaPagamento =  txtForma.getText();
        boolean pago = CheckBoxPagamento.isSelected();
        pagamento pag = new pagamento(new java.util.Date(),formaPagamento,pago);
        p.inscreverPassageiro(pag);
        
        dao.PassageiroDao dao = new dao.PassageiroDao();
        if(dao.cpfJaCadastrado(cpfLimpo)){
           javax.swing.JOptionPane.showMessageDialog(this,"Este cpf já esta cadastrado no sistema.","aviso",javax.swing.JOptionPane.WARNING_MESSAGE);
           txtCpf.requestFocus();
           return;
        }
        
        boolean salvou = dao.salvarComExcursao(p, idExcursao, formaPagamento, pago);
        if(!salvou){
            javax.swing.JOptionPane.showMessageDialog(this, "Erro ao guardar o passageiro e pagamento");
            return;
        }
        
                
        JOptionPane.showMessageDialog(this, "Passageiro  "+p.getNome()+" cadastrado com sucesso!");
        
        txtNomeP.setText("");
        txtCpf.setText("");
        txtTelefone.setText("");
        if(txtForma != null)txtForma.setText("");
        CheckBoxPagamento.setSelected(false);
    }//GEN-LAST:event_ButtonSalvarActionPerformed

    private void ButtonVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonVoltarActionPerformed
       
        TelaInicial tela = new TelaInicial();
        tela.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ButtonVoltarActionPerformed

    private void cmbExcursaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbExcursaoActionPerformed
       
    }//GEN-LAST:event_cmbExcursaoActionPerformed

    private void txtFormaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFormaActionPerformed
        
    }//GEN-LAST:event_txtFormaActionPerformed

    private void CheckBoxPagamentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CheckBoxPagamentoActionPerformed
        
    }//GEN-LAST:event_CheckBoxPagamentoActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Passageiro().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonSalvar;
    private javax.swing.JButton ButtonVoltar;
    private javax.swing.JCheckBox CheckBoxPagamento;
    private javax.swing.JLabel LabelCpf;
    private javax.swing.JLabel LabelExcursao;
    private javax.swing.JLabel LabelNome;
    private javax.swing.JLabel LabelPagamento;
    private javax.swing.JLabel LabelTelefone;
    private javax.swing.JComboBox<excursao.Excursao> cmbExcursao;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtForma;
    private javax.swing.JTextField txtNomeP;
    private javax.swing.JTextField txtTelefone;
    // End of variables declaration//GEN-END:variables
}

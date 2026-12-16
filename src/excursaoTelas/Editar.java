
package excursaoTelas;


public class Editar extends javax.swing.JFrame {

   
    public Editar() {
        initComponents();
    }
    
    private excursao.Planilha itemAtual;
    private planilha telaPlanilha;
    
    public Editar(excursao.Planilha item, planilha telaOrigem){
        initComponents();
        this.itemAtual = item ;
        this.telaPlanilha = telaOrigem;
        carregarExcursoes();
        preencherCampos();
    }
    private void carregarExcursoes(){
        CbExcursao.removeAllItems();
        
        dao.PassageiroDao dao = new dao.PassageiroDao();
        java.util.List<String> excursoes = dao.listarNomesExcursoes();
        
        for(String nomeExcursao : excursoes){
            CbExcursao.addItem(nomeExcursao);
        }
    }
    public void preencherCampos(){
        if(itemAtual == null){
            return;
        }
        
        txtNome.setText(itemAtual.getNome());
        txtCpf.setText(itemAtual.getCpf());
        txtForma.setText(itemAtual.getFormaPagamento());
        pago.setSelected("Sim".equalsIgnoreCase(itemAtual.getPago()));
        
        boolean encontrou = false;
        for(int i = 0; i < CbExcursao.getItemCount(); i++){
            Object itemCombo = CbExcursao.getItemAt(i);
             if(itemCombo != null && itemCombo.toString().equalsIgnoreCase(itemAtual.getNomeExcursao())){
                 CbExcursao.setSelectedIndex(i);
                 encontrou = true;
                 break;
             }
             
        }
        if(!encontrou && itemAtual.getNomeExcursao() != null){
            CbExcursao.addItem(itemAtual.getNomeExcursao());
            CbExcursao.setSelectedItem(itemAtual.getNomeExcursao());
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        LabelNome = new javax.swing.JLabel();
        LabelCpf = new javax.swing.JLabel();
        LabelFormaPagamento = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtCpf = new javax.swing.JTextField();
        txtForma = new javax.swing.JTextField();
        pago = new javax.swing.JCheckBox();
        CbExcursao = new javax.swing.JComboBox<>();
        LabelExcursao = new javax.swing.JLabel();
        ButtonEditar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        LabelNome.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LabelNome.setText("Nome:");

        LabelCpf.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LabelCpf.setText("CPF:");

        LabelFormaPagamento.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LabelFormaPagamento.setText("Forma de pagamento:");

        pago.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pago.setText("Pago");

        LabelExcursao.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        LabelExcursao.setText("Excursão:");

        ButtonEditar.setText("EDITAR");
        ButtonEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonEditarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelFormaPagamento)
                    .addComponent(LabelNome, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(LabelCpf, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtForma, javax.swing.GroupLayout.DEFAULT_SIZE, 116, Short.MAX_VALUE)
                    .addComponent(txtCpf)
                    .addComponent(txtNome))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(83, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LabelExcursao)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(CbExcursao, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 65, Short.MAX_VALUE)
                        .addComponent(pago)
                        .addGap(80, 80, 80))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ButtonEditar)
                .addGap(155, 155, 155))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelNome)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelCpf)
                    .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelFormaPagamento)
                    .addComponent(txtForma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(LabelExcursao)
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pago)
                    .addComponent(CbExcursao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(44, 44, 44)
                .addComponent(ButtonEditar)
                .addContainerGap(57, Short.MAX_VALUE))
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

    private void ButtonEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonEditarActionPerformed
        if (itemAtual == null){
            return;
        }
        
        String novoNome = txtNome.getText().trim();
        String novoCpf = txtCpf.getText().trim();
        String novaForma = txtForma.getText().trim();
        String novoPago = pago.isSelected()? "Sim" : "Não";
        Object excursaoSelecionadaObj = CbExcursao.getSelectedItem();
        String novaExcursao = excursaoSelecionadaObj != null ? excursaoSelecionadaObj.toString(): "";
        
        if(novoNome.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this,"Preencha o nome. ");
            return;
        }
        
        dao.PassageiroDao dao = new dao.PassageiroDao();
        boolean atualizouPagamento = dao.atualizarPagamentoPorId(
                itemAtual.getIdPagamento(),
                novaForma,
                novoPago
        );
        
        boolean atualizouPassageiro = dao.atualizarPassageiroPorId(itemAtual.getIdPassageiro(), novoNome, novoCpf);
        boolean atualizouExcursao = novaExcursao.isEmpty() || dao.atualizarExcursaoPagamentoPorId(itemAtual.getIdPagamento(), novaExcursao);
        
        if(atualizouPagamento && atualizouPassageiro && atualizouExcursao){
            if(telaPlanilha != null){
                telaPlanilha.preencherTabela();
            }
           javax.swing.JOptionPane.showMessageDialog(this,"Registro atualizado com sucesso "); 
           this.dispose();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this,"Erro ao atualizar os dados no banco. ");
        }
    }//GEN-LAST:event_ButtonEditarActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Editar().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonEditar;
    private javax.swing.JComboBox<String> CbExcursao;
    private javax.swing.JLabel LabelCpf;
    private javax.swing.JLabel LabelExcursao;
    private javax.swing.JLabel LabelFormaPagamento;
    private javax.swing.JLabel LabelNome;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JCheckBox pago;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtForma;
    private javax.swing.JTextField txtNome;
    // End of variables declaration//GEN-END:variables

   
}

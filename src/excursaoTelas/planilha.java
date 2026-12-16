
package excursaoTelas;




import javax.swing.table.DefaultTableModel;


public class planilha extends javax.swing.JFrame {
     private DefaultTableModel tableModel;
     private java.util.List<excursao.Planilha> listaPlanilha = new java.util.ArrayList<>();
    
    public planilha() {
        
        initComponents();
        iniciartabela();
        preencherTabela();
        
        
    }
    private void iniciartabela(){
        tableModel= (DefaultTableModel)TablePagamento.getModel();
    }
    public void preencherTabela(){
        iniciartabela();
        tableModel.setRowCount(0);
        
        dao.PassageiroDao dao = new dao.PassageiroDao();
       listaPlanilha = dao.listarPlanilhaPagamentos();
        
        for (excursao.Planilha linha : listaPlanilha){
            tableModel.addRow(new Object[]{
                linha.getNome(),
                linha.getCpf(),
                linha.getPago(),
                linha.getFormaPagamento(),
                linha.getNomeExcursao()
            });
        }
                
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablePagamento = new javax.swing.JTable();
        LabelPagamento = new javax.swing.JLabel();
        ButtonVoltar = new javax.swing.JButton();
        ButtonExcluir = new javax.swing.JButton();
        ButtonEditar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        TablePagamento.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "NOME", "CPF", "PAGO", "FORMA PAGAMENTO", "EXCURSAO"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(TablePagamento);

        LabelPagamento.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        LabelPagamento.setText("PAGAMENTOS");

        ButtonVoltar.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        ButtonVoltar.setMnemonic('V');
        ButtonVoltar.setText("<VOLTAR");
        ButtonVoltar.setToolTipText("ALT+V");
        ButtonVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonVoltarActionPerformed(evt);
            }
        });

        ButtonExcluir.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        ButtonExcluir.setMnemonic('D');
        ButtonExcluir.setText("EXCLUIR");
        ButtonExcluir.setToolTipText("ALT+D");
        ButtonExcluir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonExcluirActionPerformed(evt);
            }
        });

        ButtonEditar.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        ButtonEditar.setMnemonic('E');
        ButtonEditar.setText("EDITAR");
        ButtonEditar.setToolTipText("ALT+E");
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
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(LabelPagamento)
                .addContainerGap(474, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(42, 42, 42)
                .addComponent(ButtonVoltar)
                .addGap(106, 106, 106)
                .addComponent(ButtonExcluir)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ButtonEditar)
                .addGap(86, 86, 86))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(LabelPagamento)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonVoltar)
                    .addComponent(ButtonExcluir)
                    .addComponent(ButtonEditar))
                .addContainerGap(28, Short.MAX_VALUE))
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

    private void ButtonVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonVoltarActionPerformed
       
        TelaInicial tela = new TelaInicial();
        tela.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ButtonVoltarActionPerformed

    private void ButtonExcluirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonExcluirActionPerformed
        
        int linhaSelecionada = TablePagamento.getSelectedRow();
        
        if(linhaSelecionada < 0 || linhaSelecionada >= listaPlanilha.size()){
            javax.swing.JOptionPane.showMessageDialog(this, "Selecione uma linha para excluir");
            return;
        }
        
        excursao.Planilha item = listaPlanilha.get(linhaSelecionada);
        
        int confirmacao = javax.swing.JOptionPane.showConfirmDialog(this, "Deseja excluir este registro de pagamento de " + item.getNome() + "?"," Confirmar exclusão ", javax.swing.JOptionPane.YES_NO_OPTION); 
        
        if(confirmacao == javax.swing.JOptionPane.YES_OPTION){
            dao.PassageiroDao dao = new dao.PassageiroDao();
            boolean excluiu = dao.excluirPagamentoPorId(item.getIdPagamento());
              if(excluiu){
                  preencherTabela();
                  javax.swing.JOptionPane.showMessageDialog(this, "Registro excluido com sucesso");
              } else{
                  javax.swing.JOptionPane.showMessageDialog(this, "Não foi possivel excluir no banco"); 
              }
        }
    }//GEN-LAST:event_ButtonExcluirActionPerformed

    private void ButtonEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonEditarActionPerformed
       
        int linhaSelecionada = TablePagamento.getSelectedRow();
        
        if (linhaSelecionada <0 || linhaSelecionada >= listaPlanilha.size()){
            javax.swing.JOptionPane.showMessageDialog(this,"Selecione uma linha para editar");
            return;
        }
        
        excursao.Planilha itemSelecionado = listaPlanilha.get(linhaSelecionada);
        excursaoTelas.Editar telaEditar = new excursaoTelas.Editar(itemSelecionado,this);
        telaEditar.setLocationRelativeTo(this);
        telaEditar.setVisible(true);
    }//GEN-LAST:event_ButtonEditarActionPerformed

   
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new planilha().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonEditar;
    private javax.swing.JButton ButtonExcluir;
    private javax.swing.JButton ButtonVoltar;
    private javax.swing.JLabel LabelPagamento;
    private javax.swing.JTable TablePagamento;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}


package excursaoTelas;




public class Excursao extends javax.swing.JFrame {
  private TelaInicial telaInicial;
   
  public Excursao(TelaInicial telaInicial){
         initComponents();
         preencherComboResponsavel();
         this.telaInicial = telaInicial;
     }
    public Excursao() {
        initComponents();
      preencherComboResponsavel();
    }
     
 private void preencherComboResponsavel(){
     dao.ResponsavelDao dao = new dao.ResponsavelDao();
     cmbResponsavel.removeAllItems();
      for(excursao.responsavel r : dao.listarTodos()){
          cmbResponsavel.addItem(r);
      }
 }
 
 private String obterStatusExcursao(){
     return CheckBoxStatus.isSelected()?"A" : "I";
 }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        LabelNome = new javax.swing.JLabel();
        LabelLocal = new javax.swing.JLabel();
        LabelData = new javax.swing.JLabel();
        LabelValor = new javax.swing.JLabel();
        LabelVagas = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        txtLocal = new javax.swing.JTextField();
        txtData = new javax.swing.JTextField();
        txtVagas = new javax.swing.JTextField();
        txtValor = new javax.swing.JTextField();
        CheckBoxStatus = new javax.swing.JCheckBox();
        ButtonCadastrar = new javax.swing.JButton();
        ButtonVoltar = new javax.swing.JButton();
        cmbResponsavel = new javax.swing.JComboBox<>();
        LabelResponsavel = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        LabelNome.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelNome.setText("NOME:");

        LabelLocal.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelLocal.setText("LOCAL:");

        LabelData.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelData.setText("DATA: dd/mm/aaaa");

        LabelValor.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelValor.setText("VALOR:");

        LabelVagas.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelVagas.setText("VAGAS:");

        txtVagas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtVagasActionPerformed(evt);
            }
        });

        txtValor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtValorActionPerformed(evt);
            }
        });

        CheckBoxStatus.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        CheckBoxStatus.setText("ATIVO");
        CheckBoxStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckBoxStatusActionPerformed(evt);
            }
        });

        ButtonCadastrar.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        ButtonCadastrar.setMnemonic('C');
        ButtonCadastrar.setText("CADASTRAR");
        ButtonCadastrar.setToolTipText("ALT+C");
        ButtonCadastrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonCadastrarActionPerformed(evt);
            }
        });

        ButtonVoltar.setText("<VOLTAR");
        ButtonVoltar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonVoltarActionPerformed(evt);
            }
        });

        LabelResponsavel.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        LabelResponsavel.setText("RESPONSAVEL:");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(LabelData)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(ButtonCadastrar)
                        .addGap(243, 243, 243))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(txtVagas, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(38, 38, 38)
                                .addComponent(txtValor, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(cmbResponsavel, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 56, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(LabelVagas)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(LabelResponsavel)
                                .addGap(74, 74, 74))))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelNome)
                    .addComponent(LabelLocal))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNome)
                    .addComponent(txtLocal, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(LabelValor)
                        .addGap(243, 243, 243))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(147, 147, 147)
                        .addComponent(CheckBoxStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(ButtonVoltar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(txtData, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelNome)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CheckBoxStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(LabelLocal))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(txtLocal)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelVagas)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LabelData)
                        .addComponent(LabelValor)
                        .addComponent(LabelResponsavel)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtData, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtVagas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtValor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbResponsavel))
                .addGap(35, 35, 35)
                .addComponent(ButtonCadastrar)
                .addGap(32, 32, 32)
                .addComponent(ButtonVoltar)
                .addGap(19, 19, 19))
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

    private void ButtonCadastrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonCadastrarActionPerformed
       
      excursao.responsavel respSelecionado = (excursao.responsavel) cmbResponsavel.getSelectedItem();
      
      if(respSelecionado == null){
          javax.swing.JOptionPane.showMessageDialog(this, "Selecione um responsavel");
          return;
      }
       String nome = txtNome.getText().trim();
        String Local = txtLocal.getText().trim();
        String textoValor = txtValor.getText().trim();
        String textoVagas = txtVagas.getText().trim();
        
        if(nome.isEmpty()){
            javax.swing.JOptionPane.showMessageDialog(this, "Preencha o nome da excursão");
            txtNome.requestFocus();
            return;
        }
        if(Local.isEmpty()){
           javax.swing.JOptionPane.showMessageDialog(this,"Preencha o local da excursão");
           txtLocal.requestFocus();
           return;
        }
        if(textoValor.isEmpty()){
             javax.swing.JOptionPane.showMessageDialog(this,"Preencha o valor da excursão");
             txtValor.requestFocus();
             return;
        }
        if(textoVagas.isEmpty()){
             javax.swing.JOptionPane.showMessageDialog(this,"Preencha a quantidade de vagas");
             txtVagas.requestFocus();
             return;
        }
        double Valor;
        try{
            Valor = Double.parseDouble(textoValor.replace(",","." ));
           if(Valor<0){
             javax.swing.JOptionPane.showMessageDialog(this,"O valor não pode ser negativo");
             txtValor.requestFocus();
             return;
           } 
        } catch(NumberFormatException e){
            javax.swing.JOptionPane.showMessageDialog(this,"Valor inválido! Digite apenas números.");
            txtValor.requestFocus();
            return;
        }
        int Vagas;
        try{
            Vagas = Integer.parseInt(textoVagas);
            if (Vagas <=0){
             javax.swing.JOptionPane.showMessageDialog(this,"A quantidade deve ser maior que zero");
             txtVagas.requestFocus();
             return;
            }
        }catch(NumberFormatException e){
           javax.swing.JOptionPane.showMessageDialog(this,"Vagas invalidas! Digite um número inteiro");  
            txtVagas.requestFocus();
             return;
        }
        try{
      
        
        String status = obterStatusExcursao();
        int idResponsavel = respSelecionado.getId();
      
        String textoData = txtData.getText().trim();
        java.time.format.DateTimeFormatter formato = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        java.time.LocalDate dataExcursao;
        try{
            dataExcursao = java.time.LocalDate.parse(textoData,formato);
            
        } catch (java.time.format.DateTimeParseException e){
            javax.swing.JOptionPane.showMessageDialog(this, "Data inválida! Digite no formato dd/mm/aaaa");
            txtData.requestFocus();
            return;
        }
        if(dataExcursao.isBefore(java.time.LocalDate.now())){
            javax.swing.JOptionPane.showMessageDialog(this,"A data da excursão não pode estar no passado");
            txtData.requestFocus();
            return;
        }
        java.sql.Date dataSql = java.sql.Date.valueOf(dataExcursao);
        dao.ExcursaoDao daoExcursao = new dao.ExcursaoDao();
       System.out.println("id responsavel"+ idResponsavel);
       System.out.println("id organizador"+ excursao.Excursao.orgLogado.getId());
       boolean salvou = daoExcursao.salvar(
               nome,
               Local,
               dataSql,
               Valor,
               Vagas,
               status,
               excursao.Excursao.orgLogado.getId(),
              idResponsavel
               
      );
       if(salvou){
         javax.swing.JOptionPane.showMessageDialog(this,"Excursão " + nome+ " cadastro com sucesso");
        txtNome.setText("");
        txtLocal.setText("");
        txtValor.setText("");
        txtVagas.setText("");
       } else{
          javax.swing.JOptionPane.showMessageDialog(this,"Não foi possível cadastrar a excursão"); 
       }
        
        
        } catch(NumberFormatException e){
        javax.swing.JOptionPane.showMessageDialog(this,"Preencha o valor com nuemros validos");    
        }
    }//GEN-LAST:event_ButtonCadastrarActionPerformed

    private void ButtonVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonVoltarActionPerformed
        
        TelaInicial tela = new TelaInicial();
        tela.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ButtonVoltarActionPerformed

    private void CheckBoxStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CheckBoxStatusActionPerformed
       
    }//GEN-LAST:event_CheckBoxStatusActionPerformed

    private void txtVagasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtVagasActionPerformed
        
    }//GEN-LAST:event_txtVagasActionPerformed

    private void txtValorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtValorActionPerformed
        
    }//GEN-LAST:event_txtValorActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Excursao().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonCadastrar;
    private javax.swing.JButton ButtonVoltar;
    private javax.swing.JCheckBox CheckBoxStatus;
    private javax.swing.JLabel LabelData;
    private javax.swing.JLabel LabelLocal;
    private javax.swing.JLabel LabelNome;
    private javax.swing.JLabel LabelResponsavel;
    private javax.swing.JLabel LabelVagas;
    private javax.swing.JLabel LabelValor;
    private javax.swing.JComboBox<excursao.responsavel> cmbResponsavel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtData;
    private javax.swing.JTextField txtLocal;
    private javax.swing.JTextField txtNome;
    private javax.swing.JTextField txtVagas;
    private javax.swing.JTextField txtValor;
    // End of variables declaration//GEN-END:variables
}

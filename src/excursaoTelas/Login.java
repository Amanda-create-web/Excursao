
package excursaoTelas;

import javax.swing.JOptionPane;


public class Login extends javax.swing.JFrame {

    
    public Login() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        LabelLogin = new javax.swing.JLabel();
        LabelSenha = new javax.swing.JLabel();
        txtLogin = new javax.swing.JTextField();
        ButtonEntrar = new javax.swing.JButton();
        txtSenha = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        LabelLogin.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelLogin.setText("LOGIN:");

        LabelSenha.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        LabelSenha.setText("SENHA:");

        ButtonEntrar.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        ButtonEntrar.setMnemonic('E');
        ButtonEntrar.setText("ENTRAR");
        ButtonEntrar.setToolTipText("CTRL + E");
        ButtonEntrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonEntrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LabelLogin, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(LabelSenha, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtLogin, javax.swing.GroupLayout.DEFAULT_SIZE, 110, Short.MAX_VALUE)
                    .addComponent(txtSenha))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(154, Short.MAX_VALUE)
                .addComponent(ButtonEntrar)
                .addGap(142, 142, 142))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LabelLogin))
                .addGap(47, 47, 47)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelSenha)
                    .addComponent(txtSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                .addComponent(ButtonEntrar)
                .addGap(43, 43, 43))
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

    private void ButtonEntrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonEntrarActionPerformed
        
        String usuario = txtLogin.getText();
        String senha = new String(txtSenha.getPassword());
        
        if(usuario.isEmpty() || senha.isEmpty()){
            JOptionPane.showMessageDialog(this,"Preencha usuario e senha.","Atenção",JOptionPane.WARNING_MESSAGE);
            return;
           
        } 
        dao.OrganizadorDao orgDao = new dao.OrganizadorDao();
        excursao.organizador orgLogado = orgDao.autenticar(usuario, senha);
        excursao.Excursao.orgLogado = orgLogado;
        if(orgLogado!=null){
            JOptionPane.showMessageDialog(this,"Nome: " + orgLogado.getNome() + "\n Você é Organizador","Identificação confirmada" ,JOptionPane.INFORMATION_MESSAGE);
            TelaInicial inicio = new TelaInicial(orgLogado);
            inicio.setVisible(true);
            this.dispose();
            return;
        }
        
       // dao.ResponsavelDao respDao= new dao.ResponsavelDao();
      //  excursao.responsavel respLogado = respDao.autenticar(usuario,senha);
      //  if(respLogado != null){
           //  JOptionPane.showMessageDialog(this,"Nome: " + respLogado.getNome()+"\n Você é Responsavel",
               //     " intentificaçao confirmada",JOptionPane.INFORMATION_MESSAGE);
          //   TelaInicial inicio = new TelaInicial(respLogado);
           // inicio.setVisible(true);
           // this.dispose();
         //   return;
      //  }
            
       JOptionPane.showMessageDialog(this,"Usuario ou senha incorretos.","erro",JOptionPane.ERROR_MESSAGE );
       txtLogin.setText("");
       txtSenha.setText("");
       
    }//GEN-LAST:event_ButtonEntrarActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Login().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonEntrar;
    private javax.swing.JLabel LabelLogin;
    private javax.swing.JLabel LabelSenha;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtLogin;
    private javax.swing.JPasswordField txtSenha;
    // End of variables declaration//GEN-END:variables
}

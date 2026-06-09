
package sistema;

import dados.Cliente;
import dados.ItemVenda;
import dados.Produto;
import dados.Venda;
import dao.ClienteDAO;
import dao.ProdutoDAO;
import dao.VendaDAO;
import javax.swing.JOptionPane;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

public class TelaVenda extends javax.swing.JInternalFrame {

    private VendaDAO vendaDAO = new VendaDAO();
    private Venda vendaAtual = null;
    private DefaultTableModel modeloCarrinho;
    
    public TelaVenda() {
        initComponents();
        
    modeloCarrinho = (DefaultTableModel) tabela.getModel();
    
    cmbCliente.removeAllItems();
    cmbProduto.removeAllItems();

for (Cliente c : ClienteDAO.buscarTodos()) cmbCliente.addItem(c);
for (Produto p : ProdutoDAO.buscarTodos()) cmbProduto.addItem(p);

    // carrega clientes no combo
    for (Cliente c : ClienteDAO.buscarTodos()) {
        cmbCliente.addItem(c);
    }

    // carrega produtos no combo
    for (Produto p : ProdutoDAO.buscarTodos()) {
        cmbProduto.addItem(p);
    }

    // spinner começa em 1, mínimo 1
    spnQuantidade.setModel(new SpinnerNumberModel(1, 1, 999, 1));

    // botões desabilitados até iniciar venda
    btnAdicionar.setEnabled(false);
    btnRemover.setEnabled(false);
    btnConfirmar.setEnabled(false);
    btnCancelar.setEnabled(false);

    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cmbCliente = new javax.swing.JComboBox<>();
        cmbProduto = new javax.swing.JComboBox<>();
        spnQuantidade = new javax.swing.JSpinner();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabela = new javax.swing.JTable();
        btnIniciar = new javax.swing.JButton();
        btnAdicionar = new javax.swing.JButton();
        btnRemover = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnConfirmar = new javax.swing.JButton();
        lblTotal = new javax.swing.JLabel();

        setClosable(true);

        cmbCliente.addActionListener(this::cmbClienteActionPerformed);

        cmbProduto.addActionListener(this::cmbProdutoActionPerformed);

        tabela.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Produto", "Categoria", "Qtd", "Unid. (R$)", "Subtotal (R$)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabela);

        btnIniciar.setText("Iniciar Venda");
        btnIniciar.addActionListener(this::btnIniciarActionPerformed);

        btnAdicionar.setText("+ Adicionar");
        btnAdicionar.addActionListener(this::btnAdicionarActionPerformed);

        btnRemover.setText("- Remover");
        btnRemover.addActionListener(this::btnRemoverActionPerformed);

        btnCancelar.setText("x Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        btnConfirmar.setText("Confirmar Venda");
        btnConfirmar.addActionListener(this::btnConfirmarActionPerformed);

        lblTotal.setFont(new java.awt.Font("Liberation Sans", 0, 24)); // NOI18N
        lblTotal.setText("Total:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(cmbProduto, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(spnQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnAdicionar)
                        .addGap(18, 18, 18)
                        .addComponent(btnRemover))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(cmbCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(btnIniciar)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnIniciar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdicionar)
                    .addComponent(btnRemover))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
                    .addComponent(btnConfirmar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(92, 92, 92))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbClienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbClienteActionPerformed

    private void btnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarActionPerformed
        iniciarVenda();
    }//GEN-LAST:event_btnIniciarActionPerformed

    private void btnAdicionarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarActionPerformed
       adicionarItem();
    }//GEN-LAST:event_btnAdicionarActionPerformed

    private void btnRemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverActionPerformed
        removerItem();
    }//GEN-LAST:event_btnRemoverActionPerformed

    private void btnConfirmarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConfirmarActionPerformed
        confirmarVenda();
    }//GEN-LAST:event_btnConfirmarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        cancelarVenda();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void cmbProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbProdutoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbProdutoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdicionar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JButton btnIniciar;
    private javax.swing.JButton btnRemover;
    private javax.swing.JComboBox<Cliente> cmbCliente;
    private javax.swing.JComboBox<Produto> cmbProduto;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JSpinner spnQuantidade;
    private javax.swing.JTable tabela;
    // End of variables declaration//GEN-END:variables

    private void iniciarVenda() {
        Cliente cliente = (Cliente) cmbCliente.getSelectedItem();
        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "Selecione um cliente.");
            return;
        }
        vendaAtual = new Venda(cliente);
        modeloCarrinho.setRowCount(0);
        atualizarTotal();
        btnAdicionar.setEnabled(true);
        btnRemover.setEnabled(true);
        btnConfirmar.setEnabled(true);
        btnCancelar.setEnabled(true);
        JOptionPane.showMessageDialog(this, "Venda iniciada para: " + cliente.getNome());
    }

    private void adicionarItem() {
        if (vendaAtual == null) return;
        Produto produto = (Produto) cmbProduto.getSelectedItem();
        if (produto == null) return;
        int quantidade = (int) spnQuantidade.getValue();
        if (quantidade > produto.getQtdEstoque()) {
            JOptionPane.showMessageDialog(this,
                "Estoque insuficiente. Disponível: " + produto.getQtdEstoque());
            return;
        }
        vendaAtual.adicionarItem(new ItemVenda(produto, quantidade));
        atualizarCarrinho();
    }

    private void removerItem() {
        if (vendaAtual == null) return;
        int linha = tabela.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um item no carrinho.");
            return;
        }
        vendaAtual.removerItem(vendaAtual.getItens().get(linha));
        atualizarCarrinho();
    }

    private void confirmarVenda() {
        if (vendaAtual == null || vendaAtual.estaVazia()) {
            JOptionPane.showMessageDialog(this, "Adicione pelo menos um item.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
            "Confirmar venda de R$ " + String.format("%.2f", vendaAtual.calcularTotal()) +
            " para " + vendaAtual.getCliente().getNome() + "?",
            "Confirmar Venda", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean ok = vendaDAO.confirmarVenda(vendaAtual);
            if (ok) {
                JOptionPane.showMessageDialog(this,
                    "Venda #" + vendaAtual.getId() + " registrada com sucesso!");
                resetarTela();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Erro ao registrar a venda. Verifique o estoque.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cancelarVenda() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Cancelar a venda atual? O carrinho será limpo.",
            "Cancelar Venda", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) resetarTela();
    }

    private void atualizarCarrinho() {
        modeloCarrinho.setRowCount(0);
        for (ItemVenda item : vendaAtual.getItens()) {
            modeloCarrinho.addRow(new Object[]{
                item.getProduto().getNome(),
                item.getProduto().getCategoria(),
                item.getQuantidade(),
                String.format("%.2f", item.getPrecoUnitario()),
                String.format("%.2f", item.getSubtotal())
            });
        }
        atualizarTotal();
    }

    private void atualizarTotal() {
        double total = (vendaAtual != null) ? vendaAtual.calcularTotal() : 0;
        lblTotal.setText("Total: R$ " + String.format("%.2f", total));
    }

    private void resetarTela() {
        vendaAtual = null;
        modeloCarrinho.setRowCount(0);
        atualizarTotal();
        btnAdicionar.setEnabled(false);
        btnRemover.setEnabled(false);
        btnConfirmar.setEnabled(false);
        btnCancelar.setEnabled(false);
        // recarrega produtos com estoque atualizado
        cmbProduto.removeAllItems();
        for (Produto p : ProdutoDAO.buscarTodos()) cmbProduto.addItem(p);
    }
    }

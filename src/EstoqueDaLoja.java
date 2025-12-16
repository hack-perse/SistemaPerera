import javax.swing.*;

public class EstoqueDaLoja {



    void registrarProduto(){
        String nomeProduto;
        int quantidade;
        Float preco;
        String descricao;

        nomeProduto = JOptionPane.showInputDialog("Digite o nome do Produto: ");
        quantidade = Integer.parseInt(JOptionPane.showInputDialog("Digite quantos quer adicionar: "));
        preco = Float.parseFloat(JOptionPane.showInputDialog("Digite o preço do Produto: "));
        descricao = JOptionPane.showInputDialog("Digite a descrição do produto: ");
    }

    void listarProdutos(){

    }
}
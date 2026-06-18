// Importar os componentes especificos do pacote Swing
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.FlowLayout;

// Aplicamos Herança: Nossa classe é uma Janela (JFrame)
public class TelaBoasVindas extends JFrame {

    // Construtor: Nascimento da tela
    public TelaBoasVindas() {
        // 1. Configurações da Janela
        setTitle("Senac RS - Boas - Vindas"); //Define o Titulo da Barra
        setSize(400,200); //Define a largura e altura em px

        // Determinar que o programa encerra a memória ao fechar a janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Centralizar a Janela no meio do monitor
        setLocationRelativeTo(null);

        // 2. Definir a organização (gerenciar o layout)
        // O Flowlayout posiciona os elementos um ao lado do outro em linha
        setLayout(new FlowLayout());

        // 3. Instanciar e adicionar componentes 
        JLabel lblMensagem = new JLabel("Bem Vindo a Interface");
        JButton bntAcao = new JButton("Iniciar Curso");

        // Adicionar os componentes criados dentro da janela
        add(lblMensagem);
        add(bntAcao);

        // 4. Tratando o Evento de Clique
        // Usar uma expressão lambda para associar uma ação ao botão
        bntAcao.addActionListener(e -> {
            // Exibir uma caixa de dialogo flutuante de informação
            JOptionPane.showMessageDialog(this, "Você fez o primeiro desenvolvimento!");

        });
    }  
    
    // O metodo MAIN agora serve unicamente para instanciar e exibir nossa interface
    public static void main(String[] args) {
        // Instancia o objeto da nossa janela
        TelaBoasVindas tela = new TelaBoasVindas();
        // Torna a Janela visivel para o usuario
        tela.setVisible(true);

    }
}

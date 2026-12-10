import java.time.LocalDate;

import javax.swing.JOptionPane;

public class ObrigatoriedadeEleitoralGrafica {
    public static void main(String[] args) {
        
    	LocalDate dataAtual = LocalDate.now();
    	int atual = dataAtual.getYear();
    	
    	String strNascimento = JOptionPane.showInputDialog("Informe seu ano de nascimento: ");
    	int nascimento = Integer.parseInt(strNascimento);
    	
    	int idade = atual - nascimento;
    	
    	if(idade < 0) {
    		JOptionPane.showMessageDialog(null, "Opção Inválida!\nNascimento no futuro");
    	} else if(idade < 16) {
    		String resposta = "Idade: " + idade + " anos. Não pode votar";
    		JOptionPane.showMessageDialog(null, resposta);
    	} else if(idade >= 16 && idade <= 17 || idade >= 70) {
    		String resposta = "Idade: " + idade + " anos. Voto facultativo";
    		JOptionPane.showMessageDialog(null, resposta);
    	} else if(idade >= 18 && idade < 70){
    		String resposta = "Idade: " + idade + " anos. Voto obrigatório";
    		JOptionPane.showMessageDialog(null, resposta);
    	}
      
    }
}
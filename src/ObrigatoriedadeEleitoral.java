import java.time.LocalDate;
import java.util.Scanner;

public class ObrigatoriedadeEleitoral {
    public static void main(String[] args) {
        
    	LocalDate dataAtual = LocalDate.now();
    	int atual = dataAtual.getYear();
    	
    	Scanner sc = new Scanner(System.in);
    	
    	System.out.println("Informe o seu ano de nascimento: ");
    	int nasc = sc.nextInt();
    	
    	int idade = atual - nasc;
    	
    	if(idade < 0) {
    		System.out.println("Opcao Invalida! Ano de nascimento no futuro");
    	} else if(idade < 16) {
    		System.out.println("Idade: "+ idade + " anos. Nao pode votar");
    	} else if(idade >= 16 && idade <= 17 || idade >= 70) {
    		System.out.println("Idade: "+ idade + " anos. Voto facultativo");
    	} else if(idade >= 18 && idade < 70){
    		System.out.println("Idade: "+ idade +" anos. Voto obrigatorio");
    	}
        sc.close();
    }
    
}
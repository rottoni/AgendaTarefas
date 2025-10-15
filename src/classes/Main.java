package classes;
public class Main {

	public static void main(String[] args) {
		
		
	Lista LT = new Lista();
	
	Utilidades.limparConsole();
	Utilidades.mensagemInicial();
	Scan.TEXT();
	Utilidades.mensagemMenu();
	
	int select;
	boolean confirmar;
	
	//Looping dO PROGRAMA DE LISTA
	do{
		confirmar = false;
		
		Utilidades.corTexto('y');
		System.out.print("\tInsira operação desejada:");
		select = Scan.INT();
		Utilidades.corTexto('w');
		
		//Escolha de opções
		switch (select){
	      
		    //inserir tarefa
			case 1:
				System.out.println("\n\tVocê escolheu INSERIR TAREFA");
				confirmar = Utilidades.confirmarOP();
				if (confirmar != false) Lista.inserir(LT);
				break;
	        
	        //excluir tarefa
			case 2:
				System.out.println("\n\tVocê escolheu FINALIZAR E EXCLUIR TAREFA");
				confirmar = Utilidades.confirmarOP();
				if (confirmar != false) Lista.excluir(LT);
				break;
	        
	        //consultar lista por inserção
			case 3:
				System.out.println("\n\tVocê escolheu CONSULTAR LISTA");
				confirmar = Utilidades.confirmarOP();
				if (confirmar != false) Lista.consultar(LT);
				break;
				
				
	        //Mensagem de finalização
			case 0:
				Utilidades.corTexto('r');
				System.out.println("\n\tFinalizando programa...\n\n");
	        	Utilidades.divisoria();
	        	Utilidades.corTexto('w');
	        	return;
	        
			default:
				Utilidades.corTexto('r');
				System.out.print(" \n\tOpção inválida! Tente novamente...\n\n");
				Utilidades.divisoria();
	    }
		
	  } while (select != 0);
	
	}
}
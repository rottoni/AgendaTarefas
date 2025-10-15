package classes;
import java.io.IOException;

public class Utilidades {

	//ESSA É A CLASSE PARA FUNCIONALIDADES GERAIS
	
	
	//Método para limpar o console no CMD
		public static void limparConsole() {
		    try {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			} catch (InterruptedException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	
	//Método para mudar a cor do texto
	static void corTexto(char caracterParaCor){
		
		int r, g , b;
		
		switch (caracterParaCor){

		case 'w': r = 255; g = 255; b = 255; 	break; //branco
		case 'r': r = 255; g = 50;  b = 50; 	break; //vermelho
		case 'y': r = 255; g = 240; b = 150;  	break; //amarelo
		case 'g': r = 100; g = 255; b = 100;  	break; //verde
		case 'l': r = 160; g = 255; b = 160;	break; //lima
		case 'c': r = 100; g = 180; b = 255;  	break; //ciano
		case 'b': r = 80;  g = 120; b = 255;  	break; //azul
		case 'm': r = 200; g = 0;   b = 255;  	break; //magenta
		default:  r = 120; g = 120; b = 120;	//cor para erro
		    
		}
		 
		System.out.print("\033[38;2;" + r + ";" + g + ";" + b + "m");
	}
	
	
	//Método para criar divisórias
	static void divisoria(){
		corTexto('m');
		System.out.println
		(" #------------------------------------------------------#\n\n");
	}
	
	//Método para gerar a mensagem inicial ao usuário
	
	static void mensagemInicial(){
		
		System.out.println("\n");
		divisoria();
		System.out.print("            L I S T A   D E   T A R E F A S\n\n");
		corTexto('w'); 
		System.out.print("\tPrograma por: Rafael Ramos Ottoni de Castro\n");
		System.out.print("\t  Aperte 'ENTER' para iniciar o programa!\n\n\n");
		divisoria();
	
	}
	
	//MÉTODO PARA MENSAGEM DE MENU
	static void mensagemMenu() {
		  
		System.out.print("                M E N U   D E   O P Ç Õ E S\n");
		Utilidades.corTexto('w'); 
		System.out.println("               Digite o número correspondente \n\t\t   à operação desejada!\n\n");
		
		//Opção 1
			Utilidades.corTexto('b');
			System.out.print(" \t1.");
			Utilidades.corTexto('c');
			System.out.print(" Inserir nova tarefa\n\n");
		
		//Opção 2
			Utilidades.corTexto('b');
			System.out.print(" \t2.");
			Utilidades.corTexto('c');
			System.out.print(" Finalizar e excluir tarefa\n\n");
		
		//Opção 3
			Utilidades.corTexto('b');
			System.out.print(" \t3.");
			Utilidades.corTexto('c');
			System.out.print(" Ver lista das tarefas pendentes\n\n");
			
			
		//Opção 0
			Utilidades.corTexto('r');
			System.out.print(" \t0. Fechar o programa\n\n\n");
			Utilidades.divisoria();

	}
	
	//MÉTODO PARA CONFIRMAR A OPERAÇÃO
		static boolean confirmarOP() {
			System.out.print("\tDigite apenas 'Y' ou 'y' para confirmar operação\n\tou qualquer outra coisa para cancelar\n");
			String confirmar = Scan.TEXT();
			
			if (confirmar.equalsIgnoreCase("y")) {
				System.out.print("\n\n");
				return true;
			}
			else {
				Utilidades.corTexto('r');
				System.out.println("\t\tCancelando operação...\n\n");
				Utilidades.divisoria();
				return false;
			}
			
		}
}

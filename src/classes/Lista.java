package classes;

public class Lista {


	//PONTEIROS DA LISTA
	public Tarefa inicio;
	public Tarefa fim;
	static int ID = 0;
		
	
static void inserir(Lista LT) {
		
	Tarefa novoNode = new Tarefa(0, "", "", null);
	
	//Caso o nó seja o primeiro da fila
	if (LT.inicio == null) {
		LT.inicio = novoNode;
		LT.fim = novoNode;
	}
	
	//Senão for o primeiro
	else {
		LT.fim.prox= novoNode;
		LT.fim = novoNode;
	}  
	
	//Inserindo os elementos do novo node
	
	//NOME
	Utilidades.corTexto('c');
	System.out.print("\n\tInsira o nome da sua tarefa:");
	novoNode.nome = Scan.TEXT();
				
	//DESCRICAO
	Utilidades.corTexto('c');
	System.out.print("\n\tInsira descrição da sua tarefa:");
	novoNode.descricao = Scan.TEXT();
	
			
	//Gerando novo ID e confirmando inexistencia do próximo elemento
	ID += 1;
	novoNode.id = ID;
	novoNode.prox = null;
	
	//Confirmação de cadastro de categoria
	
	Utilidades.corTexto('g');
	System.out.println("\n\tTarefa registrada com sucesso!");
	System.out.println("\tID da nova tarefa: " + novoNode.id + "\n\n");
	Utilidades.divisoria();
	
}


public static void excluir(Lista LT) {
	
	// CASO LISTA ESTEJA VAZIA
		if (LT.inicio == null) {
			Utilidades.corTexto('r');
			System.out.println("\tFila está vazia, não há tarefas pendentes\n\n");
			Utilidades.divisoria();
			return;
		}

	//CONTINUANDO PROCEDIMENTO
				
		Utilidades.corTexto('c');
		System.out.print("\n\tInsira ID da tarefa que será removida:\n ");
				
		int idSeraRemovido = Scan.INT();
		Utilidades.corTexto('w');

		//Ponteiro para um nó e outro pro nó anterior
		Tarefa ptr = LT.inicio;
		Tarefa ptrAnt = null;

		//Confirmação se id existe, se há produtos associados ao id e quantos estão associados
		boolean idExiste = false;

			// PERCORRE A LISTA PARA ENCONTRAR O CATEGORIA A SER REMOVIDO
			while (ptr != null) {

				if (ptr.id == idSeraRemovido) {
				    idExiste = true;
				    	
				// REMOÇÃO DO CATEGORIA

				    //se primeiro nó
				    if (ptrAnt == null) {
				    	LT.inicio = ptr.prox;
				    	
				    	//se único nó
				    	if (LT.fim == ptr) {
				    		LT.fim = null;
				    	}
				    }
				   
				    //qualquer outro nó
				    else {
				    	ptrAnt.prox = ptr.prox;

				    	// se último nó
				    	if (LT.fim == ptr) {
				    		LT.fim = ptrAnt;
					    }
					}
				    	
				    Utilidades.corTexto('g');
				    System.out.println("\n\tTarefa removida com sucesso!\n\n");
				    Utilidades.divisoria();
				    Utilidades.corTexto('w');
				    
				    
				    //AJUSTANDO OS IDs
				    Tarefa ptr2 = LT.inicio;
				    int novoID = 1;

				    while (ptr2 != null) {
				        ptr2.id = novoID;
				        novoID++;
				        ptr2 = ptr2.prox;
				    }
				    
				    ID = LT.fim.id;
				    break;
				
				}

			ptrAnt = ptr;
			ptr = ptr.prox;
			}

	    // SE O CATEGORIA NÃO EXISTE
		if (idExiste != true) {
			Utilidades.corTexto('r');
			System.out.println("\n\tID de tarefa informada não existe!\n\tTente novamente...\n");
			Utilidades.divisoria();
			return;
		}
	}


public static void consultar(Lista LT) {
		
	//CASO LISTA ESTEJA VAZIA
	if (LT.inicio == null) {
		Utilidades.corTexto('r');
	    System.out.print("\n\tA lista está vazia, não há tarefas pendentes!\n\n");
	    Utilidades.divisoria();
	    return;
	}
	    
	//CONSULTAR A LISTA
	
	Utilidades.corTexto('w');
	System.out.println("\n\tLista de tarefas pendentes:\n");
	Utilidades.corTexto('b');
	Tarefa ptr = LT.inicio;
	    	
	while (ptr != null) {
	    	
		Utilidades.corTexto('b');
    	System.out.print("\t\tID da tarefa: " + ptr.id);
    	Utilidades.corTexto('c');
    	System.out.print("\n\tNome da tarefa: " + ptr.nome);
    	System.out.print("\n\tDescricao da tarefa: " + ptr.descricao + "\n\n");
    		
	    ptr = ptr.prox;
	}
	    
	Utilidades.divisoria();
	return;
}
	
}

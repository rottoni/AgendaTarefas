package classes;

public class Tarefa {

	//NÓ DAS TAREFAS	
		int id;			// Essa será a chave primária dos NodeTipos
		String nome;
		String descricao; // Unidade ou por quilo
		Tarefa prox;
				  
	//Construtor
		public Tarefa(int id, String nome, String descricao,  Tarefa prox) {
			this.id = id;
			this.nome = nome;
			this.descricao = descricao;
			this.prox = prox;
		}
		
}

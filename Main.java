import java.sql.Connection;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		try(Connection conexao = ConexaoDB.conectar()) {
			ProdutoDAO produtoDAO = new ProdutoDAO(conexao);

			//Lista todos os produtos
			mostrarProdutos(produtoDAO);

			/*
			//criar produtos
			Produto produto1 = new Produto("Headphone", 14, 358.59, "Estoque da loja");
			Produto produto2 = new Produto("Laptop Gamer", 20, 5340.89, "Armazem");
			Produto produto3 = new Produto("Smartphone", 32, 2354.55, "Estoque da loja");

			//inserir no banco produtos
			produtoDAO.inserir(produto1);
			produtoDAO.inserir(produto2);
			produtoDAO.inserir(produto3);
			
			
			//listar produtos
			//mostrarProdutos(produtoDAO);

			//consultar por id
			Produto produtoDaConsultaPorId = produtoDAO.consultarPorId(1);
			if(produtoDaConsultaPorId != null){
				System.out.println("Produto: " + produtoDaConsultaPorId.getNome() + " Quantidade: " + produtoDaConsultaPorId.getQuantidade() + " Preço: " + produtoDaConsultaPorId.getPreco() + " Estoque: " + produtoDaConsultaPorId.getStatus());
			}else {
				System.out.println("Produto não encontrado");
			}


			//atualizar produto
			if(produtoDaConsultaPorId != null) {

				produtoDaConsultaPorId.setNome("Headphone Bluetooth");
				produtoDaConsultaPorId.setPreco(450.90);

				produtoDAO.atualizar(produtoDaConsultaPorId);
				System.out.println("Produto atualizado com sucesso");
				
			}

			mostrarProdutos(produtoDAO);

			*/

			produtoDAO.excluir(3);
			System.out.println("Produto excluido com sucesso");

			mostrarProdutos(produtoDAO);

			//mostrarProdutos(produtoDAO);
		}catch(Exception e) {
			System.err.println("Erro executar ações no banco de dados: " + e.getMessage());
		}
	}

	private static void mostrarProdutos(ProdutoDAO produtoDAO) {
		List<Produto> listaDeTodosOsProdutos = produtoDAO.listarTodos();

		if(listaDeTodosOsProdutos.isEmpty()){
			System.out.println("Lista de produtos está vazia");
		}else {
			listaDeTodosOsProdutos.forEach( e -> System.out.println(e.getId() + " " + e.getNome() + " Quantidade:" + e.getQuantidade() + " Estoque: " + e.getStatus()  + " preço: " + e.getPreco()));
		}
	}
}





/*

COMO ACONTECE:
-> INSERIR{
	Eu preciso criar Objetos do tipo Produto, que é o tipo que vai ser aceito no método, e passar esses produtos criados para o produtoDAO.inserir
}
-> CONSULTAR POR ID{
	Esse metodo retorna um Objeto do tipo Produto, então eu preciso instanciar criando uma variavel do tipo produto e agora a variavel do tipo produto que eu criei eu mostro no terminal
}
-> Atualizar{
	Eu preciso pegar um produto existente com o consultar porID: (Produto produtoDaConsultaPorId = produtoDAO.consultarPorId(1);) pq ai eu vou ter um produto com as informações
	do outro produto, eu uso os metodos do Produto tipo o setNome() ou setPreco, passando as novas informações que vao ser atualizadas, depois disso eu chamo o metodo de atualizar
	e passo esse produto que eu mudei as informações como instancia
}
-> EXCLUIR {
	so passa o id de qual item tu quer excluir
}
*/
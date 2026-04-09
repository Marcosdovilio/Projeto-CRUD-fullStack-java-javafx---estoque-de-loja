import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
	private final Connection CONEXAO_DB;

	public ProdutoDAO(Connection conexao) {
		this.CONEXAO_DB = conexao;
	}

	public void inserir(Produto produto) {
		//sql pra insirir um novo produto na tabela produtos
		String sql = "INSERT INTO produtos (nome_produto, quantidade, preco, status) VALUES (?, ?, ?, ?)";
		//criar um statment pra mexer no banco, passando a conexao e um statment ja pronto "sql"
		try(PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)) {
			//colocando os valores do produto (VALUES)
			stmt.setString(1, produto.getNome());
			stmt.setInt(2, produto.getQuantidade());
			stmt.setDouble(3, produto.getPreco());
			stmt.setString(4, produto.getStatus());
			//executar inserção ao banco
			stmt.executeUpdate();

		} catch(SQLException e) {
			System.err.println("Erro ao inserir produto ao Banco de Dados: " + e.getMessage());
		}
	}

	//Metodo para excluir TODOS os item do banco
	public void excluirTodos() {
		//sql pra excluir todos os produtos de dentro de produtos
		String sql = "DELETE FROM produtos";

		try(PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)){

			stmt.executeUpdate();

		}catch (SQLException e) {
			System.err.println("Erro ao ecluir todos os produtos: " + e.getMessage());
		}
	}

	//Metodo para retornar um produto
	public Produto consultarPorId(int id) {
		//sql para trazer um item do id que veio na requisicao "consultarPorId(int id" <-- aqui
		String sql = "SELECT * FROM produtos WHERE id_produto = ?";
		try(PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)){

			//passando o id pelo id que veio na requisicao do metodo
			stmt.setInt(1, id);

			//criando um resultSet
			try(ResultSet rs = stmt.executeQuery()){

				//se rs achou a lgo
				if(rs.next()) {
					//criar um novo produto
					Produto produto = new Produto();

					//passar as informações do produto do banco de dados para esse novo produto criado na linha de cima
					produto.setId(rs.getInt("id_produto"));
					produto.setNome(rs.getString("nome_produto"));
					produto.setQuantidade(rs.getInt("quantidade"));
					produto.setPreco(rs.getDouble("preco"));
					produto.setStatus(rs.getString("status"));
					return produto;
				}
			}
		}catch(SQLException e) {
			System.err.println("Erro ao buscar produto do Banco de Dados: " + e.getMessage());
		}
		return null;
	}

	//Metodo para atualizar as informações de um produto
	public void atualizar(Produto produto) {
		//sql pra atualizar os dados de um produto
		String sql = "UPDATE produtos SET nome_produto = ?, quantidade = ?, preco = ?, status = ? WHERE id_produto = ?";
		try(PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)){
			stmt.setString(1, produto.getNome());
			stmt.setInt(2, produto.getQuantidade());
			stmt.setDouble(3, produto.getPreco());
			stmt.setString(4, produto.getStatus());
			stmt.setInt(5, produto.getId());
			stmt.executeUpdate();
		}catch(SQLException e) {
			System.err.println("Erro ao atualizar produto: " + e.getMessage());
		}
	}

	//Metodo para excluir um produto
	public void excluir(int id) {
		//sql para excluir um produto pelo id
		String sql = "DELETE FROM produtos WHERE id_produto = ?";
		try(PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql)) {
			stmt.setInt(1, id);
			stmt.executeUpdate();
		}catch(SQLException e) {
			System.err.println("Erro ao excluir produto do banco de dados: " + e.getMessage());
		}
	}

	//Metodo pra trazer todos os produtos do banco e colocar em uma List
	public List<Produto> listarTodos() {
		//criar lista
		List<Produto> produtos = new ArrayList<>();

		//Criar sql pra listar todos os produtos do db
		String sql = "SELECT * FROM produtos";

		try(PreparedStatement stmt = CONEXAO_DB.prepareStatement(sql);
			ResultSet rs = stmt.executeQuery()) {

			//Enquanto há produtos, executa
			while(rs.next()) {
				//criando um produto para armazenar os produtos que vieram do banco 
				Produto produto = new Produto();

				//passar o valor do produto atual para um objeto do tipo produto
				produto.setId(rs.getInt("id_produto"));
				produto.setNome(rs.getString("nome_produto"));
				produto.setQuantidade(rs.getInt("quantidade"));
				produto.setPreco(rs.getDouble("preco"));
				produto.setStatus(rs.getString("status"));

				//adicionar produto a lista
				produtos.add(produto);				
			}
		}catch(SQLException e) {
			System.err.println("Erro ao listar produtos: " + e.getMessage());
		}
		return produtos;
	}
	
}

























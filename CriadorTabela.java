import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CriadorTabela {
	public static void main(String[] args) {
		    //pega a conexao com o banco da outra classe
		try(Connection conexao = ConexaoDB.conectar();
			Statement stmt = conexao.createStatement()) { //Statement eh o comando usado para fazer açoes no db

			//criar um comando sql para criar uma tabela
			String comandoSql = "CREATE TABLE produtos (" + "id_produto INTEGER PRIMARY KEY," + "nome_produto TEXT NOT NULL," + "quantidade INTEGER," + "preco REAL," + "status TEXT" + ");";
			//                   CREATE TABLE produtos (id_produto INTEGER PRIMARY KEY,nome_produto TEXT NOT NULL,quantidade INTEGER,preco REAL,status TEXT);

			System.out.println(comandoSql);

			stmt.execute(comandoSql);

			System.out.println("Tabela 'Produtos' criado com sucesso!");
		}catch (SQLException e) {
			System.err.println("Erro ao criar tabela: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
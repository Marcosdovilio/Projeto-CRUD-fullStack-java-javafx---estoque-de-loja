import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoDB {

	//url jdbc
	private static final String URL_JDBC_PADRAO = "jdbc:sqlite:meu_banco_de_dados.db";

	//metodo conectar padrao
	public static Connection conectar() {
		try{
		return DriverManager.getConnection(URL_JDBC_PADRAO);
		} catch(SQLException e) {
			System.err.println("Erro ao conectar com Banco de Dados: " + e.getMessage());
			return null;
		}
	}

	//metodo conectar com url, usuario e senha
	public static Connection conectarGenerico(String url, String usuario, String senha) {
		try{
			return DriverManager.getConnection(url, usuario, senha);
		} catch (SQLException e) {
			System.err.println("Erro ao conectar ao Banco de Dados: " + e.getMessage());
			return null;
		}	
	}
}
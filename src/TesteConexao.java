package SistemaGestaoEscolar;
import java.sql.SQLException;
import java.sql.Connection;

public class TesteConexao {

    static void main(String[] args) {

        try (Connection conexao = Conexao.conectar()){

            System.out.println("Conexão com MySQL realizada com sucesso!");
            System.out.println("Banco conectado: gestao_escolar");

        } catch (SQLException e) {

            System.out.println("Erro ao conectar com o MySQL.");
            System.out.println("Detalhes: " + e.getMessage());
        }
    }
}

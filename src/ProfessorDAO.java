
package SistemaGestaoEscolar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

    public void salvar(Professor professor) throws SQLException {

        String sql = """
                INSERT INTO professores
                (nome, email, telefone, formacao, ativo)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando =
                     conexao.prepareStatement(sql)) {

            comando.setString(1, professor.getNome());
            comando.setString(2, professor.getEmail());
            comando.setString(3, professor.getTelefone());
            comando.setString(4, professor.getFormacao());
            comando.setBoolean(5, professor.isAtivo());

            comando.executeUpdate();
        }
    }

    public List<Professor> listarTodos() throws SQLException {

        List<Professor> professores = new ArrayList<>();

        String sql = """
                SELECT id, nome, email, telefone, formacao, ativo
                FROM professores
                ORDER BY nome
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando =
                     conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                Professor professor = new Professor(
                        resultado.getString("nome"),
                        resultado.getString("email"),
                        resultado.getString("telefone"),
                        resultado.getString("formacao")
                );

                professor.setId(resultado.getInt("id"));

                if (!resultado.getBoolean("ativo")) {
                    professor.desativar();
                }

                professores.add(professor);
            }
        }

        return professores;
    }

    public Professor consultarPorEmail(String email)
            throws SQLException {

        String sql = """
                SELECT id, nome, email, telefone, formacao, ativo
                FROM professores
                WHERE email = ?
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando =
                     conexao.prepareStatement(sql)) {

            comando.setString(1, email.trim());

            try (ResultSet resultado = comando.executeQuery()) {

                if (resultado.next()) {

                    Professor professor = new Professor(
                            resultado.getString("nome"),
                            resultado.getString("email"),
                            resultado.getString("telefone"),
                            resultado.getString("formacao")
                    );

                    professor.setId(resultado.getInt("id"));

                    if (!resultado.getBoolean("ativo")) {
                        professor.desativar();
                    }

                    return professor;
                }
            }
        }

        return null;
    }


    public boolean atualizar(Professor professor) throws SQLException {

        String sql = """
            UPDATE professores
            SET nome = ?, email = ?, telefone = ?,
                formacao = ?, ativo = ?
            WHERE id = ?
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, professor.getNome());
            comando.setString(2, professor.getEmail());
            comando.setString(3, professor.getTelefone());
            comando.setString(4, professor.getFormacao());
            comando.setBoolean(5, professor.isAtivo());
            comando.setInt(6, professor.getId());

            return comando.executeUpdate() > 0;
        }
    }

    public boolean alterarStatus(int id, boolean ativo)
            throws SQLException {

        String sql = """
            UPDATE professores
            SET ativo = ?
            WHERE id = ?
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setBoolean(1, ativo);
            comando.setInt(2, id);

            return comando.executeUpdate() > 0;
        }
    }

}

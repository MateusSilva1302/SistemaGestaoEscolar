package SistemaGestaoEscolar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

public class DisciplinaDAO {

    public void salvar(Disciplina disciplina) throws SQLException {

        String sql = """
                INSERT INTO disciplinas
                (codigo, nome, descricao, carga_horaria, ativa)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando =
                     conexao.prepareStatement(sql)) {

                 comando.setString(1, disciplina.getCodigo());
                 comando.setString(2, disciplina.getNome());
                 comando.setString(3, disciplina.getDescricao());
                 comando.setInt(4, disciplina.getCargaHoraria());
                 comando.setBoolean(5, disciplina.isAtiva());

                 comando.executeUpdate();
        }
    }

    public List<Disciplina> listarTodos() throws SQLException {

        List<Disciplina> disciplinas = new ArrayList<>();

        String sql = """
                SELECT id, codigo, nome, descricao,
                        carga_horaria, ativa
                FROM disciplinas
                ORDER BY nome        
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando =
                     conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()){

            while (resultado.next()) {

                Disciplina disciplina = new Disciplina(
                        resultado.getString("codigo"),
                        resultado.getString("nome"),
                        resultado.getString("descricao"),
                        resultado.getInt("carga_horaria")
                );

                disciplina.setId(resultado.getInt("id"));


                if (!resultado.getBoolean("ativa")) {
                    disciplina.desativar();
                }

                disciplinas.add(disciplina);
            }
        }

        return disciplinas;
    }

    public Disciplina consultarPorCodigo(String codigo)
        throws SQLException {

        String sql = """
                SELECT id, codigo, nome, descricao,
                        carga_horaria, ativa
                FROM disciplinas
                WHERE codigo = ?        
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando =
                     conexao.prepareStatement(sql)){

            comando.setString(1, codigo.trim());

            try (ResultSet resultado = comando.executeQuery()){

                if (resultado.next()) {

                 Disciplina disciplina = new Disciplina(
                         resultado.getString("codigo"),
                         resultado.getString("nome"),
                         resultado.getString("descricao"),
                         resultado.getInt("carga_horaria")
                 );

                 disciplina.setid(resultado.getInt("id"));

                 if (!resultado.getBoolean("ativa")) {
                     disciplina.desativar();
                 }

                 return disciplina;

                }
            }
        }

        return null;

    }
}

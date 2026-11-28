package SistemaGestaoEscolar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TurmaDisciplinaDAO {

    public void salvar(TurmaDisciplina turmaDisciplina)
        throws SQLException {

        String sql = "INSERT INTO turma_disciplinas " +
                "(turma_id, disciplina_id, professor_id, ativa) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, turmaDisciplina.getTurmaId());
            stmt.setInt(2, turmaDisciplina.getDisciplinaId());
            stmt.setInt(3, turmaDisciplina.getProfessorId());
            stmt.setBoolean(4, turmaDisciplina.isAtiva());

            stmt.executeUpdate();
        }
    }

    public List <TurmaDisciplina> listarTodos() throws SQLException {

        List <TurmaDisciplina> relacionamentos = new ArrayList<>();

        String sql = "SELECT * FROM turma_disciplinas";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet resultado = stmt.executeQuery()) {

            while (resultado.next()) {

                TurmaDisciplina relacionamento = new TurmaDisciplina(
                        resultado.getInt("turma_id"),
                        resultado.getInt("disciplina_id"),
                        resultado.getInt("professor_id")
                );

                relacionamento.setId(resultado.getInt("id"));

                if (!resultado.getBoolean("ativa")) {
                    relacionamento.desativar();
                }

                relacionamentos.add(relacionamento);
            }
        }

        return relacionamentos;
    }

    public boolean atualizarProfessor(int id, int professorId)
        throws SQLException {

        String sql = """
                UPDATE turma_disciplinas
                SET professor_id = ?
                WHERE id = ?;
                """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, professorId);
            stmt.setInt(2, id);

            int linhasAlteradas = stmt.executeUpdate();

            return linhasAlteradas > 0;
        }

    }

}

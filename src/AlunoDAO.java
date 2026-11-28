package SistemaGestaoEscolar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class AlunoDAO {

    public void salvar(Aluno aluno) throws SQLException {

        String sql = """
                INSERT INTO alunos
                (matricula, nome, idade, nota1, nota2, nota3)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try(Connection conexao = Conexao.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)){

            comando.setString(1, aluno.getMatricula());
            comando.setString(2, aluno.getNome());
            comando.setInt(3, aluno.getIdade());
            comando.setDouble(4, aluno.getNota1());
            comando.setDouble(5, aluno.getNota2());
            comando.setDouble(6, aluno.getNota3());

            comando.executeUpdate();
        }
    }

    public List<Aluno> listarTodos() throws SQLException {

        List<Aluno> alunos = new ArrayList<>();

        String sql = """
            SELECT matricula, nome, idade, nota1, nota2, nota3
            FROM alunos
            ORDER BY nome
            """;

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql);
             ResultSet resultado = comando.executeQuery()) {

            while (resultado.next()) {

                String matricula = resultado.getString("matricula");
                String nome = resultado.getString("nome");
                int idade = resultado.getInt("idade");

                double nota1 = resultado.getDouble("nota1");
                double nota2 = resultado.getDouble("nota2");
                double nota3 = resultado.getDouble("nota3");

                Aluno aluno = new Aluno(
                        nome,
                        idade,
                        matricula,
                        nota1,
                        nota2,
                        nota3
                );

                alunos.add(aluno);
            }
        }

        return alunos;
    }

    public boolean atualizar(Aluno aluno) throws SQLException {

        String sql = """
                UPDATE alunos
                SET nome = ?,
                    idade = ?,
                    nota1 = ?,
                    nota2 = ?,
                    nota3 = ?
                WHERE matricula = ?    
                """;

        try(Connection conexao = Conexao.conectar();
            PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, aluno.getNome());
            comando.setInt(2, aluno.getIdade());
            comando.setDouble(3, aluno.getNota1());
            comando.setDouble(4, aluno.getNota2());
            comando.setDouble(5, aluno.getNota3());
            comando.setString(6, aluno.getMatricula());

            int LinhasAfetadas = comando.executeUpdate();

            return LinhasAfetadas > 0;
        }
    }

    public boolean excluir(String matricula) throws SQLException {

        String sql = "DELETE FROM alunos WHERE matricula = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, matricula);

            int LinhasAfetadas = comando.executeUpdate();

            return LinhasAfetadas > 0;
        }
    }

}



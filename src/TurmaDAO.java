package SistemaGestaoEscolar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TurmaDAO {

   public void salvar(Turma turma) throws SQLException {

       String sql = "INSERT INTO turmas " +
               "(codigo, nome, ano_letivo, semestre, turno) " +
               "VALUES (?, ?, ?, ?, ?)";

       try (Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS)) {

           stmt.setString(1, turma.getCodigo());
           stmt.setString(2, turma.getNome());
           stmt.setInt(3, turma.getAnoLetivo());
           stmt.setInt(4, turma.getSemestre());
           stmt.setString(5, turma.getTurno());

           stmt.executeUpdate();

           try (ResultSet resultado = stmt.getGeneratedKeys()) {
               if (resultado.next()){
                   turma.setId(resultado.getInt(1));
               }
           }
       }
   }

   public List <Turma> listarTodos() throws SQLException {

       List <Turma> turmas = new ArrayList<>();

       String sql = "SELECT * FROM turmas ORDER BY id";

       try (Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet resultado = stmt.executeQuery()) {

           while (resultado.next()) {

               Turma turma = new Turma(
                       resultado.getString("codigo"),
                       resultado.getString("nome"),
                       resultado.getInt("ano_letivo"),
                       resultado.getInt("semestre"),
                       resultado.getString("turno")
               );

               turma.setId(resultado.getInt("id"));

               if(!resultado.getBoolean("ativa")){
                   turma.desativar();
               }

               turmas.add(turma);
           }
       }

       return turmas;
   }

   public Turma consultarPorCodigo(String codigo) throws SQLException {

       String sql = "SELECT * FROM turmas WHERE codigo = ?";

       try (Connection conexao = Conexao.conectar();
            PreparedStatement stmt =  conexao.prepareStatement(sql)) {

           stmt.setString(1, codigo);

           try (ResultSet resultado = stmt.executeQuery()) {

               if (resultado.next()) {

                   Turma turma = new Turma(
                           resultado.getString("codigo"),
                           resultado.getString("nome"),
                           resultado.getInt("ano_letivo"),
                           resultado.getInt("semestre"),
                           resultado.getString("turno")
                   );

                   turma.setId(resultado.getInt("id"));

                   if (!resultado.getBoolean("ativa")){
                       turma.desativar();
                   }

                   return turma;
               }
           }
       }

       return null;
   }

   public boolean atualizar(Turma turma) throws SQLException {

        String sql = "UPDATE turmas SET " +
                "nome = ?, " +
                "semestre = ?, " +
                "turno = ?, " +
                "WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, turma.getNome());
            stmt.setInt(2, turma.getAnoLetivo());
            stmt.setInt(3, turma.getSemestre());
            stmt.setString(4, turma.getTurno());
            stmt.setInt(5, turma.getId());

            int linhasAlteradas = stmt.executeUpdate();

            return linhasAlteradas > 0;
        }
   }

   public boolean alterarStatus(int id, boolean ativa)
       throws SQLException {

       String sql = "UPDATE turmas SET ativa = ? WHERE id = ?";

       try (Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql)){

           stmt.setBoolean(1, ativa);
           stmt.setInt(2, id);

           int linhasAlteradas = stmt.executeUpdate();

           return linhasAlteradas > 0;
       }
   }
}

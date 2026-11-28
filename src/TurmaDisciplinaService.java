package SistemaGestaoEscolar;

import java.sql.SQLException;
import java.util.List;

public class TurmaDisciplinaService {

  private final TurmaDisciplinaDAO turmaDisciplinaDAO = new TurmaDisciplinaDAO();

  public void cadastrar(TurmaDisciplina turmaDisciplina) {

      if (turmaDisciplina == null) {
          throw new IllegalArgumentException(
                  "O relacionamento não pode ser nulo."
          );

      }

      boolean turmaValida = false;

      for (Turma turma : turmaService.listar()) {

          if (turma.getId() == turmaDisciplina.getTurmaId()
                  && turma.isAtiva()) {

              turmaValida = true;
              break;
          }
      }

      if (!turmaValida) {
          throw new IllegalArgumentException(
                  "Turma não encontrada ou está desativada."
          );
      }

      boolean disciplinaValida = false;

      for (Disciplina disciplina : disciplinaService.listar()) {

          if (disciplina.getId() == turmaDisciplina.getDisciplinaId()
                  && disciplina.isAtiva()) {

              disciplinaValida = true;
              break;
          }
      }

      boolean professorValido = false;

      for (Professor professor : professorService.listar()) {

          if (professor.getId() == turmaDisciplina.getProfessorId()
                  && professor.isAtivo()) {

              professorValido = true;
              break;
          }
      }

      if (!professorValido) {
          throw new IllegalArgumentException(
                  "Professor não encontrado ou está desativado."
          );
      }

      if (!disciplinaValida) {
          throw new IllegalArgumentException(
                  "Disciplina não encontrada ou está desativada."
          );
      }

      try {
          List<TurmaDisciplina> relacionamentos =
                  turmaDisciplinaDAO.listarTodos();

          for (TurmaDisciplina relacionamento : relacionamentos) {

              if (relacionamento.getTurmaId() == turmaDisciplina.getTurmaId()
                    && relacionamento.getDisciplinaId()
              == turmaDisciplina.getDisciplinaId()) {

                  throw new IllegalArgumentException(
                          "Essa disciplina ja esta cadastrada nessa turma"
                  );
              }
          }

          turmaDisciplinaDAO.salvar(turmaDisciplina);

          System.out.println("Disciplina vinculada com sucesso!");
      } catch (SQLException e) {

          if ("23000" .equals(e.getSQLState())) {
              throw new IllegalArgumentException(
                      "Não foi possivel cadastrar: relacionamento duplicado ou referencia invalida. "
              );
          }

          throw new RuntimeException(
                  "Erro ao cadastrar relacionamento: " + e.getMessage()
          );
      }
  }

  private final TurmaService turmaService = new TurmaService();

  private final DisciplinaService disciplinaService = new DisciplinaService();

  private final ProfessorService professorService = new ProfessorService();

    public List<TurmaDisciplina> listar() {

        try {
            return turmaDisciplinaDAO.listarTodos();

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Erro ao listar relacionamentos: " + e.getMessage()
            );
        }
    }

    public void listarRelacionamentos() {

        List<TurmaDisciplina> relacionamentos = listar();

        if (relacionamentos.isEmpty()) {
            System.out.println("Nenhum relacionamento cadastrado.");
            return;
        }

        for (TurmaDisciplina relacionamento : relacionamentos) {

            System.out.println("\n===== RELACIONAMENTO =====");

            for (Turma turma : turmaService.listar()) {
                if (turma.getId() == relacionamento.getTurmaId()) {
                    System.out.println("Turma: " + turma.getNome());
                    break;
                }
            }

            for (Disciplina disciplina : disciplinaService.listar()) {
                if (disciplina.getId() == relacionamento.getDisciplinaId()) {
                    System.out.println("Disciplina: " + disciplina.getNome());
                    break;
                }
            }

            for (Professor professor : professorService.listar()) {
                if (professor.getId() == relacionamento.getProfessorId()) {
                    System.out.println("Professor: " + professor.getNome());
                    break;
                }
            }

            System.out.println("Status: "
                    + (relacionamento.isAtiva() ? "Ativo" : "Inativo"));
        }
    }

    public void atualizarProfessor(int id, int professorId) {

        if (id <= 0 ) {
            throw new IllegalArgumentException(
                    "ID do relacionamento invalido."
            );
        }

        if (professorId <= 0 ) {
            throw new IllegalArgumentException(
                    "ID do professor invalido."
            );
        }

        try {

            boolean professorValido = false;

            for (Professor professor : professorService.listar()) {

                if (professor.getId() == professorId
                && professor.isAtivo()) {

                    professorValido = true;
                    break;
                }
            }

            if (!professorValido) {
                throw new IllegalArgumentException(
                        "Professor não encontrado ou esta desativado."
                );
            }

            boolean alterou =
                    turmaDisciplinaDAO.atualizarProfessor(id, professorId);

            if (!alterou) {
                throw new IllegalArgumentException(
                        "Relacionamento não encontrado."
                );
            }

            System.out.println(
                    "Professor responsavel atualizado com sucesso!"
            );

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Erro ao atualizar professor: " + e.getMessage()
            );
        }

    }

}

package SistemaGestaoEscolar;

import java.sql.SQLException;
import java.util.List;

public class TurmaService {

    private final TurmaDAO turmaDAO = new TurmaDAO();

    public void cadastrar(Turma turma) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "A turma não pode ser nula."
            );
        }

        try {

            Turma existente = turmaDAO.consultarPorCodigo(
                    turma.getCodigo()
            );

            if (existente != null) {
                throw new IllegalArgumentException(
                        "Ja existe uma turma com esse codigo."
                );
            }

            turmaDAO.salvar(turma);

            System.out.println("Turma cadastrada com sucesso!");

        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                throw new IllegalArgumentException(
                        "Já existe uma turma com esse codigo."
                );
            }

            throw new RuntimeException(
                    "Erro ao cadastrar turma: " + e.getMessage()
            );
        }
    }

    public List<Turma> listar() {

        try {
            return turmaDAO.listarTodos();


        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erro ao listar turmas: " + e.getMessage()
            );
        }
    }

    public Turma consultarPorCodigo(String codigo) {

        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "Informe um codigo valido"
            );
        }

        try {
            return turmaDAO.consultarPorCodigo(codigo.trim());

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Erro ao consultar turma: " + e.getMessage()
            );
        }
    }

   public void editar(Turma turma) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "A turma não pode ser nula."
            );
        }

        if (turma.getId() <= 0) {
            throw new IllegalArgumentException(
                    "ID da turma invalido."
            );
        }

        try {

            Turma existente = turmaDAO.consultarPorCodigo(
                    turma.getCodigo()
            );

            if (existente == null) {
                throw new IllegalArgumentException(
                        "Turma não encontrada"
                );
            }

            boolean atualizou = turmaDAO.atualizar(turma);

            if (!atualizou) {
                throw new IllegalArgumentException(
                        "Não foi possivel atualizar a turma."
                );
            }

            System.out.println("Turma atualizada com sucesso!");

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Erro ao editar turma: " + e.getMessage()
            );
        }
    }

    public void alterarStatus(int id, boolean ativa) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID da turma inválido.");
        }

        try {
            boolean alterou = turmaDAO.alterarStatus(id, ativa);

           if (!alterou) {
               throw new IllegalArgumentException("Turma não encontrada.");
           }

           if (ativa) {
               System.out.println("Turma ativada  com sucesso!");
           } else {
               System.out.println("Turma desativada com sucesso!");
           }

        } catch (SQLException e) {
            throw new RuntimeException (
                    "Erro ao alterrar status da turma: " + e.getMessage()
            );
        }
    }
}

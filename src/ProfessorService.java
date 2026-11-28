
package SistemaGestaoEscolar;

import java.sql.SQLException;
import java.util.List;

public class ProfessorService {

    private final ProfessorDAO professorDao = new ProfessorDAO();

    public void cadastrar(Professor professor) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O professor não pode ser nulo."
            );
        }

        try {
            Professor existente = professorDao.consultarPorEmail(
                    professor.getEmail()
            );

            if (existente != null) {
                throw new IllegalArgumentException(
                        "Já existe um professor com esse e-mail."
                );
            }

            professorDao.salvar(professor);

        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                throw new IllegalArgumentException(
                        "O e-mail já pode estar cadastrado no sistema.",
                        e
                );
            }

            throw new IllegalStateException(
                    "Erro ao salvar professor no banco de dados.",
                    e
            );
        }
    }

    public List<Professor> listar() {
        try {
            return professorDao.listarTodos();

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao listar professores no banco de dados.",
                    e
            );
        }
    }

    public Professor consultarPorEmail(String email) {

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Informe o e-mail do professor."
            );
        }

        try {
            return professorDao.consultarPorEmail(email.trim());

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao consultar professor no banco de dados.",
                    e
            );
        }
    }

    public void editar(Professor professor) {

        if (professor == null){
            throw new IllegalArgumentException(
                    "O professor nao pode ser nulo."
            );
        }

        if(professor.getId() <= 0){
            throw new IllegalArgumentException(
                    "Informe um ID válido para editar o professor."
            );
        }

        try{
            Professor existente = professorDao.consultarPorEmail(
                    professor.getEmail()
            );

            if(existente != null && existente.getId() != professor.getId()){
                throw new IllegalArgumentException(
                        "Esse e-mail ja pertence a outro professor."
                );
            }

            boolean atualizado = professorDao.atualizar(professor);

            if(!atualizado){
                throw new IllegalArgumentException(
                        "Professor não encontrado para atuialização."
                );
            }
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())){
                throw new IllegalArgumentException(
                        "Não foi possivel atualizar, verifique o e-mail.",
                        e
                );
            }
        }
    }

    public void alterarStatus(int id, boolean ativo) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Informe um ID válido."
            );
        }

        try {
            boolean alterado = professorDao.alterarStatus(id, ativo);

            if (!alterado) {
                throw new IllegalArgumentException(
                        "Professor não encontrado."
                );
            }

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao alterar situação do professor.",
                    e
            );
        }
    }

}

package SistemaGestaoEscolar;

import java.sql.SQLException;
import java.util.List;

public class DisciplinaService {

    private final DisciplinaDAO disciplinaDao = new DisciplinaDAO();

    public void cadastrar(Disciplina disciplina){

        if (disciplina == null) {
            throw new IllegalArgumentException(
                    "A disciplina não pode ser nula"
            );
        }

        try {
            Disciplina existente =
                    disciplinaDao.consultarPorCodigo(
                            disciplina.getCodigo()
                    );
            if (existente != null) {
                throw new IllegalArgumentException(
                        "Ja existe uma disciplina com esse codigo. "
                );
            }

           disciplinaDao.salvar(disciplina);
        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                throw new IllegalArgumentException(
                        "Não foi possivel cadastrar.Verifique se o codigo ja existe. ",
                        e
                );
            }

            throw new IllegalStateException(
                    "Erro ao cadastrar a disciplina no banco de dados.",
                    e
            );
        }
    }

    public List<Disciplina> listar(){

        try {
            return disciplinaDao.listarTodos();

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao listar disciplinas no banco de dados.",
                    e
            );
        }
    }

    public Disciplina consultarPorCodigo(String codigo){

        if (codigo == null || codigo.isBlank()){
            throw new IllegalArgumentException(
                    "Informe o codigo do Disciplina"
            );
        }

        try {
            return disciplinaDao.consultarPorCodigo(
                    codigo.trim()
            );

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Erro ao consultar discplina no banco de dados.",
                    e
            );
        }
    }
}



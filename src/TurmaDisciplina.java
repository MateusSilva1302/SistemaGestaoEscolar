package SistemaGestaoEscolar;

public class TurmaDisciplina {

    private int id;
    private int turmaId;
    private int disciplinaId;
    private int professorId;
    private boolean ativa;

    public TurmaDisciplina(
            int turmaId,
            int disciplinaId,
            int professorId) {

        if (turmaId <= 0) {
            throw new IllegalArgumentException("Turma invalida.");
        }

        if (disciplinaId <= 0) {
            throw new IllegalArgumentException("Disciplina invalida.");
        }

        if (professorId <= 0) {
            throw new IllegalArgumentException("Professor invalida.");
        }

        this.turmaId = turmaId;
        this.disciplinaId = disciplinaId;
        this.professorId = professorId;
        this.ativa = true;
    }

    public int getId() {

        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID invalido.");
        }
        this.id = id;
    }

    public int getTurmaId() {

        return turmaId;
    }

    public int getDisciplinaId() {
        return disciplinaId;
    }

    public int getProfessorId() {

        return professorId;
    }

    public boolean isAtiva() {

        return ativa;
    }

    public void ativar() {

        this.ativa = true;
    }

    public void desativar() {
        this.ativa = false;
    }
}

package SistemaGestaoEscolar;

public class Turma {

    private int id;
    private String codigo;
    private String nome;
    private int anoLetivo;
    private int semestre;
    private String turno;
    private boolean ativa;

    public Turma(
            String codigo,
            String nome,
            int anoLetivo,
            int semestre,
            String turno) {

        validarCodigo(codigo);
        validarNome(nome);
        validarAnoLetivo(anoLetivo);
        validarSemestre(semestre);
        validarTurno(turno);

        this.codigo = codigo.trim();
        this.nome = nome.trim();
        this.anoLetivo = anoLetivo;
        this.semestre = semestre;
        this.turno = turno.trim();
        this.ativa = true;
    }

    private void validarCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "O codigo da turma não pode ficar vazio "
            );
        }
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome da turma nao pode ficar vazio."
            );
        }
    }

    private void validarAnoLetivo(int anoLetivo) {
        if (anoLetivo < 2000 || anoLetivo > 2100) {
            throw new IllegalArgumentException(
                    "Informe um ano letivo válido"
            );
        }
    }

    private void validarSemestre(int semestre) {
        if (semestre != 1 && semestre != 2){
            throw new IllegalArgumentException(
                    "O semestre deve ser 1 ou 2."
            );
        }
    }

    private void validarTurno(String turno) {
        if (turno == null || turno.isBlank()) {
            throw new IllegalArgumentException(
                    "O turno não pode ficar vazio."
            );
        }
        String turnoFormatado = turno.trim().toLowerCase();

        if (!turnoFormatado.equals("manhã")
                && !turnoFormatado.equals("manha")
                && !turnoFormatado.equals("tarde")
                && !turnoFormatado.equals("noite")
                && !turnoFormatado.equals("integral")) {

            throw new IllegalArgumentException(
                    "Turno inválido. Utilize manhã, tarde, noite, integral."
            );
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID deve ser maior que zero."
            );
        }
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        validarCodigo(codigo);
        this.codigo = codigo.trim();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome.trim();
    }

    public int getAnoLetivo() {
        return anoLetivo;
    }

    public void setAnoLetivo(int anoLetivo) {
        validarAnoLetivo(anoLetivo);
        this.anoLetivo = anoLetivo;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        validarSemestre(semestre);
        this.semestre = semestre;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        validarTurno(turno);
        this.turno = turno.trim();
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

    public void exibirDados() {
        System.out.println("\n======= DADOS DA TURMA =======");
        System.out.println("ID: " + id);
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Ano letivo: " + anoLetivo);
        System.out.println("Semestre: " + semestre);
        System.out.println("Turno: " + turno);
        System.out.println("Situação: " + (ativa ? "Ativa" : "Inativa"));
        System.out.println("==============================");
    }
}



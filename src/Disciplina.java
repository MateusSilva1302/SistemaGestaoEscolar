package SistemaGestaoEscolar;

public class Disciplina {

    private int id;
    private String codigo;
    private String nome;
    private String descricao;
    private int cargaHoraria;
    private boolean ativa;

    public Disciplina(
            String codigo,
            String nome,
            String descricao,
            int cargaHoraria) {

        validarCodigo(codigo);
        validarNome(nome);
        validarcargaHoraria(cargaHoraria);

        this.codigo = codigo.trim();
        this.nome = nome.trim();
        this.descricao = descricao == null ? "" : descricao.trim();
        this.cargaHoraria = cargaHoraria;
        this.ativa = true;
    }

    private void validarCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException(
                    "O codigo da disciplina não pode ficar vazio "
            );
        }
    }

    private void validarNome(String nome){
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome da disciplina não pode ficar vazio "
            );
        }
    }

    private void validarcargaHoraria(int cargaHoraria){
        if (cargaHoraria <= 0) {
            throw new IllegalArgumentException(
                    "A carga horaria deve ser maior que zero."
            );
        }
    }

    public int getId(){

        return id;
    }

    public void setid(int id){
        if (id <= 0){
            throw new IllegalArgumentException(
              "O ID deve ser maior que zero"
            );
        }
        this.id = id;
    }

    public String getCodigo(){

        return codigo;
    }

    public void setcodigo(String codigo){
        validarCodigo(codigo);
        this.codigo = codigo.trim();
    }

    public String getNome(){

        return nome;
    }

    public void setNome(String nome){
        validarNome(nome);
        this.nome = nome.trim();
    }

    public String getDescricao(){

        return descricao;
    }

    public void setDescricao(String descricao){

        this.descricao = descricao == null ? "" : descricao.trim();
    }

    public int getCargaHoraria(){

        return cargaHoraria;
    }

    public void setcargaHoraria(int cargaHoraria){
        validarcargaHoraria(cargaHoraria);
        this.cargaHoraria = cargaHoraria;
    }

    public boolean isAtiva(){

        return ativa;
    }

    public void desativar(){

        this.ativa = false;
    }

    public void ativar(){

        this.ativa = true;
    }

    public void exibirDados(){
        System.out.println("\n======= DADOS DA DISCIPLINA =======");
        System.out.println("ID: " + id);
        System.out.println("Código: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: "
                + (descricao.isBlank() ? "Não informada" : descricao));
        System.out.println("Carga horária: " + cargaHoraria + " horas");
        System.out.println("Situação: " + (ativa ? "Ativa" : "Inativa"));
        System.out.println("===================================");
    }

    public void setId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID da disciplina inválido.");
        }

        this.id = id;
    }
}

package SistemaGestaoEscolar;

public class Professor {

    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String formacao;
    private boolean ativo;

    public Professor (
            String nome,
            String email,
            String telefone,
            String formacao) {

        validarNome(nome);
        validarEmail(email);
        validarFormacao(formacao);

        this.nome = nome.trim();
        this.email = email.trim();
        this.telefone = telefone == null ? "" : telefone.trim();
        this.formacao = formacao.trim();
        this.ativo = true;
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do professor nao pode ficar vazio."
            );
        }
    }

    private void validarEmail(String email) {
        if(email == null || email.isBlank() || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException(
                    "Informe um e-mail válido."
            );
        }
    }
    private void validarFormacao(String formacao) {
        if (formacao == null || formacao.isBlank()) {
            throw new IllegalArgumentException(
                    "A formação do professor nao pode ficar vazia."
            );
        }
    }

    public int getId() {

        return id;
    }

    public void setId(int id) {
        if (id < 0){
            throw new IllegalArgumentException(
                    "O identificador nao pode ser negativo. "
            );
        }
        this.id = id;
    }

    public String getNome() {

        return nome;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome.trim();
    }

    public String getEmail() {

        return email;
    }
    public void setEmail(String email) {
        validarEmail(email);
        this.email = email.trim();
    }
    public String getTelefone() {

        return telefone;
    }
    public void setTelefone (String telefone) {

        this.telefone = telefone == null ? "" : telefone.trim();
    }
    public String getFormacao() {

        return formacao;
    }
    public void setFormacao(String formacao){
        validarFormacao(formacao);
        this.formacao = formacao.trim();
    }

    public boolean isAtivo() {

        return ativo;
    }

    public void desativar(){

        this.ativo = false;
    }

    public void ativar(){

        this.ativo = true;
    }

    public void exibirDados() {
        System.out.println("\n======= DADOS DO PROFESSOR =======");
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("E-mail: " + email);
        System.out.println("Telefone: "
                + (telefone.isBlank() ? "Não informado" : telefone));
        System.out.println("Formação: " + formacao);
        System.out.println("Situação: " + (ativo ? "Ativo" : "Inativo"));
        System.out.println("==================================");
    }
}

package SistemaGestaoEscolar;

public class Aluno {

    private String nome;
    private int idade;
    private String matricula;
    private double nota1;
    private double nota2;
    private double nota3;

    public Aluno(String nome,int idade,String matricula,double nota1,double nota2,double nota3) {
        validarNome(nome);
        validarIdade(idade);
        validarMatricula(matricula);
        validarNota(nota1);
        validarNota(nota2);
        validarNota(nota3);

        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    private void validarNome(String nome) {
        if(nome == null || nome.trim().isEmpty()){
            throw new IllegalArgumentException("O nome nao pode ficar vazio!");
        }
    }
    private void validarIdade(int idade) {
        if(idade <= 0){
            throw new IllegalArgumentException("A idade deve ser maior que zero! ");
        }
    }
    private void validarMatricula(String matricula) {
        if(matricula == null || matricula.trim().isEmpty()){
            throw new IllegalArgumentException("A matricula nao pode ficar vazia! ");
        }
    }
    private void validarNota(double nota) {
        if(!Double.isFinite(nota) || nota < 0 || nota > 10){
            throw new IllegalArgumentException("A nota deve estar entre 0 e ate 10! ");
        }
    }
    public double calcularMedia(){
        double media = (nota1 + nota2 + nota3) / 3.0;
        if(!Double.isFinite(media)){
            throw new IllegalStateException("Não foi possivel calcular uma media valida!");
        }

        return media;
    }

    public String getSituacao(){
        double media = calcularMedia();

        if(media >= 7.0){
            return "Aprovado";
        } else if (media >= 5.0){
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    public void exibirDados(){
        System.out.println("\n=== DADOS DO ALUNO ===");
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Matricula: " + matricula);
        System.out.printf("Nota: %.2f%n", nota1);
        System.out.printf("Nota: %.2f%n", nota2);
        System.out.printf("Nota: %.2f%n", nota3);
        System.out.printf("Media: %.2f%n", calcularMedia());
        System.out.println(getSituacao());
    }

    public String getNome() {

        return nome;
    }
    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }
    public int getIdade() {

        return idade;
    }

    public void setIdade(int idade) {
        validarIdade(idade);
        this.idade = idade;
    }
    public String getMatricula() {

        return matricula;
    }
    public double getNota1() {

        return nota1;
    }
    public void setNota1(double nota1) {
        validarNota(nota1);
        this.nota1 = nota1;
    }
    public double getNota2() {

        return nota2;
    }
    public void setNota2(double nota2) {
        validarNota(nota2);
        this.nota2 = nota2;
    }
    public double getNota3() {
        return nota3;
    }
    public void setNota3(double nota3) {
        validarNota(nota3);
        this.nota3 = nota3;
    }
}

package SistemaGestaoEscolar;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoService {

    private final ArrayList<Aluno> alunos = new ArrayList<>();

    private final AlunoDAO alunoDao = new AlunoDAO();

    public AlunoService() {

        try {

            alunos.addAll(alunoDao.listarTodos());

            System.out.println(
                    "Alunos carregados do banco de dados: "
                    + alunos.size()
            );

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Não foi possivel carregar os alunos do banco de dados. ",
                    e
            );
        }
    }


    public void cadastrar(Aluno aluno) {

        if (aluno == null) {
            throw new IllegalArgumentException(
                    "O aluno não pode ser nulo."
            );
        }

        if (matriculaExiste(aluno.getMatricula(), null)) {
            throw new IllegalArgumentException(
                    "Já existe um aluno com essa matrícula."
            );
        }

        try {

            alunoDao.salvar(aluno);

            alunos.add(aluno);
        } catch (SQLException e) {

            if ("23000".equals(e.getSQLState())) {
                throw new IllegalArgumentException(
                        "Não foi possivel cadastrar o aluno. "
                        + "Verifique se a matricula ja esta cadastrada.",
                        e
                );
            }

            throw new IllegalStateException(
                    "Não foi possivel salvar o aluno no banco de dados: " +
                            e.getMessage(),e
            );
        }


    }


    public List<Aluno> listar() {

        return new ArrayList<>(alunos);
    }


    public Aluno consultar(String matricula) {
        validarMatricula(matricula);

        for (Aluno aluno : alunos) {
            if (aluno.getMatricula().equalsIgnoreCase(
                    matricula.trim())) {
                return aluno;
            }
        }

        return null;
    }


    public void editar(
            String matriculaAtual,
            String novoNome,
            int novaIdade,
            double novaNota1,
            double novaNota2,
            double novaNota3) {

        Aluno aluno = consultar(matriculaAtual);

        if (aluno == null) {
            throw new IllegalArgumentException(
                    "Aluno não encontrado."
            );
        }


        validarNome(novoNome);
        validarIdade(novaIdade);
        validarNota(novaNota1);
        validarNota(novaNota2);
        validarNota(novaNota3);

        String nomeAntigo = aluno.getNome();
        int idadeAntiga = aluno.getIdade();
        double nota1Antiga = aluno.getNota1();
        double nota2Antiga = aluno.getNota2();
        double nota3Antiga = aluno.getNota3();

        try {

            aluno.setNome(novoNome);
            aluno.setIdade(novaIdade);
            aluno.setNota1(novaNota1);
            aluno.setNota2(novaNota2);
            aluno.setNota3(novaNota3);

            boolean atualizado = alunoDao.atualizar(aluno);

            if (!atualizado) {
                throw new IllegalStateException(
                        "Não foi possivel atualizar o aluno no banco de dados."
                );
            }
        } catch (SQLException | IllegalStateException e ) {

            aluno.setNome(nomeAntigo);
            aluno.setIdade(idadeAntiga);
            aluno.setNota1(nota1Antiga);
            aluno.setNota2(nota2Antiga);
            aluno.setNota3(nota3Antiga);

            throw new IllegalStateException(
                    "Não foi possivel concluir a atualização do aluno: "
                    +  e.getMessage(),e
            );
        }
    }


    public boolean excluir(String matricula) {
        Aluno aluno = consultar(matricula);

        if (aluno == null) {
            return false;
        }

        try {
            boolean excluido = alunoDao.excluir(aluno.getMatricula());

            if(excluido){
                alunos.remove(aluno);
            }
            return excluido;

        } catch (SQLException e) {

            throw new IllegalStateException(
                    "Erro ao excluir o aluno no banco de dados: "
                    +e.getMessage(),e
            );
        }
    }


    private boolean matriculaExiste(
            String matricula, Aluno alunoIgnorado) {

        for (Aluno aluno : alunos) {
            if (aluno != alunoIgnorado
                    && aluno.getMatricula().equalsIgnoreCase(
                    matricula.trim())) {
                return true;
            }
        }

        return false;
    }

    private void validarNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O nome não pode ficar vazio."
            );
        }
    }

    private void validarMatricula(String matricula) {
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "A matrícula não pode ficar vazia."
            );
        }
    }

    private void validarIdade(int idade) {
        if (idade <= 0) {
            throw new IllegalArgumentException(
                    "A idade deve ser maior que zero."
            );
        }
    }

    private void validarNota(double nota) {
        if (!Double.isFinite(nota)
                || nota <= 0
                || nota > 10) {
            throw new IllegalArgumentException(
                    "A nota deve ser maior que zero e até 10."
            );
        }
    }

    public String gerarRelatorio() {
        if (alunos.isEmpty()) {
            return "Não há alunos cadastrados para gerar o relatorio.";
        }

        int aprovados = 0;
        int recuperacao = 0;
        int reprovados = 0;

        double somaMedias = 0.0;

        StringBuilder relatorio = new StringBuilder();

        relatorio.append("\n======== RELATORIO DE DESEMPENHO ========\n");

        for (Aluno aluno : alunos) {
            double media = aluno.calcularMedia();
            String situacao = aluno.getSituacao();

            somaMedias += media;

            switch (situacao){
                case "Aprovado":
                    aprovados++;
                    break;

                case "Recuperação":
                    recuperacao++;
                    break;

                case "Reprovado":
                    reprovados++;
                    break;
            }

            relatorio.append(String.format("Nome: %s | Matricula: %s | Media: %.2f | Situação: %s%n",aluno.getNome(), aluno.getMatricula(),media,situacao));
        }

        double mediaGeral = somaMedias / alunos.size();


        relatorio.append("---------------------------------------------\n");
        relatorio.append("Total de alunos: ").append(alunos.size()).append("\n");
        relatorio.append("Aprovados: ").append(aprovados).append("\n");
        relatorio.append("Em recuperação: ").append(recuperacao).append("\n");
        relatorio.append("Reprovados: ").append(reprovados).append("\n");

        relatorio.append(String.format("Media geral da turma %.2f%n", mediaGeral));
        double percentualAprovacao = (aprovados * 100.0) / alunos.size();

        relatorio.append(String.format("Percentual de aprovação: %.2f%%%n", percentualAprovacao));

        relatorio.append("=============================================\n");


        return relatorio.toString();
    }
}


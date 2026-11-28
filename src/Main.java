package SistemaGestaoEscolar;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AlunoService service = new AlunoService();
        ProfessorService professorService = new ProfessorService();
        DisciplinaService disciplinaService = new DisciplinaService();
        TurmaService turmaService = new TurmaService();
        TurmaDisciplinaService turmaDisciplinaService =
                new TurmaDisciplinaService();

        int opcao;

        do {
            System.out.println("\n======= SISTEMA DE GESTÃO ESCOLAR =======");

            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Consultar aluno");

            System.out.println("\n4 - Editar aluno");
            System.out.println("5 - Excluir aluno");
            System.out.println("6 - Relatório de desempenho");

            System.out.println("\n7 - Cadastrar professor");
            System.out.println("8 - Listar professores");
            System.out.println("9 - Editar professor");
            System.out.println("10 - Ativar/Desativar professor");

            System.out.println("\n11 - Cadastrar disciplina");
            System.out.println("12 - Listar disciplinas");
            System.out.println("13 - Consultar disciplina");

            System.out.println("\n14 - Cadastrar turma");
            System.out.println("15 - Listar turmas");
            System.out.println("16 - Consultar turma");
            System.out.println("17 - Editar turma");
            System.out.println("18 - Ativar/Desativar turma");

            System.out.println("\n19 - Vincular disciplina e professor a uma turma");
            System.out.println("20 - Listar relacionamentos das turmas");
            System.out.println("21 - Alterar professor responsavel por uma disciplina");


            System.out.println("\n0 - Sair");
            System.out.println("===========================================");

            opcao = lerInteiro(scanner, "Escolha uma opção: ");

            try {
                switch (opcao) {

                    case 1:
                        cadastrarAluno(scanner, service);
                        break;

                    case 2:
                        listarAlunos(service);
                        break;

                    case 3:
                        consultarAluno(scanner, service);
                        break;


                    case 4:
                        editarAluno(scanner, service);
                        break;

                    case 5:
                        excluirAluno(scanner, service);
                        break;

                    case 6:
                        System.out.println(service.gerarRelatorio());
                        break;

                    case 7:
                        cadastrarProfessor(scanner, professorService);
                        break;

                    case 8:
                        listarProfessor(professorService);
                        break;

                    case 9:
                        editarProfessor(scanner, professorService);
                        break;

                    case 10:
                        alterarStatusProfessor(scanner, professorService);
                        break;

                    case 11:
                        cadastrarDisciplina(scanner,disciplinaService);
                        break;

                    case 12:
                        listarDisciplinas(disciplinaService);
                        break;

                    case 13:
                        consultarDisciplina(scanner, disciplinaService);
                        break;

                    case 14:
                        cadastrarTurma(scanner, turmaService);
                        break;

                    case 15:
                        listarTurmas(turmaService);
                        break;

                    case 16:
                        consultarTurma(scanner, turmaService);
                        break;

                    case 17:
                        editarTurma(scanner, turmaService);
                        break;

                    case 18:
                        alterarStatusTurma(scanner, turmaService);
                        break;

                    case 19:
                        cadastrarTurmaDisciplina(scanner, turmaDisciplinaService);
                        break;

                    case 20:
                        turmaDisciplinaService.listarRelacionamentos();
                        break;

                    case 21:
                        editarProfessorTurma(scanner, turmaDisciplinaService);
                        break;

                    case 0:
                        System.out.println("Sistema encerrado.");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (IllegalArgumentException
                       | IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void cadastrarAluno(
            Scanner scanner, AlunoService service) {

        System.out.println("\n=== CADASTRAR ALUNO ===");

        String nome = lerTexto(scanner, "Nome: ");
        int idade = lerIdade(scanner);
        String matricula = lerTexto(scanner, "Matrícula: ");

        double nota1 = lerNota(scanner, "Nota 1: ");
        double nota2 = lerNota(scanner, "Nota 2: ");
        double nota3 = lerNota(scanner, "Nota 3: ");

        Aluno aluno = new Aluno(
                nome, idade, matricula, nota1, nota2, nota3
        );

        service.cadastrar(aluno);

        System.out.println("Aluno cadastrado com sucesso!");
    }

    private static void listarAlunos(AlunoService service) {

        List<Aluno> alunos = service.listar();

        if (service.listar().isEmpty()) {
            System.out.println("Não há alunos cadastrados.");
            return;
        }

        System.out.println("\n======= ALUNOS CADASTRADOS =======");

        for (Aluno aluno : alunos) {
            aluno.exibirDados();
        }
    }

    private static void consultarAluno(
            Scanner scanner, AlunoService service) {

        String matricula = lerTexto(scanner, "Matrícula para consulta: ");

        Aluno aluno = service.consultar(matricula);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
        } else {
            aluno.exibirDados();
        }
    }

    private static void editarAluno(
            Scanner scanner, AlunoService service) {

        String matricula = lerTexto(
                scanner, "Matrícula do aluno que deseja editar: "
        );

        Aluno aluno = service.consultar(matricula);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }

        System.out.println("=== EDITAR ALUNO ===");

        String novoNome = lerTexto(scanner, "Novo nome: ");
        int novaIdade = lerIdade(scanner);

        double novaNota1 = lerNota(scanner, "Nova nota 1: ");
        double novaNota2 = lerNota(scanner, "Nova nota 2: ");
        double novaNota3 = lerNota(scanner, "Nova nota 3: ");

        service.editar(
                matricula,
                novoNome,
                novaIdade,
                novaNota1,
                novaNota2,
                novaNota3
        );

        System.out.println("Aluno editado com sucesso!");
    }

    private static void excluirAluno(
            Scanner scanner, AlunoService service) {

        String matricula = lerTexto(scanner, "Matrícula do aluno que deseja excluir: ");

        Aluno aluno = service.consultar(matricula);

        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return;
        }

        String confirmacao = lerTexto(scanner, "Confirma a exclusão? (S/N): ");

        if (confirmacao.equalsIgnoreCase("S")) {
            service.excluir(matricula);
            System.out.println("Aluno excluído com sucesso!");
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }

    private static String lerTexto(
            Scanner scanner, String mensagem) {

        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine();

            if (texto != null && !texto.trim().isEmpty()) {
                return texto.trim();
            }

            System.out.println("Erro: o campo não pode ficar vazio!");
        }
    }

    private static int lerInteiro(
            Scanner scanner, String mensagem) {

        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();

            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Erro: digite um número inteiro válido!");
            }
        }
    }
    private static int lerIdade(Scanner scanner) {
        while (true) {
            int idade = lerInteiro(scanner, "Idade: ");

            if (idade > 0) {
                return idade;
            }
            System.out.println("Erro: a idade deve ser maior que zero!");
        }
    }

    private static double lerNota(
            Scanner scanner, String mensagem) {

        while (true) {
            System.out.print(mensagem);
            String texto = scanner.nextLine().trim();

            try {
                double nota = Double.parseDouble(
                        texto.replace(",", ".")
                );

                if (Double.isFinite(nota)
                        && nota >= 0
                        && nota <= 10) {
                    return nota;
                }

            } catch (NumberFormatException e) {

            }

            System.out.println("Erro: informe uma nota entre 0 e 10.");
        }
    }

    private static void cadastrarProfessor(Scanner scanner, ProfessorService service) {

        System.out.println("\n======== CADASTRO PROFESSOR ========");

        String nome = lerTexto(scanner, "Nome do professor: ");
        String email = lerTexto(scanner, "E-mail: ");
        String telefone = lerTexto(scanner, "Telefone: ");
        String formacao = lerTexto(scanner, "Formação: ");

        Professor professor = new Professor(
                nome,
                email,
                telefone,
                formacao
        );

        service.cadastrar(professor);

        System.out.println("\nProfessor cadastrado com sucesso!");
    }

    private static void listarProfessor(ProfessorService service) {

        List<Professor> professores = service.listar();

        if(professores.isEmpty()) {
            System.out.println("\nNão há professores cadastrados.");
            return;
        }

        System.out.println("\n======== PROFESSORES CADASTRADOS ========");

        for (Professor professor : professores) {
            professor.exibirDados();
        }
    }


    private static void editarProfessor(
            Scanner scanner, ProfessorService service) {

        System.out.println("\n======= EDITAR PROFESSOR =======");

        int id = lerInteiro(scanner, "Informe o ID do professor: ");

        Professor professor = null;

        for (Professor p : service.listar()) {
            if (p.getId() == id) {
                professor = p;
                break;
            }
        }

        if (professor == null) {
            System.out.println("Professor não encontrado.");
            return;
        }

        professor.exibirDados();

        System.out.println("\nInforme os novos dados:");

        String nome = lerTexto(scanner, "Novo nome: ");
        String email = lerTexto(scanner, "Novo e-mail: ");
        String telefone = lerTexto(scanner, "Novo telefone: ");
        String formacao = lerTexto(scanner, "Nova formação: ");

        professor.setNome(nome);
        professor.setEmail(email);
        professor.setTelefone(telefone);
        professor.setFormacao(formacao);

        service.editar(professor);

        System.out.println("\nProfessor atualizado com sucesso!");
    }


    private static void alterarStatusProfessor(
            Scanner scanner, ProfessorService service) {

        System.out.println("\n======= ALTERAR STATUS DO PROFESSOR =======");

        int id = lerInteiro(scanner, "Informe o ID do professor: ");

        Professor professor = null;

        for (Professor p : service.listar()) {
            if (p.getId() == id) {
                professor = p;
                break;
            }
        }

        if (professor == null) {
            System.out.println("Professor não encontrado.");
            return;
        }

        professor.exibirDados();

        if (professor.isAtivo()) {
            service.alterarStatus(id, false);
            System.out.println("\nProfessor desativado com sucesso!");
        } else {
            service.alterarStatus(id, true);
            System.out.println("\nProfessor ativado com sucesso!");
        }
    }

    private static void cadastrarDisciplina(
            Scanner scanner, DisciplinaService service) {

        System.out.println("\n======= CADASTRO DE DISCIPLINA =======");

        String codigo = lerTexto(scanner, "Código da disciplina: ");
        String nome = lerTexto(scanner, "Nome da disciplina: ");
        String descricao = lerTexto(scanner, "Descrição: ");

        int cargaHoraria = lerInteiro(
                scanner, "Carga horária em horas: "
        );

        Disciplina disciplina = new Disciplina(
                codigo,
                nome,
                descricao,
                cargaHoraria
        );

        service.cadastrar(disciplina);

        System.out.println("\nDisciplina cadastrada com sucesso!");
    }

    private static void listarDisciplinas(DisciplinaService service) {

        List<Disciplina> disciplinas = service.listar();

        if (disciplinas.isEmpty()) {
            System.out.println("\nNão há disciplinas cadastradas.");
            return;
        }

        System.out.println("\n======= DISCIPLINAS CADASTRADAS =======");

        for (Disciplina disciplina : disciplinas) {
            disciplina.exibirDados();
        }
    }

    private static void consultarDisciplina(
            Scanner scanner, DisciplinaService service) {

        System.out.println("\n======= CONSULTAR DISCIPLINA =======");

        String codigo = lerTexto(
                scanner, "Informe o código da disciplina: "
        );

        Disciplina disciplina = service.consultarPorCodigo(codigo);

        if (disciplina == null) {
            System.out.println("\nDisciplina não encontrada.");
            return;
        }

        disciplina.exibirDados();
    }

    private static void cadastrarTurma(
            Scanner scanner, TurmaService service) {

        try {

            System.out.println("\n====== CADASTRAR TURMA ======");

            String codigo = lerTexto(
                    scanner, "Codigo da turma: "
            );

            String nome = lerTexto(
                    scanner, "Nome da turma: "
            );

            int anoLetivo = lerInteiro(
                    scanner, "Ano letivo: "
            );

            int semestre = lerInteiro(
                    scanner, "Semestre (1 ou 2): "
            );

            String turno = lerTexto(
                    scanner, "Turno: "
            );

            Turma turma = new Turma(
                    codigo,
                    nome,
                    anoLetivo,
                    semestre,
                    turno
            );

            service.cadastrar(turma);
        } catch (IllegalArgumentException e) {

            System.out.println("Erro: " + e.getMessage());

        } catch (RuntimeException e) {

            System.out.println("Erro no sistema: " + e.getMessage());
        }
    }

    private static void listarTurmas(TurmaService service) {

        try {

            System.out.println("\n====== LISTA DE TURMAS ======");

            List<Turma> turmas = service.listar();

            if (turmas.isEmpty()) {
                System.out.println("Não existem turmas cadastradas.");
                return;
            }

            for (Turma turma : turmas) {
                turma.exibirDados();
            }
        } catch (RuntimeException e) {

            System.out.println(
                    "Erro ao listar turmas: " + e.getMessage()
            );
        }
    }

    private static void consultarTurma(
            Scanner scanner, TurmaService service) {

        try {

            System.out.println("\n====== CONSULTAR TURMA ======");

            String codigo = lerTexto(
                    scanner, "Informe o codigo da turma: "
            );

            Turma turma = service.consultarPorCodigo(codigo);

            if (turma == null) {

                System.out.println(
                        "Nenhuma turma encontrada com esse codigo."
                );

            } else {

                turma.exibirDados();
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Erro: " + e.getMessage());

        } catch (RuntimeException e) {

            System.out.println(
                    "Erro ao consultar turma: " + e.getMessage()
            );
        }
    }

    private static void editarTurma(
            Scanner scanner, TurmaService service) {

        try {

            System.out.println("\n====== EDITAR TURMA ======");

            List<Turma> turmas = service.listar();

            if (turmas.isEmpty()) {
                System.out.println("Não existem turmas cadastradas. ");
                return;
            }

            for (Turma turma : turmas) {
                System.out.println(
                        "ID: " + turma.getId()
                        + " | Código: " + turma.getCodigo()
                        + " | Nome: " + turma.getNome()
                );
            }

            int id = lerInteiro(
                    scanner, "\nInforme o ID da turma: "
            );

            Turma turmaEncontrada = null;

            for (Turma turma : turmas) {

                if (turma.getId() == id) {
                    turmaEncontrada = turma;
                    break;
                }
            }

            if (turmaEncontrada == null) {
                System.out.println("Turma não encontrada.");
                return;
            }

            System.out.println("\nInforme os novos dados:");

            String nome = lerTexto(
                    scanner, "Novo nome: "
            );

            int anoLetivo = lerInteiro(
                    scanner, "Novo ano letivo: "
            );

            int semestre = lerInteiro(
                    scanner, "Novo semestre (1 ou 2): "
            );

            String turno = lerTexto(
                    scanner, "Novo turno: "
            );

            turmaEncontrada.setNome(nome);
            turmaEncontrada.setAnoLetivo(anoLetivo);
            turmaEncontrada.setSemestre(semestre);
            turmaEncontrada.setTurno(turno);

            service.editar(turmaEncontrada);

        } catch  (IllegalArgumentException e) {

            System.out.println("Erro: " + e.getMessage());

        } catch (RuntimeException e) {

            System.out.println(
                    "Erro ao editar turma: " + e.getMessage()
            );
        }
    }

    private static void alterarStatusTurma(
            Scanner scanner, TurmaService turmaService) {

        List<Turma> turmas = turmaService.listar();

        if (turmas.isEmpty()) {
            System.out.println("Não existem turmas cadastradas.");
            return;
        }

        System.out.println("\n==== TURMAS CADASTRADAS ======");

        for (Turma turma : turmas) {
            turma.exibirDados();
        }

        int id = lerInteiro(scanner, "Digite o ID da turma: ");

        Turma turmaEncontrada = null;

        for (Turma turma : turmas) {
            if (turma.getId() == id) {
                turmaEncontrada = turma;
                break;
            }
        }

        if (turmaEncontrada == null) {
            System.out.println("Turma não encontrada");
            return;
        }

        boolean novoStatus = !turmaEncontrada.isAtiva();

        turmaService.alterarStatus(id, novoStatus);
    }

    private static void cadastrarTurmaDisciplina(
            Scanner scanner,
            TurmaDisciplinaService service) {

        System.out.println("\n===== VINCULAR DISCIPLINA À TURMA =====");

        int turmaId = lerInteiro(scanner, "Digite o ID da turma: ");

        int disciplinaId = lerInteiro(scanner, "Digite o ID da disciplina: ");

        int professorId = lerInteiro(scanner, "Digite o ID do professor: ");

        try {
            TurmaDisciplina relacionamento = new TurmaDisciplina(
                    turmaId,
                    disciplinaId,
                    professorId
            );

            service.cadastrar(relacionamento);

        } catch (RuntimeException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void editarProfessorTurma(Scanner scanner, TurmaDisciplinaService service) {

        List<TurmaDisciplina> relacionamentos = service.listar();

        if (relacionamentos.isEmpty()) {
            System.out.println("Nenhum relacionamento cadastrado.");
            return;
        }

        System.out.println("\n====== RELACIONAMENTOS CADASTRADOS ======");

        for (TurmaDisciplina relacionamento : relacionamentos) {
            System.out.println(
                    "ID: " + relacionamento.getId()
                    + " | Turma ID: " + relacionamento.getTurmaId()
                    + " | Disciplina ID:  " + relacionamento.getDisciplinaId()
                    + " | Professor ID: " + relacionamento.getProfessorId()
            );
        }

        int id = lerInteiro(scanner,
                "Digite o ID do relacionamento que deseja editar: ");

        int professorId = lerInteiro(scanner,
                "Digite o ID do novo professor: ");

        try {
            service.atualizarProfessor(id, professorId);

        } catch (RuntimeException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

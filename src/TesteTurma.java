package SistemaGestaoEscolar;

public class TesteTurma {

    public static void main(String[] args) {

      TurmaService service = new TurmaService();

      Turma turma = new Turma(
              "ADS2027-N",
              "Analise e Desenvolvimento de Sistemas",
              2027,
              1,
              "noite"
      );

      service.cadastrar(turma);

        System.out.println("\n===== TURMAS CADASTRADAS =====");

        for (Turma t : service.listar()) {
            t.exibirDados();
        }
    }
}

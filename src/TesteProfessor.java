
package SistemaGestaoEscolar;

public class TesteProfessor {

    public static void main(String[] args) {

        ProfessorService service = new ProfessorService();

        try {
            Professor professor = new Professor(
                    "Mateus Nascimento Silva",
                    "mateus.nascimento.teste@example.com",
                    "(19) 99999-5456",
                    "Análise e Desenvolvimento de Sistemas"
            );

            service.cadastrar(professor);

            System.out.println("Professor cadastrado com sucesso!");

            System.out.println("\n======= PROFESSORES CADASTRADOS =======");

            for (Professor p : service.listar()) {
                p.exibirDados();
            }

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Não foi possível concluir o teste: "
                    + e.getMessage());
        }
    }
}

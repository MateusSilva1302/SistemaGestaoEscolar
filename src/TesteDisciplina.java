
package SistemaGestaoEscolar;

public class TesteDisciplina {

    public static void main(String[] args) {

        DisciplinaService service = new DisciplinaService();

        try {

            Disciplina disciplina = new Disciplina(
                    "JAVA002",
                    "Programação Orientada a Objetos",
                    "Estudo de classes, objetos, herança e polimorfismo.",
                    80
            );

            service.cadastrar(disciplina);

            System.out.println(
                    "\nDisciplina cadastrada com sucesso!"
            );

            System.out.println(
                    "\n======= DISCIPLINAS CADASTRADAS ======="
            );

            for (Disciplina d : service.listar()) {
                d.exibirDados();
            }

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println(
                    "Não foi possível concluir o teste: "
                            + e.getMessage()
            );
        }
    }
}


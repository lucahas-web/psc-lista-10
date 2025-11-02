public class Professor {
    private String quadro;
    private String caneta;
    private String caderno;
    private String materia;
    private String turma;

    public Professor(String quadro, String caneta, String caderno, String materia, String turma) {
        this.quadro = quadro;
        this.caneta = caneta;
        this.caderno = caderno;
        this.materia = materia;
        this.turma = turma;
    }

    public void ensinar() {
        System.out.println("O professor está ensinando " + materia + ".");
    }

    public void corrigirProvas() {
        System.out.println("Corrigindo provas da turma " + turma + ".");
    }

    public void explicar() {
        System.out.println("Explicando o conteúdo de " + materia + ".");
    }

    public void avaliar() {
        System.out.println("Avaliando os alunos da turma " + turma + ".");
    }

    public void chamarAtencao() {
        System.out.println("Chamando atenção dos alunos.");
    }

    public static class App {
        public static void main(String[] args) {
            Professor prof = new Professor("branco", "azul", "capa dura", "Matemática", "2º B");
            prof.ensinar();
            prof.explicar();
            prof.corrigirProvas();
            prof.avaliar();
            prof.chamarAtencao();
        }
    }
}

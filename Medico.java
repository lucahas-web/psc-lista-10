public class Medico {
    private String jaleco;
    private String estetoscopio;
    private String receituario;
    private String especialidade;
    private String consultorio;

    public Medico(String jaleco, String estetoscopio, String receituario, String especialidade, String consultorio) {
        this.jaleco = jaleco;
        this.estetoscopio = estetoscopio;
        this.receituario = receituario;
        this.especialidade = especialidade;
        this.consultorio = consultorio;
    }

    public void examinar() {
        System.out.println("O médico está examinando o paciente com o " + estetoscopio + ".");
    }

    public void diagnosticar() {
        System.out.println("O médico está realizando um diagnóstico de " + especialidade + ".");
    }

    public void prescrever() {
        System.out.println("O médico está escrevendo no " + receituario + ".");
    }

    public void medicar() {
        System.out.println("O médico está medicando o paciente.");
    }

    public void operar() {
        System.out.println("O médico está realizando uma cirurgia no consultório " + consultorio + ".");
    }

    public static class App {
        public static void main(String[] args) {
            Medico medico = new Medico("branco", "estetoscópio de aço", "receituário azul", "Cardiologia", "Clínica São Lucas");
            medico.examinar();
            medico.diagnosticar();
            medico.prescrever();
            medico.medicar();
            medico.operar();
        }
    }
}

public class Computador {
    private String monitor;
    private String teclado;
    private String mouse;
    private String processador;
    private String placaDeVideo;
    private String sistemaOperacional;

    public Computador(String monitor, String teclado, String mouse, String processador, String placaDeVideo, String sistemaOperacional) {
        this.monitor = monitor;
        this.teclado = teclado;
        this.mouse = mouse;
        this.processador = processador;
        this.placaDeVideo = placaDeVideo;
        this.sistemaOperacional = sistemaOperacional;
    }

    public void ligar() {
        System.out.println("O computador está sendo ligado...");
    }

    public void desligar() {
        System.out.println("O computador foi desligado.");
    }

    public void digitar() {
        System.out.println("Digitando com o teclado " + teclado + ".");
    }

    public void navegarNaInternet() {
        System.out.println("Navegando na internet pelo " + sistemaOperacional + ".");
    }

    public void executarProgramas() {
        System.out.println("Executando programas com o processador " + processador + ".");
    }

    public static class App {
        public static void main(String[] args) {
            Computador pc = new Computador("Samsung", "Mecânico", "Óptico", "Intel i5", "RTX 5080", "Windows 11");
            pc.ligar();
            pc.digitar();
            pc.navegarNaInternet();
            pc.executarProgramas();
            pc.desligar();
        }
    }
}

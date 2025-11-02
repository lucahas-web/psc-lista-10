public class FoneDeOuvido {
    private String cor;
    private String tipo;
    private int autonomia;
    private String conexao;

    public FoneDeOuvido(String cor, String tipo, int autonomia, String conexao) {
        this.cor = cor;
        this.tipo = tipo;
        this.autonomia = autonomia;
        this.conexao = conexao;
    }

    public void parear() {
        System.out.println("O fone de ouvido foi pareado via " + conexao + ".");
    }

    public void reproduzirMusica() {
        System.out.println("Reproduzindo música no fone de ouvido " + tipo + ".");
    }

    public void atenderChamada() {
        System.out.println("Atendendo chamada com o fone " + cor + ".");
    }

    public void realizarChamada() {
        System.out.println("Realizando chamada.");
    }

    public static class App {
        public static void main(String[] args) {
            FoneDeOuvido fone = new FoneDeOuvido("preto", "Bluetooth", 10, "sem fio");
            fone.parear();
            fone.reproduzirMusica();
            fone.atenderChamada();
            fone.realizarChamada();
        }
    }
}

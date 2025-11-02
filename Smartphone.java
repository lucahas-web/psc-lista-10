public class Smartphone {
    private String modelo;
    private double tamanhoTela;
    private int armazenamento;
    private String resolucaoCamera;
    private int tamanhoBateria;
    private String processador;
    private int memoriaRAM;
    private boolean ligado;

    public Smartphone(String modelo, double tamanhoTela, int armazenamento, String resolucaoCamera, int tamanhoBateria, String processador, int memoriaRAM) {
        this.modelo = modelo;
        this.tamanhoTela = tamanhoTela;
        this.armazenamento = armazenamento;
        this.resolucaoCamera = resolucaoCamera;
        this.tamanhoBateria = tamanhoBateria;
        this.processador = processador;
        this.memoriaRAM = memoriaRAM;
        this.ligado = false; 
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getTamanhoTela() {
        return tamanhoTela;
    }

    public void setTamanhoTela(double tamanhoTela) {
        this.tamanhoTela = tamanhoTela;
    }

    public int getArmazenamento() {
        return armazenamento;
    }

    public void setArmazenamento(int armazenamento) {
        this.armazenamento = armazenamento;
    }

    public String getResolucaoCamera() {
        return resolucaoCamera;
    }

    public void setResolucaoCamera(String resolucaoCamera) {
        this.resolucaoCamera = resolucaoCamera;
    }

    public int getTamanhoBateria() {
        return tamanhoBateria;
    }

    public void setTamanhoBateria(int tamanhoBateria) {
        this.tamanhoBateria = tamanhoBateria;
    }

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public int getMemoriaRAM() {
        return memoriaRAM;
    }

    public void setMemoriaRAM(int memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println(modelo + " foi ligado.");
        } else {
            System.out.println(modelo + " já está ligado.");
        }
    }

    public void tirarFoto() {
        if (ligado) {
            System.out.println("Foto tirada com a câmera de " + resolucaoCamera + ".");
        } else {
            System.out.println("O smartphone está desligado. Não é possível tirar foto.");
        }
    }

    public void escutarMusica(String musica) {
        if (ligado) {
            System.out.println("Reproduzindo: " + musica);
        } else {
            System.out.println("O smartphone está desligado. Ligue-o para escutar música.");
        }
    }

    public void jogar(String jogo) {
        if (ligado) {
            System.out.println("Iniciando o jogo: " + jogo);
        } else {
            System.out.println("O smartphone está desligado. Ligue-o para jogar.");
        }
    }

    public void scrollar(String app) {
        if (ligado) {
            System.out.println("Fazendo scroll no " + app + "...");
        } else {
            System.out.println("O smartphone está desligado. Ligue-o para usar aplicativos.");
        }
    }

    public void mandarMensagem(String contato, String mensagem) {
        if (ligado) {
            System.out.println("Enviando mensagem para " + contato + ": \"" + mensagem + "\"");
        } else {
            System.out.println("O smartphone está desligado. Ligue-o para mandar mensagens.");
        }
    }

    public static class App {
        public static void main(String[] args) {
            Smartphone celular = new Smartphone("Galaxy S23", 6.6, 256, "200MP", 5000, "Snapdragon 8 Gen 2", 12);

            celular.ligar();
            celular.tirarFoto();
            celular.escutarMusica("Hayley Williams - Glum");
            celular.jogar("Pokémon GO");
            celular.scrollar("Instagram");
            celular.mandarMensagem("Lucas", "Cheguei em casa!");
        }
    }
}

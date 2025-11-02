public class Videogame {
    private String modelo;
    private boolean temControle;
    private boolean midiaDigital;
    private boolean midiaFisica;
    private boolean conectadoHDMI;
    private boolean ligado;

    public Videogame(String modelo, boolean temControle, boolean midiaDigital, boolean midiaFisica, boolean conectadoHDMI) {
        this.modelo = modelo;
        this.temControle = temControle;
        this.midiaDigital = midiaDigital;
        this.midiaFisica = midiaFisica;
        this.conectadoHDMI = conectadoHDMI;
        this.ligado = false; 
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public boolean isTemControle() {
        return temControle;
    }

    public void setTemControle(boolean temControle) {
        this.temControle = temControle;
    }

    public boolean isMidiaDigital() {
        return midiaDigital;
    }

    public void setMidiaDigital(boolean midiaDigital) {
        this.midiaDigital = midiaDigital;
    }

    public boolean isMidiaFisica() {
        return midiaFisica;
    }

    public void setMidiaFisica(boolean midiaFisica) {
        this.midiaFisica = midiaFisica;
    }

    public boolean isConectadoHDMI() {
        return conectadoHDMI;
    }

    public void setConectadoHDMI(boolean conectadoHDMI) {
        this.conectadoHDMI = conectadoHDMI;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void ligar() {
        if (!ligado) {
            ligado = true;
            System.out.println("O videogame " + modelo + " foi ligado.");
        } else {
            System.out.println("O videogame já está ligado!");
        }
    }

    public void desligar() {
        if (ligado) {
            ligado = false;
            System.out.println("O videogame " + modelo + " foi desligado.");
        } else {
            System.out.println("O videogame já está desligado!");
        }
    }

    public void executarJogo(String jogo) {
        if (ligado) {
            System.out.println("Executando o jogo: " + jogo + "...");
        } else {
            System.out.println("Não é possível executar o jogo. O videogame está desligado.");
        }
    }

    public void pausarJogo() {
        if (ligado) {
            System.out.println("Jogo pausado.");
        } else {
            System.out.println("Não há jogo em execução para pausar.");
        }
    }

    public void retomarJogo() {
        if (ligado) {
            System.out.println("Jogo retomado.");
        } else {
            System.out.println("Não há jogo em execução para retomar.");
        }
    }

    public void salvarProgresso() {
        if (ligado) {
            System.out.println("Progresso salvo com sucesso!");
        } else {
            System.out.println("Não é possível salvar — o videogame está desligado.");
        }
    }

    public static class App {
        public static void main(String[] args) {
            Videogame ps5 = new Videogame("PlayStation 5", true, true, true, true);

            ps5.ligar();
            ps5.executarJogo("God of War");
            ps5.pausarJogo();
            ps5.retomarJogo();
            ps5.salvarProgresso();
            ps5.desligar();
        }
    }
}

public class Policial {
    private String nome;
    private String farda;
    private String algema;
    private String arma;
    private String distintivo;
    private String patente;

    public Policial(String nome, String farda, String algema, String arma, String distintivo, String patente) {
        this.nome = nome;
        this.farda = farda;
        this.algema = algema;
        this.arma = arma;
        this.distintivo = distintivo;
        this.patente = patente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFarda() {
        return farda;
    }

    public void setFarda(String farda) {
        this.farda = farda;
    }

    public String getAlgema() {
        return algema;
    }

    public void setAlgema(String algema) {
        this.algema = algema;
    }

    public String getArma() {
        return arma;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }

    public String getDistintivo() {
        return distintivo;
    }

    public void setDistintivo(String distintivo) {
        this.distintivo = distintivo;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public void investigar(String caso) {
        System.out.println(nome + " está investigando o caso: " + caso);
    }

    public void prender(String suspeito) {
        System.out.println(nome + " prendeu o suspeito " + suspeito + " usando " + algema + ".");
    }

    public void interrogar(String suspeito) {
        System.out.println(nome + " está interrogando " + suspeito + " na delegacia.");
    }

    public void atirar() {
        System.out.println(nome + " disparou sua " + arma + ".");
    }

    public void forjarFlagrante(String vitima) {
        System.out.println("⚠️ " + nome + " tentou forjar um flagrante contra " + vitima + "!");
    }

    public static class App {
        public static void main(String[] args) {
            Policial policial = new Policial("Silva", "Farda azul", "Algema de aço", "Pistola .40", "Distintivo de ouro", "Sargento");

            policial.investigar("Roubo de carro");
            policial.prender("Carlos");
            policial.interrogar("Carlos");
            policial.atirar();
            policial.forjarFlagrante("João");
        }
    }
}

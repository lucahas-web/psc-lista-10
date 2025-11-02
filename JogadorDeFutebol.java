public class JogadorDeFutebol {
    private String nome;
    private String posicao;
    private String uniforme;
    private String chuteira;
    private boolean usandoCaneleira;

    public JogadorDeFutebol(String nome, String posicao, String uniforme, String chuteira, boolean usandoCaneleira) {
        this.nome = nome;
        this.posicao = posicao;
        this.uniforme = uniforme;
        this.chuteira = chuteira;
        this.usandoCaneleira = usandoCaneleira;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public String getUniforme() {
        return uniforme;
    }

    public void setUniforme(String uniforme) {
        this.uniforme = uniforme;
    }

    public String getChuteira() {
        return chuteira;
    }

    public void setChuteira(String chuteira) {
        this.chuteira = chuteira;
    }

    public boolean isUsandoCaneleira() {
        return usandoCaneleira;
    }

    public void setUsandoCaneleira(boolean usandoCaneleira) {
        this.usandoCaneleira = usandoCaneleira;
    }

    public void correr() {
        System.out.println(nome + " está correndo em campo!");
    }

    public void chutar() {
        System.out.println(nome + " chutou a bola com a chuteira " + chuteira + "!");
    }

    public void darCarrinho() {
        System.out.println(nome + " deu um carrinho para recuperar a bola!");
    }

    public void driblar() {
        System.out.println(nome + " driblou o adversário com habilidade!");
    }

    public static class App {
        public static void main(String[] args) {
            JogadorDeFutebol jogador = new JogadorDeFutebol("Lucas", "Atacante", "Uniforme preto e branco", "Nike Mercurial", true);

            jogador.correr();
            jogador.driblar();
            jogador.chutar();
            jogador.darCarrinho();
        }
    }
}

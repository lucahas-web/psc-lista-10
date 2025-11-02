public class Bar {
    private int cadeira;
    private int mesas;
    private int copos;
    private String comida;
    private String bebida;

    public Bar(int cadeira, int mesas, int copos, String comida, String bebida){
        this.cadeira = cadeira;
        this.mesas = mesas;
        this.copos = copos;
        this.comida = comida;
        this.bebida = bebida;
    }

    public String getComida() {
        return comida;
    }

    public void setComida(String comida){
        this.comida = comida;
    }

    public String getBebida() {
        return bebida;
    }

    public void setBebida(String bebida){
        this.bebida = bebida;
    }

    public int getCadeira() {
        return cadeira;
    }

    public void setCadeira(int cadeira){
        this.cadeira = cadeira;
    }

    public int getMesas() {
        return mesas;
    }

    public void setMesas(int mesas){
        this.mesas = mesas;
    }

    public int getCopos() {
        return copos;
    }

    public void setCopos(int copos){
        this.copos = copos;
    }

    public void servirBebidas(){
        System.out.println("Descendo 1 " + bebida);
    }

    public void cozinhar(){
        System.out.println("Servindo uma porção de " + comida);
    }

    public void conta(){
        System.out.println("A sua conta ficou em 200 reais.");
    }

    public static class App {
        public static void main(String[] args){
            Bar bar = new Bar(40, 10, 2, "batata frita", "chopp gelado");

            System.out.println("Garçom, por favor desce um " + bar.getBebida());
            bar.servirBebidas();
            bar.cozinhar();
            bar.conta();
        }
    }
}

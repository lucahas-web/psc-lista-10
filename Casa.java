public class Casa {
    private double area;
    private int quartos;
    private int banheiros;
    private String endereco;
    private boolean portaAberta;
    private boolean luzAcesa;
    private boolean janelaAberta;

    public Casa(double area, int quartos, int banheiros, String endereco) {
        this.area = area;
        this.quartos = quartos;
        this.banheiros = banheiros;
        this.endereco = endereco;
        this.portaAberta = false;
        this.luzAcesa = false;
        this.janelaAberta = false;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public int getQuartos() {
        return quartos;
    }

    public void setQuartos(int quartos) {
        this.quartos = quartos;
    }

    public int getBanheiros() {
        return banheiros;
    }

    public void setBanheiros(int banheiros) {
        this.banheiros = banheiros;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void abrirPorta() {
        if (!portaAberta) {
            portaAberta = true;
            System.out.println("A porta foi aberta.");
        } else {
            System.out.println("A porta já está aberta.");
        }
    }

    public void trancarPorta() {
        if (portaAberta) {
            portaAberta = false;
            System.out.println("A porta foi trancada.");
        } else {
            System.out.println("A porta já está trancada.");
        }
    }

    public void acenderLuz() {
        if (!luzAcesa) {
            luzAcesa = true;
            System.out.println("A luz foi acesa.");
        } else {
            System.out.println("A luz já está acesa.");
        }
    }

    public void apagarLuz() {
        if (luzAcesa) {
            luzAcesa = false;
            System.out.println("A luz foi apagada.");
        } else {
            System.out.println("A luz já está apagada.");
        }
    }

    public void abrirJanela() {
        if (!janelaAberta) {
            janelaAberta = true;
            System.out.println("A janela foi aberta.");
        } else {
            System.out.println("A janela já está aberta.");
        }
    }

    public void fecharJanela() {
        if (janelaAberta) {
            janelaAberta = false;
            System.out.println("A janela foi fechada.");
        } else {
            System.out.println("A janela já está fechada.");
        }
    }

    public static class App {
        public static void main(String[] args) {
            Casa casa = new Casa(120.5, 3, 2, "Rua das Flores, 123");
            casa.abrirPorta();
            casa.acenderLuz();
            casa.abrirJanela();
            casa.fecharJanela();
            casa.apagarLuz();
            casa.trancarPorta();
        }
    }
}

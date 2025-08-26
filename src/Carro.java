public class Carro extends Veiculo{
    private int numPortas;

    public Carro(String modelo, String marca, int ano, int numPortas) {
        super(modelo, marca, ano);
        this.numPortas = numPortas;

    }

    public int getNumPortas() {
        return numPortas;
    }

    public void setNumPortas(int numPortas) {
        this.numPortas = numPortas;
    }

    @Override
    public String exibirInfo() {
        return "Tipo: Carro " +
                super.exibirInfo() +
                " Numeros de Portas: " + numPortas;
    }


}

public class Moto extends Veiculo{
    private String temCapacete;

    public Moto(String modelo, String marca, int ano, String temCapacete) {
        super(modelo, marca, ano);
        this.temCapacete = temCapacete;
    }

    public String getTemCapacete() {
        return temCapacete;
    }

    public void setTemCapacete(String temCapacete) {
        this.temCapacete = temCapacete;
    }

    @Override
    public String exibirInfo() {
        return "Tipo: Moto " +
                super.exibirInfo() +
                " Tem Capacete: " + temCapacete;
    }

}

package fabricaauto;

/**
 *
 * @author Daniel Torres de Andrade
 */

public class Automovel {
    // Atributos
    private String cor;
    private String modelo;
    private String placa;
    private boolean ligado;
    private boolean movimento;
    
    // Construtor
    public Automovel(String cor, String modelo, String placa){
        this.cor = cor;
        this.modelo = modelo;
        this.placa = placa;
        this.ligado = false;
        this.movimento = false;
    }

    // Getters.
    public String getCor() { return cor; }
    public String getModelo() { return modelo; }
    public String getPlaca() { return placa; }
    public boolean getLigado() { return ligado; }
    public boolean getMovimento() { return movimento; }

    // Setters.
    public void setCor(String cor) { this.cor = cor; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setPlaca(String placa) { this.placa = placa; }
    public void setLigado(boolean ligado) { this.ligado = ligado; }
    public void setMovimento(boolean movimento) { this.movimento = movimento; }
    
    // Método para verificar se o carro está ligado.
    public void ligar(){
        if(ligado == true){
            System.out.println("Motor ligado!");
        }else {
            System.out.println("Motor desligado!");
        }
    }
    
    // Método para verificar se o carro está em movimento.
    public void mover(){
        if((ligado == true) && (movimento == true)){
            System.out.println("Veiculo em Movimento!");
        }else if((ligado == true) && (movimento == false)){
            System.out.println("Veiculo parado com motor ligado.");
        }else {
            System.out.println("Veiculo parado com motor desligao.");
        }
    }
    
    // Método para verificar se o carro está parado.
    public void parar(){
        if(movimento == false){
            System.out.println("Veiculo parado!");
        }else{
            System.out.println("Veiculo em movimento!");
        }
        movimento = true;
    }
}

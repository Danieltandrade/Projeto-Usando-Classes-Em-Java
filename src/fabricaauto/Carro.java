package fabricaauto;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Daniel Torres de Andrade
 */

public class Carro extends Automovel{
    
    // Atributos
    private boolean aberto;
    private final boolean teto_solar;

    // Construtor
    public Carro(String cor, String modelo, String placa, boolean teto_solar) {
        super(cor, modelo, placa);
        this.teto_solar = teto_solar;
    }

    // Método para abrir e fechar o carro.
    public void abrirFechar(){
        // O estado é mudado a cada chamada do método.
        if(aberto == false){
            System.out.println("Carro aberto!");
            aberto = true;
        }else{
            System.out.println("Carro fechado!");
            aberto = false;
        }
    }

    // Método para retornar as características do carro.
    public Map<String, Object> getCaracteristicasCarro(){
        Map<String, Object> carro = new HashMap<>();

        carro.put("cor", getCor());
        carro.put("modelo", getModelo());
        carro.put("placa", getPlaca());
        carro.put("teto_solar", teto_solar);
        
        return carro;
    }
}

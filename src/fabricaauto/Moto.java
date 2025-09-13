package fabricaauto;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Daniel Torres de Andrade
 */
public class Moto extends Automovel{
    // Atributos
    private final boolean freio_abs;
    private final boolean tem_bau;

    // Construtor
    public Moto(String cor, String modelo, String placa, boolean freio_abs, boolean tem_bau) {
        super(cor, modelo, placa);
        this.freio_abs = freio_abs;
        this.tem_bau = tem_bau;
    }
    
    // Método para verificar se alarme está ligado.
    public void alarme(){
        if((getLigado() == false) && (getMovimento() == false)){
            System.out.println("Alarme ligado!");
        }else{
            System.out.println("Alarme desligado!");
        }
    }
    
    // Método para retornar as características da Moto.
    public Map<String, Object> getCaracteristicasMoto(){
        Map<String, Object> moto = new HashMap<>();

        moto.put("cor", getCor());
        moto.put("modelo", getModelo());
        moto.put("placa", getPlaca());
        moto.put("freio_abs", freio_abs);
        moto.put("tem_bau", tem_bau);
        
        return moto;
    }
    
}

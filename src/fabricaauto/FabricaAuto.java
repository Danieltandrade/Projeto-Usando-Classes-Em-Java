package fabricaauto;

/**
 *
 * @author Daniel Torres de Andrade
 */

import java.util.Scanner;

public class FabricaAuto {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        //Variável
        char escolha;
        
        // Laço While para cadastro de veículos.
        while (true){
            System.out.println("-------CADASTRO DE VEICULO-------");
            System.out.println("Digite 'C' para cadastrar um novo carro!");
            System.out.println("Digite 'M' para cadastrar uma nova moto!");
            System.out.println("Digite 'S' para sair!");
            System.out.print("Opcao escolhida: ");
            escolha = entrada.next().charAt(0);
            escolha = Character.toUpperCase(escolha);
            
            switch(escolha){
                case 'C' -> {
                    // Instanciando Carro
                    Carro carro = new Carro("Branco", "Gol", "PUS7J88", true);
                    carro.setLigado(true);
                    carro.setMovimento(true);
                    carro.abrirFechar();
                    carro.ligar();
                    carro.parar();
                    
                    System.out.println(carro.getCaracteristicasCarro());
                }
                
                case 'M' -> {
                    // Instanciando Moto
                    Moto moto = new Moto("Cinza", "Teneree", "TGH9M78", true, true);
                    moto.ligar();
                    moto.alarme();
                    
                    System.out.println(moto.getCaracteristicasMoto());
                }
                
                case 'S' -> {
                    // Encerrando programa.
                    System.out.println("-------ENCERRANDO CADASTRO!-------");
                    return;
                }
            }
        }
    }
}

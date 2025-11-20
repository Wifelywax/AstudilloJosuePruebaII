import ajMutacion.ajTanqueMutacion;
import ajArbolFilogenetico.ajLobeFinnedFishes.ajLungfish;
import ajMutacion.ajLungfishAstudillo;

public class App {public static void main(String[] args) throws InterruptedException {
        
        String[] spinner = {"-", "\\", "|", "/"};
        System.out.print("Cargando sistema biológico... ");
        for (int i = 0; i <= 100; i += 5) { // Aceleré un poco el paso a +5 para pruebas
            String spinChar = spinner[(i / 5) % 4];
            System.out.print("\rCargando sistema biológico... " + spinChar + " " + i + "%");
            Thread.sleep(50);
        }
        System.out.println("\nCarga completa!\n");

        // 2. Jerarquía Original
        System.out.println("-----Gnathostomata");
        System.out.println("-------Osteichthyes");
        System.out.println("---------Sarcopterygii");
        System.out.println("-----------Lobe-finned fishes");
        System.out.println("-------------Lungfish");

       
        ajLungfish miPezOriginal = new ajLungfish("Juan");
        miPezOriginal.ajpresentar();
        miPezOriginal.ajsaludar();

        
        ajTanqueMutacion tanque = new ajTanqueMutacion();
        
        
        ajLungfishAstudillo especieMutada = tanque.mutar(miPezOriginal);

        if (especieMutada != null) {
            
            System.out.println("Resultado del experimento:");
            especieMutada.ajpresentar(); 
            especieMutada.ajnadar();     
        } else {
          
            System.out.println("El animal original se mantiene sin cambios.");
        }
    }
}


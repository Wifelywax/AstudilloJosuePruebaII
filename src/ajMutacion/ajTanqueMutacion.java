package ajMutacion;

import ajArbolFilogenetico.ajFanerozoico.ajLobeFinnedFishes;
import ajArbolFilogenetico.ajLobeFinnedFishes.ajLungfish;
import java.util.Random;    


public class ajTanqueMutacion {

    public ajLungfishAstudillo mutar(ajLobeFinnedFishes animal){
        System.out.println("Realizando mutacion del especimen...");

    Random random = new Random();

    int radiacion = random.nextInt(901) + 100;

    System.out.println("Nivel de radiacion: " + radiacion + " msV");

    try {
        Thread.sleep(1000);
    } catch (InterruptedException e) {
        e.printStackTrace();
    }

    boolean ajValidarMutacion = (radiacion >= 500 && radiacion <= 900  );   

    if (ajValidarMutacion && animal instanceof ajLungfish){

        System.out.println("Mutacion exitosa!");
       imprimirjerarquiaAstudillo();

       return new ajLungfishAstudillo(animal.getNombre()+"_Astudillo");
    } else {

        System.out.println("Animal incompatible para mutacion.");
        System.out.println("Mutacion fallida.");
        return null;
    }

}

    private void imprimirjerarquiaAstudillo(){

        System.out.println("Jerarquia taxonomica de LungfishAstudillo:");
        System.out.println("-----Gnathostomata");
        System.out.println("-------Osteichthyes");
        System.out.println("---------Sarcopterygii");
        System.out.println("-----------Lobe-finned fishes");
        System.out.println("-------------Lungfish");
        System.out.println("---------------LungfishAstudillo");
        System.out.println("*****************************\n");

    }
}

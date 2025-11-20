package ajMutacion;

import ajArbolFilogenetico.ajLobeFinnedFishes.ajLungfish;

public class ajLungfishAstudillo extends ajLungfish {
    public ajLungfishAstudillo(String Nombre) {
        super(Nombre);
    }

    @Override
    public void ajpresentar() {
        System.out.println("Yo ser la mutacion LungfishAstudillo y mi nombre es " + getNombre());
    }
    
}

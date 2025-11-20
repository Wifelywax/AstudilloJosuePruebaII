package ajArbolFilogenetico.ajLobeFinnedFishes;

import ajArbolFilogenetico.ajFanerozoico.ajLobeFinnedFishes;

public class ajLungfish extends ajLobeFinnedFishes {
    public ajLungfish(String Nombre) {
        super(Nombre);
    }
    public void ajsaludar() {
        System.out.println("Hola con todos, me llamo " + getNombre() + " un gusto ");
    }
    public boolean ajnadar() {
        return true;
    }
    public void ajtragar() {
        System.out.println("El pez pulmonado está tragando.");
    }

    @Override
    public void ajpresentar() {
        System.out.println("Hola, soy un pez pulmonado y mi nombre es " + getNombre());
    }

    @Override
    public String getNombre() {
        return this.Nombre;
    }
 
}


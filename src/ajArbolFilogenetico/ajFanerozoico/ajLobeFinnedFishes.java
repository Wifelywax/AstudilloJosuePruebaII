package ajArbolFilogenetico.ajFanerozoico;


public abstract class ajLobeFinnedFishes extends ajArbolFilogenetico.ajProterozoico.ajSarcopterygii {
    protected String Nombre;
    public ajLobeFinnedFishes(String Nombre){
        this.Nombre=Nombre;
    }
public abstract void ajpresentar();
    public abstract String getNombre();
    
}
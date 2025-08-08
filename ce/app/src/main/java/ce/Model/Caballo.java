package ce.Model;
import ce.Interface.Correr;

public class Caballo implements Correr{

    protected int casilla;
    protected int numero;
    protected String nombre;
    protected boolean terminado = false;

    public Caballo(String nombre, int numero)  {
        this.nombre = nombre;
        this.numero = numero;
        this.casilla = 1;
    }
    public int getCasilla() {
        return casilla;
    }
    public String getNombre() {
        return nombre;
    }

    public boolean haTerminado() {
        return terminado;
    }

      @Override
    public void correr(int avanza, int meta) {
          if (!terminado) {
            this.casilla += avanza;
            if (casilla >= meta) {
                casilla = meta;
                terminado = true;
            }
        }
    }
    @Override
    public void retroceder(int retrocede, int meta) {
        if(!terminado){
            this.casilla -= retrocede;
        }
    }
   

}


public class Bestia extends personaje {
    private int ferocidad;

    public Bestia(String nombre, int nivel, int salud, String secreto, String llave, int ferocidad) {
        super(nombre, nivel, salud, secreto, llave);
        this.ferocidad = ferocidad;
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + " ruge con mucha rabia nivel " + ferocidad + " y ataca muy rapido.");
    }
}

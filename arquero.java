
public class arquero extends personaje {
    private int precision;

    public arquero(String nombre, int nivel, int salud, String secreto, String llave, int precision) {
        super(nombre, nivel, salud, secreto, llave);
        this.precision = precision;
    }

    @Override
    public void actuar() {
        System.out.println(getNombre() + " dispara la flecha flecha con mucha precisión del " + precision + "%.");
    }
}

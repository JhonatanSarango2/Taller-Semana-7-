public class Caballero {
    private int codigo;
    private String nombre;
    private String rango;
    private String constelacion;
    private int nivelPoder;
    private String mision;
    private int nivelDificultad;
    private double recompensa;

    public Caballero(int codigo, String nombre, String rango, String constelacion,
                     int nivelPoder, String mision, int nivelDificultad, double recompensa) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.rango = rango;
        this.constelacion = constelacion;
        this.nivelPoder = nivelPoder;
        this.mision = mision;
        this.nivelDificultad = nivelDificultad;
        this.recompensa = recompensa;
    }

    public int getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getRango() { return rango; }
    public String getConstelacion() { return constelacion; }
    public int getNivelPoder() { return nivelPoder; }
    public String getMision() { return mision; }
    public int getNivelDificultad() { return nivelDificultad; }
    public double getRecompensa() { return recompensa; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setRango(String rango) { this.rango = rango; }
    public void setConstelacion(String constelacion) { this.constelacion = constelacion; }
    public void setNivelPoder(int nivelPoder) { this.nivelPoder = nivelPoder; }
    public void setMision(String mision) { this.mision = mision; }
    public void setNivelDificultad(int nivelDificultad) { this.nivelDificultad = nivelDificultad; }
    public void setRecompensa(double recompensa) { this.recompensa = recompensa; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " | " + rango + " | " + constelacion +
                " | Poder: " + nivelPoder + " | Misión: " + mision +
                " | Dif.: " + nivelDificultad + " | Recompensa: " + recompensa;
    }
}
